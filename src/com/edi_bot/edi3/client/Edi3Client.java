package com.edi_bot.edi3.client;

import com.edi_bot.edi3.bean.Edi3;
import com.edi_bot.edi3.bean.Edi3Parent;
import com.edi_bot.edi3.bean.Edi3Response;
import com.edi_bot.edi3.hub.Edi3Hub;
import com.edi_bot.edi3.util.Edi3Pdf;
import com.edi_bot.edi3.util.Edi3Util;
import com.sun.mail.smtp.SMTPTransport;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.security.spec.MGF1ParameterSpec;
import java.util.Base64;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.activation.DataHandler;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeUtility;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;
import javax.net.ssl.HttpsURLConnection;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cms.CMSAlgorithm;
import org.bouncycastle.cms.CMSAuthEnvelopedData;
import org.bouncycastle.cms.CMSAuthEnvelopedDataGenerator;
import org.bouncycastle.cms.CMSEnvelopedData;
import org.bouncycastle.cms.CMSProcessableByteArray;
import org.bouncycastle.cms.RecipientInformation;
import org.bouncycastle.cms.RecipientInformationStore;
import org.bouncycastle.cms.jcajce.JceCMSContentEncryptorBuilder;
import org.bouncycastle.cms.jcajce.JceKeyTransAuthEnvelopedRecipient;
import org.bouncycastle.cms.jcajce.JceKeyTransEnvelopedRecipient;
import org.bouncycastle.cms.jcajce.JceKeyTransRecipientInfoGenerator;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.openssl.PEMKeyPair;
import org.bouncycastle.openssl.PEMParser;
import org.bouncycastle.openssl.jcajce.JcaPEMKeyConverter;
import org.bouncycastle.operator.OutputAEADEncryptor;
import org.bouncycastle.operator.OutputEncryptor;
import org.bouncycastle.operator.jcajce.JcaAlgorithmParametersConverter;
import org.bouncycastle.operator.jcajce.JceAsymmetricKeyWrapper;

/**
 * A client to send and receive Edi-Bot-3 messages over the channels published at the EDI-BOT-HUB.
 *
 * <p>Subclass this class. Implement {@link #getPartyId()}, {@link #getHubUsername()} and {@link #getHubPassword()}.
 * The other {@code get…} methods are optional: return a value only for a channel this party uses.
 * {@link #send(Edi3)} looks the receiver up at <a href="https://hub.edi-bot.net">hub.edi-bot.net</a>, writes the
 * party ids, renders the PDF and signs it with {@link #getPrivatePem()}. When the receiver has published a certificate,
 * the PDF is encrypted for that certificate. The file is then pushed to the receiver's web service, mailed to
 * {@link Edi3Hub#getReceiveEmail()}, or both.
 *
 * <p>{@link #getHub(String)} downloads the receiver's {@link Edi3Hub} and skips the download when
 * the copy you already hold is still current. {@link #updateHub()} publishes this client's push URL, mailbox and
 * certificate. {@link #receivePull()} reads one PDF from a web service. {@link #receiveEmail()} reads the next file
 * from the mailbox and deletes that message. {@link #decrypt(byte[])} opens a PDF that was
 * encrypted for this client's private key. A PDF that was not encrypted is returned as it is.
 *
 * <p>The private key and the certificate are PEM text, the same files OpenSSL writes.
 * {@code openssl genrsa -out mycertificate.key 4096} writes the private key.
 * {@code openssl req -new -x509 -key mycertificate.key -subj "/CN=party" -out mycertificate.pem -days 3650} writes the
 * certificate you publish. Partners decrypt a mailed file with
 * {@code openssl cms -decrypt -binary -inform DER -inkey mycertificate.key -in FILE.enc -out FILE.pdf}.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 * @see Edi3Hub
 * @see <a href="https://edi-bot.com/edi3/">https://edi-bot.com/edi3/</a>
 * @see <a href="https://hub.edi-bot.net">https://hub.edi-bot.net</a>
 */
public abstract class Edi3Client {
	/**
	 * The ID of the party using this client at <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>.
	 */
	public abstract String getPartyId();

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The username of the client at the <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>.
	 */
	protected abstract String getHubUsername();

	/**
	 * The password of the client at the <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>.
	 */
	protected abstract String getHubPassword();

	/**
	 * If {@code true}, the description of the extra-fields ist downloaded too.
	 */
	protected boolean isHubWithExtras() {
		return false;
	}

	/**
	 * If there is a store for EDI-BOT-HUB information of the partners, this delivers the stored EDI-BOT-HUB data.
	 *
	 * @param partnerpartyid The unique ID of the business partner.
	 */
	public Edi3Hub loadHub(String partnerpartyid) {
		return null;
	}

	/**
	 * If there is a store for EDI-BOT-HUB information of the partners, this stores new data in it.
	 *
	 * @param hub The EDI-BOT-HUB information of the partner.
	 */
	public void storeHub(Edi3Hub hub) {
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) bytes of the *.png-file of the logo of the client to print it in the PDFs sent to the partners
	 * ({@code null}=skipped). If the file has more than 1 MB, the logo is rejected, to keep the PDF small.
	 */
	protected byte[] getLogo() {
		return null;
	}

	/**
	 * The (optional) public key as contents of a *.pem-file or *.crt-file of the client to be used by the business
	 * partners for checking the signature and encrypting ({@code null}=no signature will be applied and no encrypting).
	 * The contents should look like "-----BEGIN CERTIFICATE-----\n...\n-----END CERTIFICATE-----". This key must fit
	 * the {@link #getPrivatePem()} below and it is published at
	 * <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>.
	 * To generate a public key your have to build the private key (here "mycertificate.key") first:
	 * Linux or MacOS: {@code openssl genrsa -out mycertificate.key 4096}
	 * After that you can generate the public key (here "mycertificate.pem"):
	 * Linux or MacOS: {@code openssl rsa -in mycertificate.key -outform PEM -pubout -out mycertificate.pem}
	 */
	protected String getPublicPem() {
		return null;
	}

	/**
	 * The (optional) private key as contents of a *.key-file of the client used for the signature and
	 * decrypting ({@code null}=no signature will be applied and no decrypting). This key must fit the
	 * {@link #getPublicPem()} above.
	 * The contents should look like "-----BEGIN PRIVATE KEY-----\n...\n-----END PRIVATE KEY-----".
	 * At {@link #getPublicPem()} you find a description how to generate the private and the public key.
	 */
	protected String getPrivatePem() {
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) e-mail-address from which the e-mails are sent ({@code null}=no sending of e-mails possible).
	 */
	protected String getSendEmail() {
		return null;
	}

	/**
	 * The (optional) URL of the server used to send e-mails ({@code null}=no sending of e-mails possible).
	 */
	protected String getSendUrl() {
		return null;
	}

	/**
	 * The (optional) type of the server used to send e-mails ({@code 0}=no sending of e-mails possible).
	 */
	protected int getSendType() {
		return 0;
	}

	/**
	 * Sending mails via SMTP unencrypted.
	 */
	public final static int SENDTYPE25 = 25;

	/**
	 * Sending mails via SMTPS.
	 */
	public final static int SENDTYPE465 = 465;

	/**
	 * Sending mails via SMTP encrypted by TLS.
	 */
	public final static int SENDTYPE587 = 587;

	/**
	 * The (optional) username of the server used to send e-mails ({@code null}=no sending of e-mails possible).
	 */
	protected String getSendUsername() {
		return null;
	}

	/**
	 * The (optional) password of the server used to send e-mails ({@code null}=no sending of e-mails possible).
	 */
	protected String getSendPassword() {
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) e-mail-address to which partners can send e-mails ({@code null}=no receiving of e-mails possible).
	 */
	protected String getReceiveEmail() {
		return null;
	}

	/**
	 * The (optional) URL of the server to receive e-mails from ({@code null}=no receiving of e-mails possible).
	 */
	protected String getReceiveUrl() {
		return null;
	}

	/**
	 * The (optional) port of the server to receive e-mails from ({@code 0}=no receiving of e-mails possible).
	 */
	protected int getReceiveType() {
		return 0;
	}

	/**
	 * Receiving mails via POP3 unencrypted.
	 */
	public final static int RECEIVETYPE110 = 110;

	/**
	 * Receiving mails via IMAP unencrypted.
	 */
	public final static int RECEIVETYPE143 = 143;

	/**
	 * Receiving mails via IMAP encrypted by TLS.
	 */
	public final static int RECEIVETYPE993 = 993;

	/**
	 * Receiving mails via POP3 encrypted by TLS.
	 */
	public final static int RECEIVETYPE995 = 995;

	/**
	 * The (optional) username of the server to receive e-mails from ({@code null}=no receiving of e-mails possible).
	 */
	protected String getReceiveUsername() {
		return null;
	}

	/**
	 * The (optional) password of the server to receive e-mails from ({@code null}=no receiving of e-mails possible).
	 */
	protected String getReceivePassword() {
		return null;
	}

	/**
	 * The (optional) folder to receive e-mails from ({@code null}=no receiving of e-mails possible).
	 */
	protected String getReceiveFolder() {
		return null; // Normally "INBOX"
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) URL of the web service to send messages to this client (used only in {@link #updateHub()};
	 * {@code null}=no pushing of messages via web service possible). This is used only to tell the partners, where the
	 * web service is found to push messages to.
	 */
	protected String getPushUrl() {
		return null;
	}

	/**
	 * The (optional) IPs of the web service to send messages to this client (used only in {@link #updateHub()}). This
	 * is used only to tell the partners, which IPs the firewall should open (outbound at the partner).
	 */
	protected String getPushIps() {
		return null;
	}

	/**
	 * The (optional) username of the web service to send messages to this client (used only in {@link #updateHub()}).
	 * This is used only to tell the partners how to get access to the web service to push messages to.
	 */
	protected String getPushUsername() {
		return null;
	}

	/**
	 * The (optional) password of the web service to send messages to this client (used only in {@link #updateHub()}).
	 * This is used only to tell the partners how to get access to the web service to push messages to.
	 */
	protected String getPushPassword() {
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) URL of the web service of the Edi-Bot-3-provider this client pulls Edi-Bot-3-messages from
	 * ({@code null}=no pulling possible). Pulled messages are always unencrypted because encyption is handled by the
	 * web service delivering the data.
	 * With reliable messaging this URL only pulls the next message without deleting it from the server. Call
	 * {@link #acknowledgePull(Edi3Response)} to delete the message from the queue so the next message call be pulled.
	 * This enables reliable messaging with the server because no message can be lost if a server wents down during
	 * transmissions. Reliabable messaging is enabled, when {@link #getPullAcknowledgeUrl()} is filled with a URL for
	 * acknowledgement.
	 * Without reliable messaging, Edi-Bot-3-messages are deleted from the queue after they were pulled. Nevertheless
	 * {@link #acknowledgePull(Edi3Response)} can be called to be sure.
	 */
	protected String getPullUrl() {
		return null;
	}

	/**
	 * The (optional) URL of the web service for the acknowledgement of the last pulled Edi-Bot-3-message
	 * ({@code null}=no reliable messaging is possible). With reliable messaging enabled, every pulled message must be
	 * acknowledged using {@link #acknowledgePull(Edi3Response)}, so the next message can be pulled.
	 */
	protected String getPullAcknowledgeUrl() {
		return null;
	}

	/**
	 * The (optional) username of the web service this client pulls messages from.
	 */
	protected String getPullUsername() {
		return null;
	}

	/**
	 * The (optional) password of the web service this client pulls messages from.
	 */
	protected String getPullPassword() {
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Encrypts the given bytes with the public key of the business partner (if the business partner allows it).
	 * The file is AES-256-GCM inside CMS, and the AES key is wrapped with RSA-OAEP SHA-256.
	 * This is the same result as:
	 * {@code openssl cms -encrypt -binary -stream -aes-256-gcm -in FILE.pdf -out FILE.enc -outform DER -recip CERTIFICATE.pem -keyopt rsa_padding_mode:oaep -keyopt rsa_oaep_md:sha256}
	 * A missing certificate returns {@code bytes} unchanged.
	 *
	 * @param bytes The signed PDF.
	 * @param hub  The receiver, including {@link Edi3Hub#getPublicPem()}.
	 * @return The encrypted bytes, or {@code bytes} when the receiver has no certificate.
	 * @throws Exception When the certificate cannot be read or the encryption fails.
	 */
	public byte[] encrypt(byte[] bytes, Edi3Hub hub) throws Exception {
		if (bytes == null || bytes.length == 0 || hub == null || hub.getPublicPem() == null) {
			return bytes;
		}
		if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
			Security.addProvider(new BouncyCastleProvider());
		}
		JceKeyTransRecipientInfoGenerator recipient;
		X509Certificate certificate = getCertificate(hub.getPublicPem());
		if (certificate != null) {
			recipient = new JceKeyTransRecipientInfoGenerator(certificate, getOaepWrapper(certificate.getPublicKey()));
		} else {
			PublicKey publickey = getPublicKey(hub.getPublicPem());
			if (publickey == null) {
				throw new Exception("${ErrorMissing|${Edi3PublicKey}}");
			}
			byte[] keyid = MessageDigest.getInstance("SHA-1").digest(publickey.getEncoded());
			recipient = new JceKeyTransRecipientInfoGenerator(keyid, getOaepWrapper(publickey));
		}
		CMSAuthEnvelopedDataGenerator generator = new CMSAuthEnvelopedDataGenerator();
		generator.addRecipientInfoGenerator(recipient);
		OutputEncryptor encryptor = new JceCMSContentEncryptorBuilder(CMSAlgorithm.AES256_GCM).setProvider(BouncyCastleProvider.PROVIDER_NAME).build();
		CMSAuthEnvelopedData enveloped = generator.generate(new CMSProcessableByteArray(bytes), (OutputAEADEncryptor) encryptor);
		return enveloped.getEncoded();
	}

	/**
	 * Decrypts the given bytes with the private key of this client.
	 * This is the same result as:
	 * {@code openssl cms -decrypt -binary -inform DER -inkey PRIVATEKEY.key -in FILE.enc -out FILE.pdf}
	 */
	public byte[] decrypt(byte[] bytes) throws Exception {
		if (bytes == null || bytes.length < 6) {
			return bytes;
		}
		int max = (bytes.length > 1024 ? 1024 : bytes.length);
		int i = 3;
		while (++i < max) { // Necessary within the first 1024 bytes
			if (bytes[i - 4] == '%' && bytes[i - 3] == 'P' && bytes[i - 2] == 'D' && bytes[i - 1] == 'F' && bytes[i] == '-') {
				return bytes; // This document seems to be a PDF
			}
		}
		PrivateKey key = getPrivateKey(getPrivatePem());
		if (key == null) {
			throw new Exception("${ErrorMissing|${Edi3PrivateKey}}");
		}
		if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
			Security.addProvider(new BouncyCastleProvider());
		}
		ASN1InputStream asn1 = new ASN1InputStream(bytes);
		try {
			ASN1Primitive object;
			try {
				object = asn1.readObject();
			} catch (IOException e) {
				throw new Exception("${ErrorMismatch}" + (e.getMessage() == null ? "" : " / " + e.getMessage()));
			}
			if (object == null) {
				throw new Exception("${ErrorMismatch}");
			}
			ContentInfo info = ContentInfo.getInstance(object);
			RecipientInformationStore store;
			boolean auth;
			if (CMSObjectIdentifiers.authEnvelopedData.equals(info.getContentType())) {
				store = new CMSAuthEnvelopedData(info).getRecipientInfos();
				auth = true;
			} else if (CMSObjectIdentifiers.envelopedData.equals(info.getContentType())) {
				store = new CMSEnvelopedData(info).getRecipientInfos();
				auth = false;
			} else {
				throw new Exception("${ErrorMismatch}");
			}
			Iterator<RecipientInformation> recipients = store.getRecipients().iterator();
			while (recipients.hasNext()) {
				RecipientInformation recipient = recipients.next();
				try {
					if (auth) {
						JceKeyTransAuthEnvelopedRecipient opener = new JceKeyTransAuthEnvelopedRecipient(key);
						opener.setProvider(BouncyCastleProvider.PROVIDER_NAME);
						return recipient.getContent(opener);
					}
					JceKeyTransEnvelopedRecipient opener = new JceKeyTransEnvelopedRecipient(key);
					opener.setProvider(BouncyCastleProvider.PROVIDER_NAME);
					return recipient.getContent(opener);
				} catch (Exception ignored) {
				}
			}
			throw new Exception("${Error}");
		} finally {
			try {
				asn1.close();
			} catch (IOException ignored) {
			}
		}
	}

	/**
	 * {@code true} when every signature on {@code pdf} was made with the private key of {@code publickey}
	 * and the signed bytes are unchanged.
	 * Returns {@code false} for an unsigned document, a different key, or a file whose signed bytes changed.
	 * {@code pdf} must be the document opened from those signed bytes, for example with 
	 * {@link Edi3Pdf#deserializeBytes(byte[])}. Throws when {@code pdf} or {@code publickey} is {@code null}.
	 */
	public boolean verify(PDDocument pdf, Edi3Hub hub) throws Exception {
		if (hub == null || hub.getPublicPem() == null) {
			return true; // No verification possible
		}
		if (pdf == null) {
			throw new Exception("${ErrorMissing|${Edi3Pdf}}");
		}
		X509Certificate publickey = getCertificate(hub.getPublicPem());
		if (publickey == null) {
			throw new Exception("${ErrorMismatch|${Edi3PublicKey}}");
		}
		return Edi3Pdf.verifySignature(pdf, publickey);
	}

	/**
	 * Transform a *.pem-file into a public key.
	 * Accepts a certificate ({@code BEGIN CERTIFICATE}) or a public key ({@code BEGIN PUBLIC KEY}).
	 * {@code null} or blank text returns {@code null}.
	 *
	 * @param pem The PEM text.
	 * @return The public key, or {@code null} when {@code pem} is blank.
	 * @throws Exception When {@code pem} is not a certificate or a public key.
	 */
	protected PublicKey getPublicKey(String pem) throws Exception {
		Object object = readPem(pem);
		if (object == null) {
			return null;
		}
		JcaPEMKeyConverter converter = new JcaPEMKeyConverter();
		try {
			if (object instanceof SubjectPublicKeyInfo) {
				return converter.getPublicKey((SubjectPublicKeyInfo) object);
			}
			if (object instanceof X509CertificateHolder) {
				return converter.getPublicKey(((X509CertificateHolder) object).getSubjectPublicKeyInfo());
			}
			if (object instanceof PEMKeyPair) {
				return converter.getKeyPair((PEMKeyPair) object).getPublic();
			}
		} catch (Exception e) {
			throw new Exception("${ErrorMismatch|${Edi3PublicKey}}" + (e.getMessage() == null ? "" : " / " + e.getMessage()));
		}
		throw new Exception("${ErrorMismatch|${Edi3PublicKey}}");
	}

	/**
	 * Transform a *.pem-file into a private key.
	 * Accepts {@code BEGIN PRIVATE KEY} and {@code BEGIN RSA PRIVATE KEY}.
	 * {@code null} or blank text returns {@code null}.
	 *
	 * @param pem The PEM text.
	 * @return The private key, or {@code null} when {@code pem} is blank.
	 * @throws Exception When {@code pem} is not a private key.
	 */
	protected PrivateKey getPrivateKey(String pem) throws Exception {
		Object object = readPem(pem);
		if (object == null) {
			return null;
		}
		JcaPEMKeyConverter converter = new JcaPEMKeyConverter();
		try {
			if (object instanceof PrivateKeyInfo) {
				return converter.getPrivateKey((PrivateKeyInfo) object);
			}
			if (object instanceof PEMKeyPair) {
				return converter.getKeyPair((PEMKeyPair) object).getPrivate();
			}
		} catch (Exception e) {
			throw new Exception("${ErrorMismatch|${Edi3PrivateKey}}" + (e.getMessage() == null ? "" : " / " + e.getMessage()));
		}
		throw new Exception("${ErrorMismatch|${Edi3PrivateKey}}");
	}

	/**
	 * The first object in a PEM text. Blank text returns {@code null}.
	 */
	private static Object readPem(String pem) throws Exception {
		if (Edi3Util.toNull(pem, 0) == null) {
			return null;
		}
		PEMParser parser = new PEMParser(new StringReader(pem));
		try {
			try {
				return parser.readObject();
			} catch (IOException e) {
				throw new Exception("${ErrorMismatch}" + (e.getMessage() == null ? "" : " / " + e.getMessage()));
			}
		} finally {
			try {
				parser.close();
			} catch (IOException ignored) {
			}
		}
	}

	/**
	 * The X.509 certificate in {@code pem}, or {@code null} when the PEM is a key without a certificate.
	 */
	private X509Certificate getCertificate(String pem) throws Exception {
		Object object = readPem(pem);
		if (!(object instanceof X509CertificateHolder)) {
			return null;
		}
		try {
			return new JcaX509CertificateConverter().getCertificate((X509CertificateHolder) object);
		} catch (Exception e) {
			throw new Exception("${ErrorMismatch|${Edi3PublicKey}}" + (e.getMessage() == null ? "" : " / " + e.getMessage()));
		}
	}

	/**
	 * RSA-OAEP with SHA-256 for the OAEP hash and for MGF1, which is what OpenSSL uses for {@code rsa_oaep_md:sha256}.
	 */
	private static JceAsymmetricKeyWrapper getOaepWrapper(PublicKey key) throws Exception {
		OAEPParameterSpec oaep = new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);
		AlgorithmIdentifier identifier = new JcaAlgorithmParametersConverter().getAlgorithmIdentifier(PKCSObjectIdentifiers.id_RSAES_OAEP, oaep);
		return new JceAsymmetricKeyWrapper(identifier, key).setProvider(BouncyCastleProvider.PROVIDER_NAME);
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Sends the given Edi-Bot-3-message as PDF to the receiver. The transmission channel and address of the receiving
	 * party is automatically determined using the EDI-BOT-HUB information of the business partner.
	 *
	 * @param edi The Edi-Bot-3-message.
	 * @return The (unencrypted) PDF that has been sent.
	 * @throws Exception        If sending or receiving the message was rejected by the webservice or if essential parts of the message are missing.
	 * @throws ConnectException If this application couldn't connect to the webservice. This ConnectException requests you to try it again later.
	 */
	public byte[] send(Edi3 edi) throws Exception, ConnectException {
		if (edi == null) {
			throw new Exception("${ErrorMissing|${Edi3}}");
		}
		if (getPartyId() == null) {
			throw new Exception("${ErrorMissing|${Edi3Sender}}");
		}
		if (edi.findCustomer().getPartyId() == null) {
			throw new Exception("${ErrorMissing|${Edi3Customer}}");
		}
		if (edi.findSupplier().getPartyId() == null) {
			throw new Exception("${ErrorMissing|${Edi3Supplier}}");
		}
		if (edi.getType() == null) {
			throw new Exception("${ErrorMissing|${Edi3Type}}");
		}
		if (Edi3Util.isCustomer(true, edi.getType())) {
			edi.findCustomer().setPartyId(getPartyId());
		} else {
			edi.findSupplier().setPartyId(getPartyId());
		}
		edi.normalize(true);

		byte[] bytes = Edi3Pdf.serializeBytesAndSignature(Edi3Pdf.serialize(edi, getLogo(), true), getPrivateKey(getPrivatePem()));

		Edi3Response response = send(edi, bytes);
		if (response != null && response.isError()) {
			throw new Exception(response.getMessage() == null ? "${Error}" : response.getMessage());
		}
		return bytes;
	}

	/**
	 * Sends the given Edi-Bot-3-message as PDF to the receiver. The transmission channel and address is automatically
	 * determined according the receiving party using the functions of the
	 * <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>.
	 *
	 * @param edi   The Edi-Bot-3-message, that is already normalized with {@link Edi3#normalize(boolean)}.
	 * @param bytes The bytes of the signed but unencrypted PDF.
	 * @return When it was sent by web service, this is the response of the receiver. If it was sent by e-mail, a response is generated by this client.
	 * @throws Exception        If sending or receiving the message was rejected by the webservice or if essential parts of the message are missing.
	 * @throws ConnectException If this application couldn't connect to the webservice. This ConnectException requests you to try it again later.
	 */
	public Edi3Response send(Edi3 edi, byte[] bytes) throws Exception, ConnectException {
		if (edi == null) {
			throw new Exception("${ErrorMissing|${Edi3}}");
		}
		if (bytes == null) {
			throw new Exception("${ErrorMissing|${Edi3Pdf}}");
		}
		if (getPartyId() == null) {
			throw new Exception("${ErrorMissing|${Edi3Sender}}");
		}
		if (edi.getType() == null) {
			throw new Exception("${ErrorMissing|${Edi3Type}}");
		}

		boolean customer = Edi3Util.isCustomer(true, edi.getType());
		if (!getPartyId().equals(customer ? edi.findCustomer().getPartyId() : edi.findSupplier().getPartyId())) {
			throw new Exception("${ErrorMismatch|${Edi3Sender} " + (customer ? edi.findCustomer().getPartyId() : edi.findSupplier().getPartyId()) + "}");
		}

		String partnerpartyid = customer ? edi.findSupplier().getPartyId() : edi.findCustomer().getPartyId();
		Edi3Hub hub = getHub(partnerpartyid);
		if (hub == null || hub.getPartyId() == null) {
			throw new Exception("${ErrorNotFound|${Edi3Receiver} " + partnerpartyid + "}");
		}
		if (!hub.getPartyId().equals(partnerpartyid)) {
			throw new Exception("${ErrorMismatch|${Edi3Receiver} " + partnerpartyid + "}");
		}
		bytes = encrypt(bytes, hub);

		Edi3Response response = null;
		if (hub.getPushUrl() != null) { // Use the web service
			response = sendPush(edi, bytes, hub);
		}
		if (hub.getReceiveEmail() != null) { // Use the e-mail
			response = sendEmail(edi, bytes, hub);
		}
		if (hub.getPushUrl() == null && hub.getReceiveEmail() == null) {
			throw new Exception("${ErrorMismatch}"); // No transmission channel activated
		}
		return response;
	}

	/**
	 * Sends the given Edi-Bot-3-message as PDF to the receiver. The transmission channel and address is automatically
	 * determined according the receiving party using the functions of the
	 * <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>.
	 *
	 * @param bytes The bytes of the signed but unencrypted PDF.
	 * @param hub  The EDI-BOT-HUB information about the partner.
	 * @return When it was sent by web service, this is the response of the receiver. If it was sent by e-mail, a response is generated by this client.
	 * @throws Exception        If sending or receiving the message was rejected by the webservice or if essential parts of the message are missing.
	 * @throws ConnectException If this application couldn't connect to the webservice. This ConnectException requests you to try it again later.
	 */
	public Edi3Response sendPush(Edi3 edi, byte[] bytes, Edi3Hub hub) throws Exception {
		if (edi == null || bytes == null) {
			throw new Exception("${ErrorMissing|${Edi3}}");
		}
		if (hub == null || hub.getPushUrl() == null) {
			throw new Exception("${ErrorMissing|${Edi3Url}}");
		}
		byte[] response = callBytes(hub.getPushUrl(), bytes, hub.getPushUsername(), hub.getPushPassword(), null, hub.getPublicPem() == null ? "application/pdf" : "application/octet-stream", "POST", null, 60);
		if (response == null) {
			return null;
		}
		return Edi3Util.getGson().fromJson(new String(response, "UTF-8"), Edi3Response.class);

	}

	/**
	 * Sends the given Edi-Bot-3-message as PDF to the receiver. The transmission channel and address is automatically
	 * determined according the receiving party using the functions of the
	 * <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>.
	 *
	 * @param bytes The bytes of the signed but unencrypted PDF.
	 * @param hub  The EDI-BOT-HUB information about the partner.
	 * @return When it was sent by web service, this is the response of the receiver. If it was sent by e-mail, a response is generated by this client.
	 * @throws Exception        If sending or receiving the message was rejected by the webservice or if essential parts of the message are missing.
	 * @throws ConnectException If this application couldn't connect to the webservice. This ConnectException requests you to try it again later.
	 */
	public Edi3Response sendEmail(Edi3 edi, byte[] bytes, Edi3Hub hub) throws Exception {
		if (edi == null || bytes == null) {
			throw new Exception("${ErrorMissing|${Edi3}}");
		}
		if (hub == null || hub.getReceiveEmail() == null) {
			throw new Exception("${ErrorMissing|${Edi3Email}}");
		}
		if (getSendType() != SENDTYPE25 && getSendType() != SENDTYPE465 && getSendType() != SENDTYPE587) {
			throw new Exception("${ErrorMismatch|" + getSendType() + "}");
		}
		String subject = Edi3Util.format(edi.toString(), edi.getLanguage());
		String references = null;
		int i = -1;
		while (++i < edi.getItems().size()) {
			int j = -1;
			while (++j < edi.getItems().get(i).getParents().size()) {
				Edi3Parent parent = edi.getItems().get(i).getParents().get(j);
				if (parent.getType() != null && parent.getMessageId() != null) {
					String p = "${" + Edi3Util.OPTIONTYPE + parent.getType() + "} " + parent.getMessageId();
					if (references == null || !(", " + references + ", ").contains(", " + p + ", ")) {
						references = (references == null ? "" : references + ", ") + p;
					}
				}
			}
		}
		String body = Edi3Util.format("${Edi3EmailBody|" + edi.toString() + "|" + (references == null ? "" : "${Edi3EmailBodyReference|" + references + "}") + "|" + (hub.getPublicPem() == null ? "" : "${Edi3EmailBodyEncypted|openssl cms -decrypt -binary -inform DER -inkey PRIVATEKEY.key -in FILE.enc -out FILE.pdf}") + "}", edi.getLanguage());
		if (Edi3Util.toNull(getSendEmail(), 0) == null || Edi3Util.toNull(getSendUrl(), 0) == null || getSendType() == 0) {
			throw new Exception("${ErrorMissing|${Edi3Email}}");
		}
		String filename = Edi3Util.toId(edi.getMessageId(), 32);
		if (filename != null) {
			filename = "edi-bot-3_" + filename.toLowerCase();
		} else {
			filename = "edi-bot-3";
		}
		boolean encrypted = hub.getPublicPem() != null;
		String host = getSendUrl().trim();
		if (host.startsWith("smtp://")) {
			host = host.substring("smtp://".length());
		} else if (host.startsWith("smtps://")) {
			host = host.substring("smtps://".length());
		}
		int slash = host.indexOf('/');
		if (slash >= 0) {
			host = host.substring(0, slash);
		}
		int port = getSendType();
		int colon = host.lastIndexOf(':');
		if (colon > 0 && host.indexOf(':') == colon) {
			String number = host.substring(colon + 1);
			boolean digits = number.length() > 0;
			i = -1;
			while (digits && ++i < number.length()) {
				digits = number.charAt(i) >= '0' && number.charAt(i) <= '9';
			}
			if (digits) {
				port = Integer.parseInt(number);
				host = host.substring(0, colon);
			}
		}
		if (host.length() == 0 || port <= 0) {
			throw new Exception("${ErrorMissing|${Edi3Url}}");
		}
		String[] receivers = hub.getReceiveEmail().split(" ");
		boolean any = false;
		i = -1;
		while (!any && ++i < receivers.length) {
			any = receivers[i].length() > 0;
		}
		if (!any) {
			throw new Exception("${ErrorMissing|${Edi3Email}}");
		}
		Properties properties = new Properties();
		properties.put("mail.smtp.host", host);
		properties.put("mail.smtp.port", Integer.toString(port));
		properties.put("mail.smtp.auth", Edi3Util.toNull(getSendUsername(), 0) == null ? "false" : "true");
		properties.put("mail.smtp.timeout", "20000");
		properties.put("mail.smtp.connectiontimeout", "20000");
		if (getSendType() == SENDTYPE465) {
			properties.put("mail.smtp.ssl.enable", "true");
			properties.put("mail.smtp.ssl.trust", "*");
		} else if (getSendType() == SENDTYPE587) {
			properties.put("mail.smtp.starttls.enable", "true");
			properties.put("mail.smtp.ssl.trust", "*");
		}
		Session session = Session.getInstance(properties);
		MimeMessage message = new MimeMessage(session);
		message.setFrom(new InternetAddress(getSendEmail()));
		boolean first = true;
		i = -1;
		while (++i < receivers.length) {
			if (receivers[i].length() == 0) {
				continue;
			}
			message.addRecipient(first ? Message.RecipientType.TO : Message.RecipientType.CC, new InternetAddress(receivers[i]));
			first = false;
		}
		message.setSentDate(Calendar.getInstance().getTime());
		message.setSubject(subject == null ? "" : subject, "UTF-8");
		MimeMultipart multipart = new MimeMultipart("mixed");
		MimeBodyPart text = new MimeBodyPart();
		text.setText(body == null ? "" : body, "UTF-8");
		multipart.addBodyPart(text);
		MimeBodyPart file = new MimeBodyPart();
		file.setDataHandler(new DataHandler(new ByteArrayDataSource(bytes == null ? new byte[0] : bytes, encrypted ? "application/octet-stream" : "application/pdf")));
		file.setFileName(filename);
		multipart.addBodyPart(file);
		message.setContent(multipart);
		SMTPTransport transport = (SMTPTransport) session.getTransport("smtp");
		try {
			if (Edi3Util.toNull(getSendUsername(), 0) == null) {
				transport.connect(host, port, null, null);
			} else {
				transport.connect(host, port, getSendUsername(), getSendPassword());
			}
			transport.sendMessage(message, message.getAllRecipients());

			Edi3Response response = new Edi3Response();
			response.setType(edi.getType());
			response.setMessageId(edi.getMessageId());
			response.setSent(edi.getSent());
			response.setTest(edi.isTest());
			response.setMessage(transport.getLastServerResponse());
			return response;
		} finally {
			try {
				transport.close();
			} catch (MessagingException ignored) {
			}
		}
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Pulls the PDF of the next message from the Edi-Bot-3-provider. {@link #getPullUrl()} must be filled for that.
	 * With reliable messaging this call only pulls the next message without deleting it from the server. Call
	 * {@link #acknowledgePull(Edi3Response)} to delete the message from the queue so the next message call be pulled.
	 * This enables reliable messaging with the server because no message can be lost if the client or the server wents 
	 * down during transmissions. Reliabable messaging is enabled, when {@link #getPullAcknowledgeUrl()} is filled with 
	 * a URL for acknowledgement.
	 * Without reliable messaging, Edi-Bot-3-messages are deleted from the queue after they were pulled with this
	 * function here. Nevertheless {@link #acknowledgePull(Edi3Response)} can be called to be sure.
	 *
	 * @return The bytes of the Edi-Bot-3-PDF. Use {@link Edi3Pdf#deserializeBytes(byte[])} to generate the
	 * {@link org.apache.pdfbox.pdmodel.PDDocument} then extract the Edi-Bot-3-message using 
	 * {@link Edi3Pdf#getEdi3(PDDocument)}. The sender of the document can be verified by 
	 * {@link Edi3Pdf#verifySignature(PDDocument, X509Certificate)} the to public key downloaded from the EDI-BOT-HUB.
	 * See {@link com.edi_bot.edi3example.client.ExampleClient} for an example.
	 * {@link org.apache.pdfbox.pdmodel.PDDocument} then
	 * @throws Exception        If sending or receiving the message was rejected by the webservice or if essential parts
	 *                          of the message are missing.
	 * @throws ConnectException If this application couldn't connect to the webservice. This ConnectException requests
	 *                          you to try it again later.
	 */
	public byte[] receivePull() throws Exception {
		if (Edi3Util.toNull(getPullUrl(), 0) == null) {
			throw new Exception("${ErrorMissing}");
		}
		return callBytes(getPullUrl(), null, getPullUsername(), getPullPassword(), null, "application/pdf", "GET", null, 60);
	}

	/**
	 * Acknowledges that the pulled Edi-Bot-3-message can be deleted.
	 *
	 * @param ediresponse The (optional) response of the client to the pulled Edi-Bot-3-message, it can also be
	 *                    {@code null}.
	 * @throws Exception        If sending or receiving the message was rejected by the webservice.
	 * @throws ConnectException If this application couldn't connect to the webservice. This ConnectException requests
	 *                          you to try it again later.
	 */
	public void acknowledgePull(Edi3Response ediresponse) throws Exception {
		if (Edi3Util.toNull(getPullAcknowledgeUrl(), 0) == null) {
			return; // No acknoledgement => No reliable messaging
		}
		callBytes(getPullAcknowledgeUrl(), Edi3Util.getGson().toJson(ediresponse).getBytes(StandardCharsets.UTF_8), getPullUsername(), getPullPassword(), null, "application/json", "POST", null, 60);
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Pulls the attached file of the next message from the e-mail account
	 * ({@link #getReceiveUrl()}, {@link #getReceiveType()}, {@link #getReceiveUsername()},
	 * {@link #getReceivePassword()}, {@link #getReceiveFolder()}). {@link #getReceiveUrl()} must be filled for that.
	 * {@link #getReceiveFolder()} is {@code INBOX} when it returns {@code null}.
	 * Only the oldest message is downloaded. That message is deleted before this method returns, so the next call
	 * receives the message after it.
	 *
	 * @return The bytes of the Edi-Bot-3 file. This is the PDF, or the encrypted file accepted by
	 * {@link #decrypt(byte[])}. Use {@link Edi3Pdf#deserializeBytes(byte[])} to generate the
	 * {@link org.apache.pdfbox.pdmodel.PDDocument} then extract the Edi-Bot-3-message using
	 * {@link Edi3Pdf#getEdi3(PDDocument)}. The sender of the document can be verified by
	 * {@link Edi3Pdf#verifySignature(PDDocument, X509Certificate)} with the public key downloaded from the EDI-BOT-HUB.
	 * See {@link com.edi_bot.edi3example.client.ExampleClient} for an example.
	 * {@code null} when the mailbox has no message.
	 * @throws Exception If the mail server rejects the connection, or if the message has no Edi-Bot-3 file. A message
	 *                   without that file is still deleted.
	 */
	public byte[] receiveEmail() throws Exception {
		if (getReceiveType() != RECEIVETYPE110 && getReceiveType() != RECEIVETYPE143 && getReceiveType() != RECEIVETYPE993 && getReceiveType() != RECEIVETYPE995) {
			throw new Exception("${ErrorMismatch|" + getReceiveType() + "}");
		}
		String host = Edi3Util.toNull(getReceiveUrl(), 0);
		if (host == null) {
			throw new Exception("${ErrorMissing|${Edi3Url}}");
		}
		if (host.startsWith("imap://")) {
			host = host.substring("imap://".length());
		} else if (host.startsWith("imaps://")) {
			host = host.substring("imaps://".length());
		} else if (host.startsWith("pop3://")) {
			host = host.substring("pop3://".length());
		} else if (host.startsWith("pop3s://")) {
			host = host.substring("pop3s://".length());
		}
		int slash = host.indexOf('/');
		if (slash >= 0) {
			host = host.substring(0, slash);
		}
		int port = getReceiveType();
		int colon = host.lastIndexOf(':');
		if (colon > 0 && host.indexOf(':') == colon) {
			String number = host.substring(colon + 1);
			boolean digits = number.length() > 0;
			int i = -1;
			while (digits && ++i < number.length()) {
				digits = number.charAt(i) >= '0' && number.charAt(i) <= '9';
			}
			if (digits) {
				port = Integer.parseInt(number);
				host = host.substring(0, colon);
			}
		}
		if (host.length() == 0 || port <= 0) {
			throw new Exception("${ErrorMissing|${Edi3Url}}");
		}
		if (Edi3Util.toNull(getReceiveUsername(), 0) == null) {
			throw new Exception("${ErrorMissing|${Edi3Email}}");
		}
		String foldername = Edi3Util.toNull(getReceiveFolder(), 0);
		if (foldername == null) {
			foldername = "INBOX";
		}
		Properties properties = new Properties();
		String protocol;
		switch (getReceiveType()) {
			case RECEIVETYPE110:
				protocol = "pop3";
				properties.put("mail.store.protocol", protocol);
				properties.put("mail.pop3.port", Integer.toString(port));
				properties.put("mail.pop3.connectiontimeout", "20000");
				properties.put("mail.pop3.timeout", "20000");
				break;
			case RECEIVETYPE143:
				protocol = "imap";
				properties.put("mail.store.protocol", protocol);
				properties.put("mail.imap.port", Integer.toString(port));
				properties.put("mail.imap.connectiontimeout", "20000");
				properties.put("mail.imap.timeout", "20000");
				properties.put("mail.imap.partialfetch", "false");
				break;
			case RECEIVETYPE993:
				protocol = "imaps";
				properties.put("mail.store.protocol", protocol);
				properties.put("mail.imaps.port", Integer.toString(port));
				properties.put("mail.imaps.starttls.enable", "true");
				properties.put("mail.imaps.ssl.trust", "*");
				properties.put("mail.imaps.connectiontimeout", "20000");
				properties.put("mail.imaps.timeout", "20000");
				properties.put("mail.imaps.partialfetch", "false");
				break;
			case RECEIVETYPE995:
				protocol = "pop3s";
				properties.put("mail.store.protocol", protocol);
				properties.put("mail.pop3s.port", Integer.toString(port));
				properties.put("mail.pop3s.starttls.enable", "true");
				properties.put("mail.pop3s.ssl.trust", "*");
				properties.put("mail.pop3s.connectiontimeout", "20000");
				properties.put("mail.pop3s.timeout", "20000");
				break;
			default:
				throw new Exception("${ErrorMismatch|" + getReceiveType() + "}");
		}
		Session session = Session.getInstance(properties);
		Store store = null;
		Folder mailfolder = null;
		boolean opened = false;
		try {
			store = session.getStore(protocol);
			store.connect(host, port, getReceiveUsername(), getReceivePassword());
			mailfolder = store.getFolder(foldername);
			if (mailfolder == null || !mailfolder.exists()) {
				throw new Exception("${ErrorNotFound|" + foldername + "}");
			}
			mailfolder.open(Folder.READ_WRITE);
			opened = true; // POP3 isOpen() sends NOOP and closes without expunge when that fails
			int count = mailfolder.getMessageCount();
			Message message = null;
			int i = 0;
			while (message == null && ++i <= count) { // Message 1 is the oldest
				Message next = mailfolder.getMessage(i);
				if (next != null && !next.isSet(Flags.Flag.DELETED)) {
					message = next;
				}
			}
			if (message == null) {
				return null;
			}
			ByteArrayOutputStream raw = new ByteArrayOutputStream();
			message.writeTo(raw); // One message, parsed locally so a broken BODYSTRUCTURE cannot hide the file
			byte[] bytes = null;
			if (raw.size() > 0) {
				bytes = readEmailFile(new MimeMessage(session, new ByteArrayInputStream(raw.toByteArray())));
			}
			message.setFlag(Flags.Flag.DELETED, true); // Removed on close, so the next call reads the message after
			if (bytes == null || bytes.length == 0) {
				throw new Exception("${ErrorMissing|${Edi3Pdf}}");
			}
			return bytes;
		} finally {
			if (opened) {
				try {
					mailfolder.close(true);
				} catch (MessagingException ignored) {
				}
			}
			if (store != null) {
				try {
					store.close();
				} catch (MessagingException ignored) {
				}
			}
		}
	}

	/**
	 * The attached Edi-Bot-3 file of this message. Prefers a file named {@code edi-bot-3}, then a PDF, then an
	 * {@code application/octet-stream} file (the encrypted form written by {@link #sendEmail(Edi3, byte[], Edi3Hub)}).
	 */
	private static byte[] readEmailFile(Part part) throws Exception {
		byte[] bytes = findEmailFile(part, 3);
		if (bytes == null) {
			bytes = findEmailFile(part, 2);
		}
		if (bytes == null) {
			bytes = findEmailFile(part, 1);
		}
		return bytes;
	}

	/**
	 * The first attached file with this score. {@code 3} is a name starting with {@code edi-bot-3}, {@code 2} is a PDF,
	 * {@code 1} is {@code application/octet-stream}.
	 */
	private static byte[] findEmailFile(Part part, int wanted) throws Exception {
		if (part == null) {
			return null;
		}
		if (part.isMimeType("multipart/*")) {
			Object content = part.getContent();
			if (!(content instanceof Multipart)) {
				return null;
			}
			Multipart multipart = (Multipart) content;
			int i = -1;
			while (++i < multipart.getCount()) {
				byte[] bytes = findEmailFile(multipart.getBodyPart(i), wanted);
				if (bytes != null) {
					return bytes;
				}
			}
			return null;
		}
		if (part.isMimeType("message/rfc822")) {
			Object content = part.getContent();
			if (content instanceof Part) {
				return findEmailFile((Part) content, wanted);
			}
			return null;
		}
		if (emailFileScore(part) != wanted) {
			return null;
		}
		return readPartBytes(part);
	}

	/**
	 * {@code 3} when the file name starts with {@code edi-bot-3}, {@code 2} for a PDF, {@code 1} for
	 * {@code application/octet-stream}, otherwise {@code 0}.
	 */
	private static int emailFileScore(Part part) throws MessagingException {
		if (part == null || part.isMimeType("multipart/*")) {
			return 0;
		}
		String filename = emailFileName(part);
		String lower = filename == null ? null : filename.toLowerCase();
		if (lower != null && lower.startsWith("edi-bot-3")) {
			return 3;
		}
		if (part.isMimeType("application/pdf") || part.isMimeType("application/x-pdf") || (lower != null && lower.endsWith(".pdf"))) {
			return 2;
		}
		if (part.isMimeType("application/octet-stream")) {
			return 1;
		}
		return 0;
	}

	/**
	 * The file name of this part. An encoded MIME name is decoded.
	 */
	private static String emailFileName(Part part) throws MessagingException {
		String filename = Edi3Util.toNull(part.getFileName(), 0);
		if (filename == null || filename.indexOf("=?") < 0) {
			return filename;
		}
		try {
			return Edi3Util.toNull(MimeUtility.decodeText(filename), 0);
		} catch (Exception ignored) {
			return filename;
		}
	}

	/**
	 * The decoded bytes of this part.
	 */
	private static byte[] readPartBytes(Part part) throws Exception {
		InputStream in = part.getInputStream();
		if (in == null) {
			return null;
		}
		try {
			ByteArrayOutputStream out = new ByteArrayOutputStream();
			in.transferTo(out);
			byte[] bytes = out.toByteArray();
			if (bytes.length == 0) {
				return null;
			}
			return bytes;
		} finally {
			try {
				in.close();
			} catch (IOException ignored) {
			}
		}
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The web service of the EDI-BOT-HUB.
	 */
	public static final String URLHUB = "https://hub.edi-bot.net/-/hub_";

	/**
	 * The function to download the EDI-BOT-HUB information of a business partner.
	 */
	public static final String FUNCTIONGET = "get";

	/**
	 * The update the EDI-BOT-HUB information of the party of this client (public key + URL + username + password + IPs +
	 * e-mail-address).
	 */
	public static final String FUNCTIONUPDATE = "update";

	/**
	 * The module for the download of the EDI-BOT-HUB version.
	 */
	public static final String FUNCTIONVERSION = "version";

	/**
	 * The parameter name of the username.
	 */
	public static final String PARAUSERNAME = "U";

	/**
	 * The parameter name of the password.
	 */
	public static final String PARAPASSWORD = "W";

	/**
	 * The parameter name of the partner ID.
	 */
	public static final String PARAPARTNERPARTYID = "P";

	/**
	 * The parameter name of the marker, that the description of the extras should be downloaded as well.
	 */
	public static final String PARAWITHEXTRAS = "E";

	/**
	 * Check, if something of the EDI-BOT-HUB data of the partner changed, if so download it.
	 *
	 * @param partnerpartyid The ID of the partners company at the EDI-BOT-HUB.
	 */
	public Edi3Hub getHub(String partnerpartyid) throws Exception {
		if (partnerpartyid == null) {
			throw new Exception("${ErrorMissing|${Edi3Receiver}}");
		}
		Edi3Hub hub = loadHub(partnerpartyid);
		if (hub != null) {
			String url = URLHUB + FUNCTIONVERSION + "?" + PARAUSERNAME + "=" + toUrlAttribute(getHubUsername()) + "&" + PARAPASSWORD + "=" + toUrlAttribute(getHubPassword()) + "&" + PARAPARTNERPARTYID + "=" + toUrlAttribute(partnerpartyid);
			byte[] bytes = callBytes(url, null, null, null, "UTF-8", "text/plain", "GET", null, 30);
			if (bytes == null || bytes.length == 0) {
				return null;
			}
			long t = Long.parseLong(new String(bytes, "UTF-8"));
			if (t == 0) {
				return null;
			}
			Calendar version = Calendar.getInstance();
			version.setTimeInMillis(t);
			if (version != null && !version.after(hub.getVersion())) {
				return hub; // No new data in the EDI-BOT-HUB
			}
		}
		String url = URLHUB + FUNCTIONGET + "?" + PARAUSERNAME + "=" + toUrlAttribute(getHubUsername()) + "&" + PARAPASSWORD + "=" + toUrlAttribute(getHubPassword()) + "&" + PARAPARTNERPARTYID + "=" + toUrlAttribute(partnerpartyid) + "&" + PARAWITHEXTRAS + "=" + (isHubWithExtras() ? "1" : "0");
		byte[] bytes = callBytes(url, null, null, null, "UTF-8", "application/json", "GET", null, 30);
		if (bytes == null || bytes.length == 0) {
			throw new Exception("${ErrorNotFound|${Edi3Receiver} " + partnerpartyid + "}");
		}
		hub = Edi3Util.getGson().fromJson(new String(bytes, "UTF-8"), Edi3Hub.class);
		storeHub(hub);
		return hub;
	}

	/**
	 * Uploads the data from this client () to the EDI-BOT-HUB to be used by business partners.
	 */
	protected void updateHub() throws Exception {
		String url = URLHUB + FUNCTIONUPDATE + "?" + PARAUSERNAME + "=" + toUrlAttribute(getHubUsername()) + "&" + PARAPASSWORD + "=" + toUrlAttribute(getHubPassword());
		byte[] bytes = callBytes(url, null, null, null, "UTF-8", "application/json", "GET", null, 30);
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The username, when sending a token/bearer (e.g. for OAuth2).
	 */
	public static final String USERNAMEBEARER = "Bearer";

	/**
	 * Call of a web-service with a byte[]-request and a byte[]-aswer.
	 *
	 * @param url         URL of the web-service.
	 * @param request     The request as bytes.
	 * @param username    The username for the call.
	 * @param password    The password for the call.
	 * @param charset     The charset used for request and response.
	 * @param mimetype    The MIME-type of the request and response.
	 * @param httpmethod  The HTTP-httpmethod to use like "GET", "POST", "PUT" (null=use default)
	 * @param moreheaders The Map of headers to set.
	 * @param timeout     The seconds to wait for a connection.
	 * @throws Exception If the current call cannot be issued.
	 */
	public static byte[] callBytes(String url, byte[] request, String username, String password, String charset, String mimetype, String httpmethod, Map<String, Object> moreheaders, int timeout) throws Exception {
		url = Edi3Util.toNull(url, 0);
		if (url == null) {
			throw new Exception("${ErrorMissing|${Edi3Url}}");
		}
		if (timeout == 0) {
			timeout = 12; // Default
		}
		if (charset == null) {
			charset = "UTF-8";
		}
		if (mimetype != null && mimetype.startsWith("text/") && !mimetype.contains("charset=")) {
			mimetype = mimetype + "; charset=" + charset;
		}
		HttpURLConnection uc = null;
		int responsecode = HttpURLConnection.HTTP_OK;
		String responsemessage = null;
		byte[] bytes = null;
		try {
			HttpURLConnection.setFollowRedirects(false);
			HttpsURLConnection.setFollowRedirects(false);

			URL u = new URL(url.replace(" ", "%20").replace("@", "%40"));
			uc = (HttpURLConnection) u.openConnection();
			uc.setConnectTimeout(timeout * 1000);
			uc.setDoOutput(request != null && request.length > 0);
			uc.setDoInput(true);
			if (httpmethod != null) {
				uc.setRequestMethod(httpmethod);
			}
			// uc.setRequestProperty("accept", "*/*"); // Overwrite "text/html, image/gif, image/jpeg, *; q=.2, STAR/STAR; q=.2"
			if (mimetype != null) {
				uc.setRequestProperty("content-type", mimetype);
			}
			if (Edi3Util.toNull(username, 0) != null) {
				if (USERNAMEBEARER.equals(username)) {
					uc.setRequestProperty("authorization", "Bearer " + password); // "Bearer" is case-sensitive (at least a xAI)
				} else {
					uc.setRequestProperty("authorization", "Basic " + Base64.getEncoder().encodeToString((username + ":" + (password == null ? "" : password)).getBytes(charset)));
				}
			}
			if (moreheaders != null) {
				for (String iheader : moreheaders.keySet()) {
					if (Edi3Util.toNull((String) moreheaders.get(iheader), 0) != null) {
						uc.setRequestProperty(iheader, Edi3Util.toNull((String) moreheaders.get(iheader), 0));
					}
				}
			}
			if (request != null && request.length > 0) {
				OutputStream out = uc.getOutputStream();
				out.write(request);
				out.close();
			}
			if (uc.getInputStream() != null) {
				ByteArrayOutputStream bos = new ByteArrayOutputStream();
				uc.getInputStream().transferTo(bos);
				bos.close();
				uc.getInputStream().close();
				bytes = bos.toByteArray();
				if (moreheaders != null) {
					moreheaders.clear();
					try {
						Iterator<String> iter = uc.getHeaderFields().keySet().iterator();
						while (iter.hasNext()) {
							String header = iter.next();
							if (header != null) {
								List<String> list = uc.getHeaderFields().get(header);
								if (list != null && list.size() > 0) {
									moreheaders.put(header, (list.size() == 1 ? list.get(0) : list.toString()));
								}
							}
						}
					} catch (Exception ignored) {
					}
				}
			}
		} catch (Exception e) {
			if (uc != null && uc.getErrorStream() != null) {
				ByteArrayOutputStream bos = new ByteArrayOutputStream();
				uc.getErrorStream().transferTo(bos);
				bos.close();
				uc.getErrorStream().close();
				bytes = bos.toByteArray();
			}
			responsecode = (uc == null ? HttpURLConnection.HTTP_INTERNAL_ERROR : uc.getResponseCode());
			responsemessage = e.getMessage(); // There might be the URL in the error message
		} finally {
			if (uc != null) {
				responsecode = uc.getResponseCode();
				uc.disconnect();
			}
		}
		if (bytes != null && responsecode >= HttpURLConnection.HTTP_OK && responsecode < HttpURLConnection.HTTP_MULT_CHOICE) {
			return bytes;
		}
		String response = (bytes == null || bytes.length == 0 ? "HTTP " + responsecode + (responsemessage == null ? "" : ": " + responsemessage) : new String(bytes, charset));
		throw new Exception(response);
	}

	/**
	 * Returns the HTML version of the text for attributes in links (with escaped characters, if needed).
	 */
	public static String toUrlAttribute(String text) {
		if (text == null) {
			return "";
		}
		StringBuilder o = new StringBuilder();
		byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
		int i = -1;
		while (++i < bytes.length) {
			switch (bytes[i]) {
				case '%': {
					o.append("%25");
					break;
				}
				case ' ': {
					o.append("%20");
					break;
				}
				case '\"': {
					o.append("%22");
					break;
				}
				case '#': {
					o.append("%23");
					break;
				}
				case '&': {
					o.append("%26");
					break;
				}
				case '\'': {
					o.append("%27");
					break;
				}
				case '(': {
					o.append("%28");
					break;
				}
				case ')': {
					o.append("%29");
					break;
				}
				case '*': {
					o.append("%2A");
					break;
				}
				case '+': {
					o.append("%2B");
					break;
				}
				case '/': {
					o.append("%2F");
					break;
				}
				case ':': {
					o.append("%3A");
					break;
				}
				case '<': {
					o.append("%3C");
					break;
				}
				case '=': {
					o.append("%3D");
					break;
				}
				case '>': {
					o.append("%§E");
					break;
				}
				case '?': {
					o.append("%3F");
					break;
				}
				case '[': {
					o.append("%5B");
					break;
				}
				case ']': {
					o.append("%5D");
					break;
				}
				case '{': {
					o.append("%7B");
					break;
				}
				case '|': {
					o.append("%7C");
					break;
				}
				case '}': {
					o.append("%7D");
					break;
				}
				case '\n': {
					o.append("%0D%0A");
					break;
				}
				case '\r': {
					break;
				}
				case '\t': {
					o.append("%20%20%20%20");
					break;
				}
				default: {
					o.append((char) bytes[i]);
					break;
				}
			}
		}
		return o.toString();
	}
}
