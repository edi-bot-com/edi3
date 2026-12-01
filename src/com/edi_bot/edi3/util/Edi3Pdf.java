package com.edi_bot.edi3.util;

import com.edi_bot.edi3.bean.Edi3;
import com.edi_bot.edi3.bean.Edi3Extra;
import com.edi_bot.edi3.bean.Edi3ExtraAmount;
import com.edi_bot.edi3.bean.Edi3ExtraDate;
import com.edi_bot.edi3.bean.Edi3ExtraId;
import com.edi_bot.edi3.bean.Edi3ExtraText;
import com.edi_bot.edi3.bean.Edi3ExtraUrl;
import com.edi_bot.edi3.bean.Edi3ExtraValue;
import com.edi_bot.edi3.bean.Edi3Extras;
import com.edi_bot.edi3.bean.Edi3Item;
import com.edi_bot.edi3.bean.Edi3Parent;
import com.edi_bot.edi3.bean.Edi3Party;
import com.edi_bot.edi3.bean.Edi3Tax;
import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.security.spec.MGF1ParameterSpec;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.pdmodel.PDDocumentNameDictionary;
import org.apache.pdfbox.pdmodel.PDEmbeddedFilesNameTreeNode;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream.AppendMode;
import org.apache.pdfbox.pdmodel.PageMode;
import org.apache.pdfbox.pdmodel.common.PDMetadata;
import org.apache.pdfbox.pdmodel.common.PDNameTreeNode;
import org.apache.pdfbox.pdmodel.common.PDPageLabelRange;
import org.apache.pdfbox.pdmodel.common.PDPageLabels;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;
import org.apache.pdfbox.pdmodel.common.filespecification.PDEmbeddedFile;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionURI;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationLink;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SignatureInterface;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitRectangleDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageFitWidthDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageXYZDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDDocumentOutline;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem;
import org.apache.pdfbox.util.Matrix;
import org.apache.xmpbox.XMPMetadata;
import org.apache.xmpbox.schema.PDFAIdentificationSchema;
import org.apache.xmpbox.xml.XmpSerializer;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cms.CMSAlgorithm;
import org.bouncycastle.cms.CMSAuthEnvelopedData;
import org.bouncycastle.cms.CMSAuthEnvelopedDataGenerator;
import org.bouncycastle.cms.CMSEnvelopedData;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.CMSProcessableByteArray;
import org.bouncycastle.cms.CMSSignedData;
import org.bouncycastle.cms.CMSSignedDataGenerator;
import org.bouncycastle.cms.RecipientInformation;
import org.bouncycastle.cms.RecipientInformationStore;
import org.bouncycastle.cms.SignerInformation;
import org.bouncycastle.cms.SignerInformationVerifier;
import org.bouncycastle.cms.jcajce.JcaSignerInfoGeneratorBuilder;
import org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder;
import org.bouncycastle.cms.jcajce.JceCMSContentEncryptorBuilder;
import org.bouncycastle.cms.jcajce.JceKeyTransAuthEnvelopedRecipient;
import org.bouncycastle.cms.jcajce.JceKeyTransEnvelopedRecipient;
import org.bouncycastle.cms.jcajce.JceKeyTransRecipientInfoGenerator;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.openssl.PEMKeyPair;
import org.bouncycastle.openssl.PEMParser;
import org.bouncycastle.openssl.jcajce.JcaPEMKeyConverter;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.OutputAEADEncryptor;
import org.bouncycastle.operator.OutputEncryptor;
import org.bouncycastle.operator.jcajce.JcaAlgorithmParametersConverter;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.bouncycastle.operator.jcajce.JcaDigestCalculatorProviderBuilder;
import org.bouncycastle.operator.jcajce.JceAsymmetricKeyWrapper;

/**
 * Renders an {@link Edi3} message as a PDF/A-3 that a person can read, and stores the JSON inside that PDF.
 *
 * <p>{@link #serialize(Edi3, byte[], boolean)} is the call that builds the file. Pass the sender's logo as PNG bytes,
 * or {@code null}. Pass {@code true} for {@code embedmessage} so an ERP system can later read the JSON back with
 * {@link #getEdi3}. The page is A4 unless you pass another media box. Labels come from {@code language.json}
 * in the language of the message.
 *
 * <p>Drawing numbers, weights, barcodes and links are not columns. They are printed from {@link Edi3Extras}.
 * Further files can be added to the same PDF using
 * {@link #embedFile(PDDocument, byte[], String, String, Calendar, boolean)}.
 * {@link #serializeBytes} and {@link #deserializeBytes} turn the PDFBox document into the bytes you store or send.
 * {@link #serializeBytesAndSignature} signs those bytes with a private key. {@link #isSignature} and
 * {@link #verifySignature} read that signature back. The certificate stays with the caller.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3Pdf {
	/**
	 * Bookmark root under which the PDF stores the positions of the header, the lines and the totals.
	 * Readers that open the outline see this title, {@code Edi3}.
	 */
	public static final String BOOKMARKTITLE = "Edi3";

	/**
	 * The filename of a Edi-Bot-3-JSON embedded in the PDF.
	 */
	public static final String FILENAMEEDI3 = "edi3.json";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Builds the PDF for this message on A4, in the language stored on the message (or English).
	 * This is the usual call. The returned document is still open. Save it with {@link #serializeBytes} and close it.
	 *
	 * @param edi          The message. {@code null} returns {@code null}.
	 * @param logopng      PNG bytes of the sender's logo, or {@code null} to leave the corner empty.
	 * @param embedmessage When {@code true}, the JSON is attached under a name ending in {@code _edi3.json}.
	 */
	public static PDDocument serialize(Edi3 edi, byte[] logopng, boolean embedmessage) throws Exception {
		return serialize(edi, logopng, null, null, edi == null || edi.getLanguage() == null ? "EN" : edi.getLanguage(), null, null, embedmessage);
	}

	/**
	 * Builds the PDF for this message with an explicit page size and formatting.
	 * The returned document is still open. The result is a PDF/A-3b: the visible pages plus the attached JSON.
	 *
	 * @param edi            The message. {@code null} returns {@code null}.
	 * @param logopng        PNG bytes of the sender's logo, or {@code null}.
	 * @param mediabox       Page size in PDF points. {@code null} means A4.
	 * @param artbox         Rectangle the text is laid out in. {@code null} means a margin of 15 mm, and 40 mm at the bottom.
	 * @param language       Language of the labels: {@code EN}, {@code DE}, {@code FR} or {@code IT}. {@code null} uses the message.
	 * @param calendarformat {@link java.text.SimpleDateFormat} pattern for the dates. {@code null} means {@code MM/dd/yyyy} in English and {@code dd.MM.yyyy} otherwise.
	 * @param doubleformat   {@link java.text.DecimalFormat} pattern. {@code null} means two decimal places.
	 * @param embedmessage   When {@code true}, the JSON is attached to the PDF.
	 */
	public static PDDocument serialize(Edi3 edi, byte[] logopng, PDRectangle mediabox, PDRectangle artbox, String language, String calendarformat, String doubleformat, boolean embedmessage) throws Exception {
		if (edi == null) {
			return null;
		}
		return (new Edi3Pdf(edi, logopng, mediabox, artbox, language, calendarformat, doubleformat, embedmessage)).serialize();
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Writes the PDFBox document to bytes, with encryption removed, so the bytes can be stored or mailed.
	 * Throws when {@code pdf} is {@code null}. The caller still closes the document.
	 */
	public static byte[] serializeBytes(PDDocument pdf) throws Exception {
		if (pdf == null) {
			throw new Exception("${ErrorMissing|${Edi3Pdf}}");
		}
		pdf.setAllSecurityToBeRemoved(true);
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		pdf.save(out);
		out.close();
		return out.toByteArray();
	}

	/**
	 * Writes the PDFBox document to bytes and signs those bytes with {@code privatekey}.
	 * Encryption is removed, as in {@link #serializeBytes}. The signature is invisible, so the pages and the PDF/A
	 * markers stay as they are. Keep the certificate and pass it to {@link #verifySignature}. Throws when
	 * {@code pdf} or {@code privatekey} is {@code null}. Accepted key algorithms are RSA, EC and DSA.
	 * The caller still closes {@code pdf}.
	 */
	public static byte[] serializeBytesAndSignature(PDDocument pdf, PrivateKey privatekey) throws Exception {
		if (pdf == null) {
			throw new Exception("${ErrorMissing|${Edi3Pdf}}");
		}
		if (privatekey == null) {
			return serializeBytes(pdf);
		}

		String algorithm = signatureAlgorithm(privatekey);
		// A signature is an incremental update, which needs a document loaded from bytes. Sign that copy.
		byte[] unsigned = serializeBytes(pdf);
		PDDocument tosign = PDDocument.load(unsigned);
		try {
			PDSignature signature = new PDSignature();
			signature.setFilter(PDSignature.FILTER_ADOBE_PPKLITE);
			signature.setSubFilter(PDSignature.SUBFILTER_ADBE_PKCS7_DETACHED);
			signature.setSignDate(Calendar.getInstance());
			tosign.addSignature(signature, new PdfPrivateKeySigner(privatekey, algorithm));
			ByteArrayOutputStream out = new ByteArrayOutputStream();
			tosign.saveIncremental(out);
			out.close();
			return out.toByteArray();
		} finally {
			tosign.close();
		}
	}

	/**
	 * Opens PDF bytes as a PDFBox document. Returns {@code null} when {@code bytes} is {@code null}.
	 * Use this before {@link #getEdi3} when the PDF arrived as a file.
	 * A signed file opens here as well. Pass that document to {@link #isSignature} and {@link #verifySignature}.
	 */
	public static PDDocument deserializeBytes(byte[] bytes) throws Exception {
		if (bytes == null) {
			return null;
		}
		return PDDocument.load(bytes);
	}

	/**
	 * {@code true} when {@code pdf} contains a digital signature.
	 * An unsigned document returns {@code false}. Throws when {@code pdf} is {@code null}.
	 */
	public static boolean isSignature(PDDocument pdf) throws Exception {
		if (pdf == null) {
			throw new Exception("${ErrorMissing|${Edi3Pdf}}");
		}
		List<PDSignature> signatures = pdf.getSignatureDictionaries();
		if (signatures == null || signatures.isEmpty()) {
			return false;
		}
		int i = -1;
		while (++i < signatures.size()) {
			if (hasSignatureBytes(signatures.get(i))) {
				return true;
			}
		}
		return false;
	}

	/**
	 * {@code true} when every signature on {@code pdf} was made with the private key of {@code publickey}
	 * and the signed bytes are unchanged.
	 * Returns {@code false} for an unsigned document, a different key, or a file whose signed bytes changed.
	 * {@code pdf} must be the document opened from those signed bytes, for example with {@link #deserializeBytes}.
	 * Throws when {@code pdf} or {@code publickey} is {@code null}.
	 */
	public static boolean verifySignature(PDDocument pdf, X509Certificate publickey) throws Exception {
		if (pdf == null) {
			throw new Exception("${ErrorMissing|${Edi3Pdf}}");
		}
		if (publickey == null) {
			throw new Exception("${ErrorMissing|${Edi3PublicKey}}");
		}
		List<PDSignature> signatures = pdf.getSignatureDictionaries();
		if (signatures == null || signatures.isEmpty()) {
			return false;
		}
		byte[] file = loadedBytes(pdf);
		SignerInformationVerifier verifier = new JcaSimpleSignerInfoVerifierBuilder().build(publickey);
		boolean found = false;
		int i = -1;
		while (++i < signatures.size()) {
			PDSignature signature = signatures.get(i);
			if (!hasSignatureBytes(signature)) {
				continue;
			}
			found = true;
			if (!verifySignature(signature, file, verifier)) {
				return false;
			}
		}
		return found;
	}

	/**
	 * CMS signer identifier written into the signature. Signing receives only a private key.
	 * {@link #verifySignature} brings the certificate. This identifier is a fixed placeholder.
	 */
	private static final byte[] SIGNER_IDENTIFIER = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

	/**
	 * JCA signature name for this private key. RSA, EC and DSA are signed with SHA-256.
	 */
	private static String signatureAlgorithm(PrivateKey privatekey) throws Exception {
		String algorithm = privatekey.getAlgorithm();
		if (algorithm == null) {
			throw new Exception("${ErrorMissing|${Edi3PrivateKey}}");
		}
		if ("RSA".equalsIgnoreCase(algorithm)) {
			return "SHA256withRSA";
		}
		if ("EC".equalsIgnoreCase(algorithm) || "ECDSA".equalsIgnoreCase(algorithm)) {
			return "SHA256withECDSA";
		}
		if ("DSA".equalsIgnoreCase(algorithm)) {
			return "SHA256withDSA";
		}
		throw new Exception("${ErrorNotFound|" + algorithm + "}");
	}

	/**
	 * {@code true} when the signature dictionary holds signature bytes.
	 */
	private static boolean hasSignatureBytes(PDSignature signature) {
		if (signature == null) {
			return false;
		}
		byte[] contents = signature.getContents();
		if (contents == null || contents.length == 0) {
			return false;
		}
		int i = -1;
		while (++i < contents.length) {
			if (contents[i] != 0) {
				return true;
			}
		}
		return false;
	}

	/**
	 * {@code true} when this PKCS#7 signature covers {@code file} and {@code verifier} accepts it.
	 * A signature that cannot be parsed fails the check.
	 */
	private static boolean verifySignature(PDSignature signature, byte[] file, SignerInformationVerifier verifier) {
		ASN1InputStream asn1 = null;
		try {
			byte[] signed = signature.getSignedContent(file);
			byte[] contents = signature.getContents(file);
			if (signed == null || signed.length == 0 || contents == null || contents.length == 0) {
				return false;
			}
			// The reserved /Contents slot is padded with zeros. Read one CMS object and leave the padding.
			asn1 = new ASN1InputStream(new ByteArrayInputStream(contents));
			ASN1Primitive object = asn1.readObject();
			if (object == null) {
				return false;
			}
			ContentInfo info = ContentInfo.getInstance(object);
			if (info == null) {
				return false;
			}
			CMSSignedData cms = new CMSSignedData(new CMSProcessableByteArray(signed), info);
			Iterator<SignerInformation> signers = cms.getSignerInfos().getSigners().iterator();
			if (!signers.hasNext()) {
				return false;
			}
			while (signers.hasNext()) {
				if (!signers.next().verify(verifier)) {
					return false;
				}
			}
			return true;
		} catch (CMSException e) {
			return false;
		} catch (IOException e) {
			return false;
		} catch (IllegalArgumentException e) {
			return false;
		} finally {
			if (asn1 != null) {
				try {
					asn1.close();
				} catch (IOException e) {
					// The check has already finished. Closing the parser cannot change the result.
				}
			}
		}
	}

	/**
	 * The bytes {@code pdf} was opened from. The signature byte range is an offset into that file.
	 * PDFBox keeps the file in a private field, so the check reads it back and restores the read position.
	 */
	private static byte[] loadedBytes(PDDocument pdf) throws Exception {
		Field field = PDDocument.class.getDeclaredField("pdfSource");
		field.setAccessible(true);
		RandomAccessRead source = (RandomAccessRead) field.get(pdf);
		if (source == null || source.isClosed()) {
			throw new Exception("${ErrorMissing|${Edi3Pdf}}");
		}
		long position = source.getPosition();
		try {
			long length = source.length();
			if (length <= 0 || length > Integer.MAX_VALUE) {
				throw new Exception("${ErrorMissing|${Edi3Pdf}}");
			}
			byte[] bytes = new byte[(int) length];
			source.seek(0);
			int offset = 0;
			while (offset < bytes.length) {
				int read = source.read(bytes, offset, bytes.length - offset);
				if (read < 0) {
					throw new Exception("${ErrorMissing|${Edi3Pdf}}");
				}
				offset += read;
			}
			return bytes;
		} finally {
			source.seek(position);
		}
	}

	/**
	 * Builds the PKCS#7 detached signature PDFBox writes into the reserved signature slot.
	 */
	private static final class PdfPrivateKeySigner implements SignatureInterface {
		private final PrivateKey Key;
		private final String Algorithm;

		private PdfPrivateKeySigner(PrivateKey key, String algorithm) {
			Key = key;
			Algorithm = algorithm;
		}

		@Override
		public byte[] sign(InputStream content) throws IOException {
			try {
				byte[] bytes = Edi3Util.toBytes(content);
				ContentSigner signer = new JcaContentSignerBuilder(Algorithm).build(Key);
				CMSSignedDataGenerator generator = new CMSSignedDataGenerator();
				generator.setDefiniteLengthEncoding(true);
				generator.addSignerInfoGenerator(new JcaSignerInfoGeneratorBuilder(new JcaDigestCalculatorProviderBuilder().build()).build(signer, SIGNER_IDENTIFIER));
				CMSSignedData signed = generator.generate(new CMSProcessableByteArray(bytes), false);
				return signed.getEncoded("DER");
			} catch (IOException e) {
				throw e;
			} catch (Exception e) {
				throw new IOException(e);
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
	public static boolean verify(PDDocument pdf, X509Certificate certificate) throws Exception {
		if (pdf == null) {
			throw new Exception("${ErrorMissing|${Edi3Pdf}}");
		}
		if (certificate == null) {
			throw new Exception("${ErrorMissing|${Edi3PublicKey}}");
		}
		List<PDSignature> signatures = pdf.getSignatureDictionaries();
		if (signatures == null || signatures.isEmpty()) {
			return false;
		}
		byte[] file = loadedBytes(pdf);
		SignerInformationVerifier verifier = new JcaSimpleSignerInfoVerifierBuilder().build(certificate);
		boolean found = false;
		int i = -1;
		while (++i < signatures.size()) {
			PDSignature signature = signatures.get(i);
			if (!hasSignatureBytes(signature)) {
				continue;
			}
			found = true;
			if (!verifySignature(signature, file, verifier)) {
				return false;
			}
		}
		return found;
	}

	/**
	 * RSA-OAEP with SHA-256 for the OAEP hash and for MGF1, which is what OpenSSL uses for {@code rsa_oaep_md:sha256}.
	 */
	protected static JceAsymmetricKeyWrapper getOaepWrapper(PublicKey key) throws Exception {
		OAEPParameterSpec oaep = new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);
		AlgorithmIdentifier identifier = new JcaAlgorithmParametersConverter().getAlgorithmIdentifier(PKCSObjectIdentifiers.id_RSAES_OAEP, oaep);
		return new JceAsymmetricKeyWrapper(identifier, key).setProvider(BouncyCastleProvider.PROVIDER_NAME);
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Encrypts the given bytes with the public key of the business partner (if the business partner allows it).
	 * The file is AES-256-GCM inside CMS, and the AES key is wrapped with RSA-OAEP SHA-256.
	 * This is the same result as:
	 * {@code openssl cms -encrypt -binary -stream -aes-256-gcm -in FILE.pdf -out FILE.enc -outform DER -recip CERTIFICATE.pem -keyopt rsa_padding_mode:oaep -keyopt rsa_oaep_md:sha256}
	 * A missing certificate returns {@code bytes} unchanged.
	 *
	 * @param bytes       The signed PDF.
	 * @param certificate The public certificate of the receiver.
	 * @return The encrypted bytes, or {@code bytes} when the receiver has no certificate.
	 * @throws Exception When the certificate cannot be read or the encryption fails.
	 */
	public static byte[] encrypt(byte[] bytes, X509Certificate certificate) throws Exception {
		if (bytes == null || bytes.length == 0 || certificate == null) {
			return bytes;
		}
		if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
			Security.addProvider(new BouncyCastleProvider());
		}
		JceKeyTransRecipientInfoGenerator recipient = new JceKeyTransRecipientInfoGenerator(certificate, getOaepWrapper(certificate.getPublicKey()));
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
	public static byte[] decrypt(byte[] bytes, PrivateKey key) throws Exception {
		if (bytes == null || bytes.length < 6 || key == null) {
			return bytes;
		}
		if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
			Security.addProvider(new BouncyCastleProvider());
		}
		int max = (bytes.length > 1024 ? 1024 : bytes.length);
		int i = 3;
		while (++i < max) { // Necessary within the first 1024 bytes
			if (bytes[i - 4] == '%' && bytes[i - 3] == 'P' && bytes[i - 2] == 'D' && bytes[i - 1] == 'F' && bytes[i] == '-') {
				return bytes; // This document seems to be a PDF
			}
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

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The X.509 certificate in {@code pem}, or {@code null} when the PEM is a key without a certificate.
	 */
	public static X509Certificate getCertificate(String pem) throws Exception {
		if (Edi3Util.toNull(pem, 0) == null) {
			return null;
		}
		if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
			Security.addProvider(new BouncyCastleProvider());
		}
		PEMParser parser = new PEMParser(new StringReader(pem));
		Object parsed = null;
		try {
			parsed = parser.readObject();
		} finally {
			try {
				parser.close();
			} catch (IOException ignored) {
			}
		}
		if (parsed == null) {
			return null;
		}
		if (parsed instanceof X509CertificateHolder) {
			return new JcaX509CertificateConverter().getCertificate((X509CertificateHolder) parsed);
		}
		throw new Exception("${ErrorMismatch|${Edi3PublicKey} / " + parsed.getClass().getCanonicalName() + "}");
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
	public static PrivateKey getPrivateKey(String pem) throws Exception {
		if (Edi3Util.toNull(pem, 0) == null) {
			return null;
		}
		if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
			Security.addProvider(new BouncyCastleProvider());
		}
		PEMParser parser = new PEMParser(new StringReader(pem));
		Object parsed = null;
		try {
			parsed = parser.readObject();
		} finally {
			try {
				parser.close();
			} catch (IOException ignored) {
			}
		}
		if (parsed == null) {
			return null;
		}
		JcaPEMKeyConverter converter = new JcaPEMKeyConverter();
		try {
			if (parsed instanceof PrivateKeyInfo) {
				return converter.getPrivateKey((PrivateKeyInfo) parsed);
			}
			if (parsed instanceof PEMKeyPair) {
				return converter.getKeyPair((PEMKeyPair) parsed).getPrivate();
			}
		} catch (Exception e) {
			throw new Exception("${ErrorMismatch|${Edi3PrivateKey}}" + (e.getMessage() == null ? "" : " / " + e.getMessage()));
		}
		throw new Exception("${ErrorMismatch|${Edi3PrivateKey}}");
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Prepares a renderer for A4 that embeds the JSON.
	 * Call {@link #serialize()} to build the pages. Prefer the static {@link #serialize(Edi3, byte[], boolean)}
	 * unless you need to draw into the same document afterwards.
	 *
	 * @param edi     The message.
	 * @param logopng PNG bytes of the sender's logo, or {@code null}.
	 */
	public Edi3Pdf(Edi3 edi, byte[] logopng) {
		this(edi, logopng, null, null, null, null, null, true);
	}

	/**
	 * Prepares a renderer for A4 that embeds the JSON, with an explicit language and number format.
	 *
	 * @param edi            The message.
	 * @param logopng        PNG bytes of the sender's logo, or {@code null}.
	 * @param language       {@code EN}, {@code DE}, {@code FR} or {@code IT}. {@code null} uses the message, then English.
	 * @param calendarformat Date pattern, or {@code null} for the language default.
	 * @param doubleformat   Decimal pattern, or {@code null} for two places.
	 */
	public Edi3Pdf(Edi3 edi, byte[] logopng, String language, String calendarformat, String doubleformat) {
		this(edi, logopng, null, null, language, calendarformat, doubleformat, true);
	}

	/**
	 * Prepares a renderer with a page size of your own.
	 *
	 * @param edi            The message.
	 * @param logopng        PNG bytes of the sender's logo, or {@code null}.
	 * @param mediabox       Page size in PDF points. {@code null} means A4.
	 * @param artbox         Area the text is laid out in. {@code null} means the standard margins.
	 * @param language       Label language. {@code null} uses the message, then English.
	 * @param calendarformat Date pattern, or {@code null} for the language default.
	 * @param doubleformat   Decimal pattern, or {@code null} for two places.
	 * @param embedmessage   When {@code true}, {@link #serialize()} attaches the JSON.
	 */
	public Edi3Pdf(Edi3 edi, byte[] logopng, PDRectangle mediabox, PDRectangle artbox, String language, String calendarformat, String doubleformat, boolean embedmessage) {
		M = edi;
		LogoPng = (logopng != null && logopng.length < 1024 * 1024 ? logopng : null);
		MediaBox = (mediabox == null ? new PDRectangle(toPt(210), toPt(297)) : mediabox);
		ArtBox = (artbox == null ? new PDRectangle(new BoundingBox(toPt(15), toPt(15), MediaBox.getWidth() - toPt(15), MediaBox.getHeight() - toPt(40))) : artbox);
		Language = language;
		if (Language == null) {
			Language = (M == null || M.getLanguage() == null ? "EN" : M.getLanguage());
		}
		CalendarFormat = new SimpleDateFormat(calendarformat == null ? ("EN".equals(Language) ? "MM/dd/yyyy" : "dd.MM.yyyy") : calendarformat);
		DoubleFormat = new DecimalFormat(doubleformat == null ? "0.00" : doubleformat);
		DoubleFormat.setDecimalFormatSymbols(new DecimalFormatSymbols(Locale.forLanguageTag(Language)));
		EmbedMessage = embedmessage;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Align: left.
	 */
	protected static final int LEFT = 0;

	/**
	 * Align: center.
	 */
	protected static final int CENTER = 1;

	/**
	 * Align: right.
	 */
	protected static final int RIGHT = 2;

	/**
	 * Color: black.
	 */
	protected static final Color COLORBLACK = new Color(0, 0, 0);

	/**
	 * Color: grey.
	 */
	protected static final Color COLORGREY = new Color(153, 153, 153);

	/**
	 * Color: yellow for warnings/errors.
	 */
	protected static final Color COLORYELLOW = new Color(255, 238, 102);

	/**
	 * Font: large, normal.
	 */
	protected static PdfFont FONTLN = new PdfFont(PDType1Font.HELVETICA, 15, 18, COLORBLACK);

	/**
	 * Font: medium, important.
	 */
	protected static PdfFont FONTMI = new PdfFont(PDType1Font.HELVETICA_BOLD, 10, 12, COLORBLACK);

	/**
	 * Font: medium, normal.
	 */
	protected static PdfFont FONTMN = new PdfFont(PDType1Font.HELVETICA, 10, 12, COLORBLACK);

	/**
	 * Font: medium, unimportant.
	 */
	protected static PdfFont FONTMU = new PdfFont(PDType1Font.HELVETICA, 10, 12, COLORGREY);

	/**
	 * Font: small, normal.
	 */
	protected static PdfFont FONTSN = new PdfFont(PDType1Font.HELVETICA, 7, 9, COLORBLACK);

	/**
	 * Font: small, unimportant.
	 */
	protected static PdfFont FONTSU = new PdfFont(PDType1Font.HELVETICA, 7, 9, COLORGREY);

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The message.
	 */
	protected Edi3 M = null;

	/**
	 * The bytes of the Logo (must be a PNG-file).
	 */
	protected byte[] LogoPng = null;

	/**
	 * The language of the resulting PDF ("EN", "DE").
	 */
	protected String Language = null;

	/**
	 * The format for timestamps.
	 */
	protected SimpleDateFormat CalendarFormat = null;

	/**
	 * Format for decimal values.
	 */
	protected DecimalFormat DoubleFormat = null;

	/**
	 * The size of the page.
	 */
	protected PDRectangle MediaBox = null;

	/**
	 * The size of the area to be filled on the page.
	 */
	protected PDRectangle ArtBox = null;

	/**
	 * If "true", the JSON of the message is embedded.
	 */
	protected boolean EmbedMessage = true;

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The PDF being rendered.
	 */
	protected PDDocument Pdf = null;

	/**
	 * The current bookmarks.
	 */
	protected Map<String, PdfPos> Bookmarks = new LinkedHashMap<>();

	/**
	 * The current image-buffer.
	 */
	protected Map<String, PDImageXObject> ImageBuffer = new LinkedHashMap<>();

	/**
	 * If "true", the customer is the sender of this message.
	 */
	protected boolean CustomerSender = true;

	/**
	 * If "true", the field "Arrival" should be printed in a forecast.
	 */
	protected boolean PrintingForecastArrival = false;

	/**
	 * If "true", items are being printed.
	 */
	protected boolean PrintingItem = false;

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Builds the pages for the message this renderer was constructed with, and returns the open document.
	 * The document is a PDF/A-3b. The title is the message type, the message id and the send date.
	 * When embedding was requested, the JSON is attached. The logo is drawn on every page.
	 * Returns {@code null} when no message was given. The caller saves and closes the document.
	 */
	public PDDocument serialize() throws Exception {
		if (M == null) {
			return null;
		}
		if (M.getLanguage() == null) {
			M.setLanguage("EN");
		}
		CustomerSender = Edi3Util.isCustomerOut(M.getType());

		try {
			String title = translate(Edi3Util.OPTIONTYPE + M.getType());
			if (title == null) {
				title = M.getType();
			}
			title = (title == null ? "" : title) + (M.getMessageId() == null ? "" : " " + M.getMessageId()) + (M.getSent() == null ? "" : " / " + formatCalendar(M.getSent()));
			Pdf = new PDDocument();
			PDDocumentInformation di = new PDDocumentInformation();
			Edi3Party sender = (CustomerSender ? M.getCustomer() : M.getSupplier());
			di.setAuthor(sender == null ? null : (sender.getName() != null ? sender.getName() : sender.getPartyId()));
			di.setCreator("edi-bot.com");
			di.setCreationDate(Calendar.getInstance());
			di.setTitle(title);
			di.setSubject(M.getSubject());
			Pdf.setDocumentInformation(di);
			PDPageLabels pl = Pdf.getDocumentCatalog().getPageLabels();
			if (pl == null) {
				pl = new PDPageLabels(Pdf);
			}
			PDPageLabelRange plr = new PDPageLabelRange();
			plr.setPrefix(null);
			plr.setStart(1);
			plr.setStyle(PDPageLabelRange.STYLE_DECIMAL);
			pl.setLabelItem(0, plr);
			Pdf.getDocumentCatalog().setPageLabels(pl);

			PDMetadata metadata = new PDMetadata(Pdf);
			Pdf.getDocumentCatalog().setMetadata(metadata);
			XMPMetadata xmp = XMPMetadata.createXMPMetadata();
			PDFAIdentificationSchema pdfaid = xmp.createAndAddPDFAIdentificationSchema();
			pdfaid.setConformance("B");
			pdfaid.setPart(3);
			pdfaid.setAboutAsSimple(di.getAuthor() == null ? "edi3" : di.getAuthor());
			XmpSerializer serializer = new XmpSerializer();
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			serializer.serialize(xmp, bos, false);
			metadata.importXMPMetadata(bos.toByteArray());
			Pdf.getDocumentCatalog().setPageMode(PageMode.USE_THUMBS);

			PdfPos pos = new PdfPos(1, toPt(198) + 6f * FONTMN.getLineHeight());
			PDPage page = getPage(pos.getP());
			PDRectangle artbox = page.getArtBox();

			Bookmarks.put("Start", new PdfPos(pos.getP(), artbox.getUpperRightY()));

			PdfPos posl = printHeaderLeft(pos.getP(), pos.getY());
			PdfPos posr = printHeaderRight(pos.getP(), artbox.getUpperRightY());
			pos.max(posl, posr);
			pos = printHeaderBottom(pos.getP(), pos.getY());
			printFooter(pos.getP(), pos.getY());
			pos = printBody(pos.getP(), pos.getY());

			Bookmarks.put("End", new PdfPos(pos.getP(), pos.getY()));

			if (EmbedMessage) {
				embedEdi3(Pdf, M);
			}

			List<String> b = new ArrayList<>();
			b.addAll(Bookmarks.keySet());
			int i = b.size();
			while (--i >= 0) {
				if (b.get(i) == null || b.get(i).length() == 0) {
					b.remove(i);
				}
			}
			i = -1;
			while (++i < b.size() - 1) {
				int j = i;
				while (++j < b.size()) {
					if (b.get(i).compareTo(b.get(j)) > 0) {
						String swap = b.get(i);
						b.set(i, b.get(j));
						b.set(j, swap);
					}
				}
			}
			i = -1;
			while (++i < b.size()) {
				setBookmark(Pdf, Bookmarks.get(b.get(i)).getP(), Bookmarks.get(b.get(i)).getY(), BOOKMARKTITLE, b.get(i));
			}

			if (LogoPng != null) {
				try {
					addImage("logo.png", LogoPng, "logo.png");
				} catch (Exception e) { // Ignore
				}
			}

			i = Pdf.getNumberOfPages() + 1;
			while (--i > 0) {
				endPdfLogo(i);
				endPdfFooterPage(i, title);
			}
			closeContentStreams();
		} catch (Throwable t) {
			if (Pdf != null) {
				Pdf.close();
			}
			throw new Exception(t);
		}
		return Pdf;
	}

	/**
	 * Draws the sender's logo in the top right of page {@code p}, when a PNG was supplied.
	 * {@link #serialize()} calls this once per page. Page numbers start at 1. A missing logo is ignored.
	 */
	public void endPdfLogo(int p) throws Exception {
		if (getImage("logo.png") != null) {
			try {
				PDPage page = getPage(p);
				float logomaxh = toPt(25);
				float logomaxw = ArtBox.getWidth() / 3f;
				drawImage(p, page.getMediaBox().getUpperRightY() - toPt(15), page.getMediaBox().getUpperRightX() - logomaxw - toPt(15), logomaxh, logomaxw, 9, "logo.png");
			} catch (Exception ignore) {
			}
		}
	}

	/**
	 * Draws {@code footer} along the bottom of page {@code p}.
	 * {@link #serialize()} passes the document title. Page numbers start at 1.
	 */
	public void endPdfFooterPage(int p, String footer) throws Exception {
		PDPage page = getPage(p);
		PDPageContentStream cs = getContentStream(p);
		cs.beginText();
		cs.setFont(FONTSU.getFont(), FONTSU.getFontHeight());
		cs.setNonStrokingColor(FONTSU.getColor());
		cs.newLineAtOffset(page.getArtBox().getLowerLeftX(), page.getArtBox().getLowerLeftY() - FONTMU.getLineHeight());
		cs.showText(toPdf(footer, FONTSU));
		cs.endText();
		String s = p + "/" + Pdf.getNumberOfPages();
		cs.beginText();
		cs.setFont(FONTMU.getFont(), FONTMU.getFontHeight());
		cs.setNonStrokingColor(FONTMU.getColor());
		cs.newLineAtOffset(page.getArtBox().getUpperRightX() - calcStringWidth(s, FONTMU), page.getArtBox().getLowerLeftY() - FONTMU.getLineHeight());
		cs.showText(toPdf(s, FONTMU));
		cs.endText();
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Prints the footer of the first page.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 */
	protected void printFooter(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		PDPage page = getPage(pos.getP());
		float labelunits = toPt(10);
		Edi3Party sender = (CustomerSender ? M.getCustomer() : M.getSupplier());
		Edi3Party receiver = (CustomerSender ? M.getSupplier() : M.getCustomer());
		String senderpath = (CustomerSender ? "Customer_" : "Supplier_");
		String receiverpath = (CustomerSender ? "Supplier_" : "Customer_");
		String s;

		List<String> wname = null;
		List<String> wsender = null;
		List<String> wreceiver = null;
		List<String> waddress = null;
		List<String> wbank = null;
		List<String> wlanguage = null;
		if (sender != null) {
			wname = wrapString(toW(4), FONTSN, false, sender.getName());
			s = sender.getStreet();
			if (sender.getPostalCode() != null || sender.getCity() != null) {
				s = (s == null ? null : s + " /");
				s = appendPlace(s, sender);
			}
			if (sender.getCountry() != null) {
				s = (s == null ? "" : s + " / ") + countryLabel(sender.getCountry());
			}
			waddress = wrapString(toW(6), FONTSU, false, s);
		}
		s = null;
		if (sender != null && sender.getBankIban() != null) {
			s = (s == null ? "" : s + " / ") + translate("Edi3PartyBankIbanShort") + " " + sender.getBankIban();
		}
		if (sender != null && sender.getBankBic() != null) {
			s = (s == null ? "" : s + " / ") + translate("Edi3PartyBankBicShort") + " " + sender.getBankBic();
		}
		wbank = wrapString(toW(6), FONTSU, false, s);
		s = null;
		if (sender != null && sender.getTaxPayerId() != null) {
			s = (s == null ? "" : s + " / ") + translate("Edi3PartyTaxPayerIdShort") + " " + sender.getTaxPayerId();
		}
		if (M.getLanguage() != null) {
			String language = translate(Edi3Util.OPTIONLANGUAGE + M.getLanguage());
			s = (s == null ? "" : s + " / ") + (language == null ? M.getLanguage() : language);
		}
		wlanguage = wrapString(toW(6), FONTSU, false, s);

		wsender = wrapString(toW(4) - labelunits, FONTSU, false, sender == null ? null : sender.getPartyId());
		wreceiver = wrapString(toW(4) - labelunits, FONTSU, false, receiver == null ? null : receiver.getPartyId());

		int rsum0 = (wname == null ? 0 : wname.size()) + (wsender == null ? 0 : wsender.size()) + (wreceiver == null ? 0 : wreceiver.size());
		int rsum4 = (waddress == null ? 0 : waddress.size()) + (wbank == null ? 0 : wbank.size()) + (wlanguage == null ? 0 : wlanguage.size());
		int rsum = (rsum0 > rsum4 ? rsum0 : rsum4);

		PDRectangle artbox = page.getArtBox();
		artbox.setLowerLeftY(0);
		page.setArtBox(artbox);

		pos = new PdfPos(pos.getP(), ArtBox.getLowerLeftY() + (FONTSU.getLineHeight() * rsum));
		PdfPos pos0 = printString(pos.getP(), pos.getY(), toX(0), toW(4), LEFT, FONTSN, wname, senderpath, senderpath + "Name");
		if (wsender != null && wsender.size() > 0) {
			printStringFix(pos0.getP(), pos0.getY(), toX(0), labelunits, LEFT, FONTSU, translate("Edi3SenderShort"));
			pos0 = printString(pos0.getP(), pos0.getY(), toX(0) + labelunits, toW(4) - labelunits, LEFT, FONTSU, wsender, senderpath + "PartyId");
		}
		if (wreceiver != null && wreceiver.size() > 0) {
			printStringFix(pos0.getP(), pos0.getY(), toX(0), labelunits, LEFT, FONTSU, translate("Edi3ReceiverShort"));
			printString(pos0.getP(), pos0.getY(), toX(0) + labelunits, toW(4) - labelunits, LEFT, FONTSU, wreceiver, receiverpath + "PartyId");
		}

		PdfPos pos4 = printString(pos.getP(), pos.getY(), toX(4), toW(6), LEFT, FONTSU, waddress, senderpath + "Street", senderpath + "PostalCode", senderpath + "City", senderpath + "Region", senderpath + "Country");
		pos4 = printString(pos4.getP(), pos4.getY(), toX(4), toW(6), LEFT, FONTSU, wbank, senderpath + "BankIban", senderpath + "BankBic");
		printString(pos4.getP(), pos4.getY(), toX(4), toW(6), LEFT, FONTSU, wlanguage, "Language");

		artbox.setLowerLeftY(ArtBox.getLowerLeftY() + (FONTSU.getLineHeight() * rsum) + toPt(2) + FONTMU.getLineHeight());
		page.setArtBox(artbox);
	}

	/**
	 * Prints the left side of the header.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printHeaderLeft(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		PDPage page = getPage(pos.getP() == 0 ? 1 : pos.getP());
		Edi3Party sender = (CustomerSender ? M.getCustomer() : M.getSupplier());
		Edi3Party receiver = (CustomerSender ? M.getSupplier() : M.getCustomer());
		String receiverpath = (CustomerSender ? "Supplier_" : "Customer_");
		String senderpath = (CustomerSender ? "Customer_" : "Supplier_");
		String s;

		pos = new PdfPos(pos.getP(), page.getMediaBox().getHeight() - toPt(45));
		if (sender == null) {
			s = null;
		} else {
			s = sender.getName();
			if (sender.getStreet() != null) {
				s = (s == null ? "" : s + " / ") + sender.getStreet();
			}
			if (sender.getCity() != null || sender.getPostalCode() != null) {
				s = (s == null ? "" : s + " /");
				s = appendPlace(s, sender);
			}
			if (sender.getCountry() != null) {
				s = (s == null ? "" : s + " / ") + countryLabel(sender.getCountry());
			}
		}
		pos = printStringFix(pos.getP(), pos.getY(), toX(0), toW(5), LEFT, FONTSN, s, senderpath + "Name");
		pos = drawLineHorizontal(pos.getP(), pos.getY(), toX(0), toW(5), 0, FONTMU.getColor());

		if (receiver != null) {
			pos = printString(pos.getP(), pos.getY(), toX(0), toW(5), LEFT, FONTMI, receiver.getName(), receiverpath, receiverpath + "Name");
			if (receiver.getStreet() != null) {
				pos.addY(-FONTMN.getLineHeight() * 0.5f);
				pos = printString(pos.getP(), pos.getY(), toX(0), toW(5), LEFT, FONTMN, receiver.getStreet(), receiverpath + "Street");
			}
			pos.addY(-FONTMN.getLineHeight() * 0.5f);
			if (receiver.getCity() != null || receiver.getPostalCode() != null) {
				s = appendPlace(null, receiver);
				pos = printString(pos.getP(), pos.getY(), toX(0), toW(5), LEFT, FONTMN, s, receiverpath + "PostalCode", receiverpath + "City", receiverpath + "Region");
			}
			pos = printString(pos.getP(), pos.getY(), toX(0), toW(5), LEFT, FONTMN, countryLabel(receiver.getCountry()), receiverpath + "Country");
			pos.addY(-FONTMN.getLineHeight() * 0.5f);
			if (receiver.getTaxPayerId() != null) {
				pos = printString(pos.getP(), pos.getY(), toX(0), toW(5) - toPt(10), LEFT, FONTSU, translate("Edi3PartyTaxPayerIdShort") + " " + receiver.getTaxPayerId(), receiverpath + "TaxPayerId");
			}
			if (receiver.getBankIban() != null) {
				pos = printString(pos.getP(), pos.getY(), toX(0), toW(5) - toPt(10), LEFT, FONTSU, translate("Edi3PartyBankIbanShort") + " " + receiver.getBankIban() + (receiver.getBankBic() == null ? "" : " / " + translate("Edi3PartyBankBicShort") + " " + receiver.getBankBic()), receiverpath + "BankIban", receiverpath + "BankBic");
			}
		}
		return pos;
	}

	/**
	 * Prints the right side of the header.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printHeaderRight(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		PDPage page = getPage(pos.getP());
		PDRectangle artbox = page.getArtBox();
		String tags = getHeaderTags(null);
		if (tags != null) {
			tags = tags.toUpperCase();

			PDPageContentStream cs = getContentStream(p);
			double d = Math.PI * 30.0 / 180.0;
			float w = toPt(72);
			float h = toPt(9);
			float t = FONTLN.getFont().getStringWidth(tags) * FONTLN.getFontHeight() / 1000f;
			float dwx = w * (float) Math.cos(d) / 2f;
			float dwy = w * (float) Math.sin(d) / 2f;
			float dhx = h * (float) Math.sin(d) / 2f;
			float dhy = h * (float) Math.cos(d) / 2f;
			float dtx = t * (float) Math.cos(d) / 2f + FONTLN.getFontHeight() * 0.75f * (float) Math.sin(d) / 2f;
			float dty = t * (float) Math.sin(d) / 2f - FONTLN.getFontHeight() * 0.75f * (float) Math.cos(d) / 2f;
			float centerx = artbox.getUpperRightX() - dwx - dhx;
			float centery = pos.getY() - dwy - dhy;

			cs.setLineWidth(FONTLN.getLineHeight() * 0.2f);
			cs.setStrokingColor(FONTLN.getColor());
			cs.moveTo(centerx - dwx - dhx, centery + dwy - dhy);
			cs.lineTo(centerx + dwx - dhx, centery - dwy - dhy);
			cs.lineTo(centerx + dwx + dhx, centery - dwy + dhy);
			cs.lineTo(centerx - dwx + dhx, centery + dwy + dhy);
			cs.lineTo(centerx - dwx - dhx, centery + dwy - dhy);
			cs.stroke();

			cs.beginText();
			cs.setFont(FONTLN.getFont(), FONTLN.getFontHeight());
			cs.setNonStrokingColor(FONTLN.getColor());
			cs.setTextMatrix(Matrix.getRotateInstance(-d, centerx - dtx, centery + dty));
			cs.showText(toPdf(tags, FONTLN));
			cs.endText();

			pos = new PdfPos(pos.getP(), centery - dwy - dhy);
			Bookmarks.put("Test", pos);
		}
		return pos;
	}

	/**
	 * Returns the text of the stamp in the header.
	 */
	protected String getHeaderTags(String tags) throws Exception {
		if (M.isTest()) {
			tags = (tags == null ? "" : tags + " & ") + translate("Edi3TestOption1");
		}
		return tags;
	}

	/**
	 * Prints the bottom of the header.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printHeaderBottom(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (M.getSent() != null) {
			String sd = formatCalendar(M.getSent());
			Edi3Party sender = (CustomerSender ? M.getCustomer() : M.getSupplier());
			if (sender != null && sender.getCity() != null) {
				sd = sender.getCity() + ", " + sd;
			}
			pos = printStringFix(pos.getP(), pos.getY(), toX(0), toW(10), RIGHT, FONTMN, sd, "Sent");
		}

		pos.addY(-FONTMN.getLineHeight());
		if (CustomerSender) {
			pos = printContact(pos.getP(), pos.getY(), M.getSupplier(), translate("Edi3ReceiverContact"), "Supplier_");
			pos = printContact(pos.getP(), pos.getY(), M.getCustomer(), translate("Edi3SenderContact"), "Customer_");
		} else {
			pos = printContact(pos.getP(), pos.getY(), M.getCustomer(), translate("Edi3ReceiverContact"), "Customer_");
			pos = printContact(pos.getP(), pos.getY(), M.getSupplier(), translate("Edi3SenderContact"), "Supplier_");
		}
		pos.addY(-FONTMN.getLineHeight());
		String s = translate(Edi3Util.OPTIONTYPE + M.getType());
		if (s == null) {
			s = M.getType();
		}
		if (M.getMessageId() != null) {
			s = (s == null ? "" : s + " ") + M.getMessageId();
		}
		pos = printString(pos.getP(), pos.getY(), toX(0), toW(10), LEFT, FONTMI, s, "Type", "MessageId");
		pos = printString(pos.getP(), pos.getY(), toX(0), toW(10), LEFT, FONTMN, M.getSubject(), "Subject");
		return pos;
	}

	/**
	 * Prints contact informations in the header.
	 *
	 * @param p     The page, where the output starts.
	 * @param y     The vertical position on this page, where the output starts.
	 * @param party The party to be printed.
	 * @param title The title of this party.
	 * @param path  The path to the party.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printContact(int p, float y, Edi3Party party, String title, String path) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (party == null || (party.getFamilyName() == null && party.getGivenName() == null && party.getEmployeeId() == null && party.getEmail() == null)) {
			return pos;
		}
		printStringFix(pos.getP(), pos.getY(), toX(0), toW(2), LEFT, FONTMU, title);
		String s = null;
		if (party.getFamilyName() != null || party.getGivenName() != null || party.getEmployeeId() != null) {
			s = party.getFamilyName();
			if (party.getGivenName() != null) {
				s = (s == null ? "" : s + ", ") + party.getGivenName();
			}
			if (party.getEmployeeId() != null) {
				s = party.getEmployeeId() + (s == null ? "" : " / " + s);
			}
		}
		if (party.getEmail() != null) {
			s = (s == null ? "" : s + " / ") + party.getEmail();
		}
		return printString(pos.getP(), pos.getY(), toX(2), toW(8), LEFT, FONTMN, s, path + "EmployeeId", path + "FamilyName", path + "GivenName", path + "Phone", path + "Email");
	}

	/**
	 * Prints the body of the message.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printBody(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (M == null) {
			return pos;
		}
		pos.addY(-FONTMN.getLineHeight());

		if (M.getType() != null) {
			String s = translate("Edi3TypeCaption" + M.getType());
			if (s != null) {
				pos = printString(pos.getP(), pos.getY(), toX(0), toW(10), LEFT, FONTMN, s);
				pos.addY(-FONTMN.getLineHeight() * 0.5f);
			}
		}
		pos = printItem(pos.getP(), pos.getY());
		pos = printTotal(pos.getP(), pos.getY());
		pos = printParty(pos.getP(), pos.getY(), M.getOrigin(), translate("Edi3Origin"), "Origin_");
		pos = printParty(pos.getP(), pos.getY(), M.getDestination(), translate("Edi3Destination"), "Destination_");
		pos = printParty(pos.getP(), pos.getY(), M.getForwarder(), translate("Edi3Forwarder"), "Forwarder_");
		pos = printParty(pos.getP(), pos.getY(), M.getSupplierBilling(), translate("Edi3SupplierBilling"), "SupplierBilling_");
		pos = printParty(pos.getP(), pos.getY(), M.getCustomerBilling(), translate("Edi3CustomerBilling"), "CustomerBilling_");
		pos = printTransport(pos.getP(), pos.getY());
		pos = printExtras(pos.getP(), pos.getY(), M);
		return pos;
	}

	/**
	 * Prints the items of the message.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printItem(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		List<Edi3Item> items = (M == null ? null : M.getItems());
		if (items == null || items.size() == 0) {
			return pos;
		}
		pos.addY(-FONTMN.getLineHeight());
		pos = wrapPage(pos.getP(), pos.getY(), FONTMU.getLineHeight() * 5f);
		pos = printItemTop(pos.getP(), pos.getY());

		PrintingItem = true;
		int i = -1;
		while (++i < items.size()) {
			Edi3Item item = items.get(i);
			if (item == null) {
				continue;
			}
			String path = "Items_" + i + "_";
			if (!Edi3.TYPEFORECAST.equals(M.getType()) && !Edi3.TYPEINVENTORYREPORT.equals(M.getType()) && !Edi3.TYPEWAREHOUSEREPORT.equals(M.getType())) {
				pos = printItemDetailed(pos.getP(), pos.getY(), item, path);
			} else {
				pos = printItemUndetailed(pos.getP(), pos.getY(), item, path);
			}
		}
		Bookmarks.put("Items_" + items.size() + "_", pos);
		PrintingItem = false;
		return pos;
	}

	/**
	 * Prints one item with its fixed fields and its features.
	 *
	 * @param p    The page, where the output starts.
	 * @param y    The vertical position on this page, where the output starts.
	 * @param item The item.
	 * @param path The path to the item.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printItemDetailed(int p, float y, Edi3Item item, String path) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		pos = wrapPage(pos.getP(), pos.getY(), FONTMU.getLineHeight() * 6f);
		printStringFix(pos.getP(), pos.getY(), toX(0), toW(2), LEFT, FONTMN, item.getItemId(), path, path + "ItemId");

		if (item.getCustomerArticleId() != null) {
			printStringFix(pos.getP(), pos.getY(), getItemX(), toW(2), LEFT, FONTMU, translate("Edi3ItemCustomerArticleId"));
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), featureValueW(getItemX()), LEFT, FONTMN, item.getCustomerArticleId(), path + "CustomerArticleId");
		}
		if (item.getSupplierArticleId() != null) {
			printStringFix(pos.getP(), pos.getY(), getItemX(), toW(2), LEFT, FONTMU, translate("Edi3ItemSupplierArticleId"));
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), featureValueW(getItemX()), LEFT, FONTMN, item.getSupplierArticleId(), path + "SupplierArticleId");
		}
		pos = printExtras(pos.getP(), pos.getY(), item, path);

		pos.addY(-FONTMN.getLineHeight() * 0.5f);
		printStringFix(pos.getP(), pos.getY(), getItemX(), toW(2), LEFT, FONTMU, translate("Edi3ItemQuantity"));
		pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), toW(4), LEFT, item.isDelivered() || item.isAnnounced() ? FONTMU : FONTMN, formatQuantity(item.getQuantity(), item.getUnit()), path + "Unit", path + "Quantity");
		if (item.isDelivered()) {
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), toW(4), LEFT, FONTMU, translate("Edi3ItemDelivered"), path + "Delivered");
		} else if (item.isAnnounced()) {
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), toW(4), LEFT, FONTMU, translate("Edi3ItemAnnounced"), path + "Announced");
		} else if (item.getQuantity() == 0) {
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), toW(4), LEFT, FONTMI, "--- " + translate("Edi3ItemQuantityCancelation") + " ---");
		}

		if (item.getArrival() != null || item.getArrivalEarliest() != null || item.getDispatch() != null || item.getDispatchEarliest() != null) {
			pos.addY(-FONTMN.getLineHeight() * 0.5f);
			if (item.getDispatchEarliest() != null && item.getDispatch() != null) {
				printStringFix(pos.getP(), pos.getY(), toX(2), toW(2), LEFT, FONTMU, translate("Edi3ItemDispatchSpan"));
				pos = printString(pos.getP(), pos.getY(), toX(4), toW(4), LEFT, FONTMN, formatCalendar(item.getDispatchEarliest()) + " - " + formatCalendar(item.getDispatch()), path + "DispatchEarliest", path + "Dispatch");
			} else {
				if (item.getDispatchEarliest() != null) {
					printStringFix(pos.getP(), pos.getY(), toX(2), toW(2), LEFT, FONTMU, translate("Edi3ItemDispatchEarliest"));
					pos = printString(pos.getP(), pos.getY(), toX(4), toW(4), LEFT, FONTMN, formatCalendar(item.getDispatchEarliest()), path + "DispatchEarliest");
				}
				if (item.getDispatch() != null) {
					printStringFix(pos.getP(), pos.getY(), toX(2), toW(2), LEFT, FONTMU, translate("Edi3ItemDispatch"));
					pos = printString(pos.getP(), pos.getY(), toX(4), toW(4), LEFT, FONTMN, formatCalendar(item.getDispatch()), path + "Dispatch");
				}
			}
			if (item.getArrivalEarliest() != null && item.getArrival() != null) {
				printStringFix(pos.getP(), pos.getY(), toX(2), toW(2), LEFT, FONTMU, translate("Edi3ItemArrivalSpan"));
				pos = printString(pos.getP(), pos.getY(), toX(4), toW(4), LEFT, FONTMN, formatCalendar(item.getArrivalEarliest()) + " - " + formatCalendar(item.getArrival()), path + "ArrivalEarliest", path + "Arrival");
			} else {
				if (item.getArrivalEarliest() != null) {
					printStringFix(pos.getP(), pos.getY(), toX(2), toW(2), LEFT, FONTMU, translate("Edi3ItemArrivalEarliest"));
					pos = printString(pos.getP(), pos.getY(), toX(4), toW(4), LEFT, FONTMN, formatCalendar(item.getArrivalEarliest()), path + "ArrivalEarliest");
				}
				if (item.getArrival() != null) {
					printStringFix(pos.getP(), pos.getY(), toX(2), toW(2), LEFT, FONTMU, translate("Edi3ItemArrival"));
					pos = printItemArrivalMore(pos.getP(), pos.getY(), item, path);
					pos = printString(pos.getP(), pos.getY(), toX(4), toW(4), LEFT, FONTMN, formatCalendar(item.getArrival()), path + "Arrival");
				}
			}
		}

		pos = printItemPrice(pos.getP(), pos.getY(), item, path);
		pos = printParent(pos.getP(), pos.getY(), item, path);
		pos = drawLineHorizontal(pos.getP(), pos.getY(), toX(0), toW(10), 0, FONTMU.getColor());
		return pos;
	}

	/**
	 * Formating the output of a quantity.
	 */
	protected String formatQuantity(double quantity, String unit) throws Exception {
		String label = unitLabel(unit);
		return DoubleFormat.format(quantity) + (label == null || label.length() == 0 ? "" : " " + label);
	}

	/**
	 * Prints the headline of the items.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printItemTop(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		printStringFix(pos.getP(), pos.getY(), toX(0), toW(2), LEFT, FONTMU, translate("Edi3Item"));
		printStringFix(pos.getP(), pos.getY(), getItemX(), toW(6) - (getItemX() - toX(2)), LEFT, FONTMU, translate(Edi3Util.OPTIONEXTRA + Edi3Extra.EXTRAARTICLE));
		if (Edi3Util.isPrice(M.getType())) {
			printStringFix(pos.getP(), pos.getY(), toX(8), toW(2), RIGHT, FONTMU, translate("Edi3ItemNetAmount"));
		}
		pos.addY(-FONTMN.getLineHeight());
		return drawLineHorizontal(pos.getP(), pos.getY(), toX(0), toW(10), 0, FONTMU.getColor());
	}

	/**
	 * Returns the left indent of an item.
	 */
	protected float getItemX() {
		return toX(2);
	}

	/**
	 * Prints additional parts for the arrival of an item. Hook for subclasses.
	 *
	 * @param p    The page, where the output starts.
	 * @param y    The vertical position on this page, where the output starts.
	 * @param item The item.
	 * @param path The path to the item.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printItemArrivalMore(int p, float y, Edi3Item item, String path) throws Exception {
		return new PdfPos(p, y);
	}

	/**
	 * Prints the prices in an item.
	 *
	 * @param p    The page, where the output starts.
	 * @param y    The vertical position on this page, where the output starts.
	 * @param item The item.
	 * @param path The path to the item.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printItemPrice(int p, float y, Edi3Item item, String path) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (item == null || (item.getBasePrice() == 0 && item.getNetAmount() == 0 && !Edi3Util.isPrice(M.getType()))) {
			return pos;
		}
		pos.addY(-FONTMN.getLineHeight() * 0.5f);
		String currency = currencySuffix();
		String per = unitLabel(item.getUnit());
		if (item.getBaseQuantity() != 1) {
			per = DoubleFormat.format(item.getBaseQuantity()) + (per == null || per.length() == 0 ? "" : " " + per);
		}
		printStringFix(pos.getP(), pos.getY(), getItemX(), toW(2), LEFT, FONTMU, translate("Edi3ItemBasePrice"), path + "BaseQuantity");
		if (item.getTaxId() != null) {
			printStringFix(pos.getP(), pos.getY() - FONTMU.getLineHeight() + FONTSU.getLineHeight(), toX(8), toW(2), LEFT, FONTSU, "(" + item.getTaxId() + ")", path + "TaxId");
		}
		printString(pos.getP(), pos.getY(), toX(8), toW(2), RIGHT, FONTMN, DoubleFormat.format(item.getNetAmount()) + currency, path + "NetAmount");
		pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), toW(4) - (getItemX() - toX(2)), LEFT, FONTMN, DoubleFormat.format(item.getBasePrice()) + currency + " / " + per, path + "BasePrice");
		return pos;
	}

	/**
	 * Prints the references to the previous messages.
	 *
	 * @param p    The page, where the output starts.
	 * @param y    The vertical position on this page, where the output starts.
	 * @param item The item.
	 * @param path The path to the item.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printParent(int p, float y, Edi3Item item, String path) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		List<Edi3Parent> parents = (item == null ? null : item.getParents());
		if (parents == null || parents.size() == 0) {
			return pos;
		}
		pos.addY(-FONTMN.getLineHeight() * 0.5f);
		pos = wrapPage(pos.getP(), pos.getY(), parents.size() * FONTMN.getLineHeight());
		int i = -1;
		while (++i < parents.size()) {
			Edi3Parent parent = parents.get(i);
			if (parent == null) {
				continue;
			}
			String subpath = path + "Parents_" + i + "_";
			if (i == 0) {
				printStringFix(pos.getP(), pos.getY(), getItemX(), toW(2), LEFT, FONTMU, translate("Edi3Parent"));
			}
			String s = parent.getMessageId();
			if (parent.getItemId() != null) {
				s = (s == null ? "" : s + " / ") + parent.getItemId();
			}
			if (parent.getType() != null) {
				String t = translate(Edi3Util.OPTIONTYPE + parent.getType());
				if (t == null) {
					t = parent.getType();
				}
				s = (s == null ? "" : s + " / ") + t;
			}
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), featureValueW(getItemX()), LEFT, FONTMN, s, subpath + "Type", subpath + "MessageId", subpath + "ItemId");
			pos = printExtras(pos.getP(), pos.getY(), parent, subpath);
		}
		return pos;
	}

	/**
	 * Prints several schedule lines of one article (forecast, inventory, warehouse).
	 *
	 * @param p    The page, where the output starts.
	 * @param y    The vertical position on this page, where the output starts.
	 * @param item The item.
	 * @param path The path to the item.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printItemUndetailed(int p, float y, Edi3Item item, String path) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		List<Edi3Item> all = M.getItems();
		List<Integer> items = new ArrayList<>();
		PrintingForecastArrival = false;
		int i = -1;
		while (all != null && ++i < all.size()) {
			Edi3Item other = all.get(i);
			if (other != null && same(other.getCustomerArticleId(), item.getCustomerArticleId()) && same(other.getSupplierArticleId(), item.getSupplierArticleId())) {
				if (other == item && items.size() > 0) {
					return pos;
				}
				items.add(i);
				if (!PrintingForecastArrival && other.getArrival() != null) {
					PrintingForecastArrival = true;
				}
			}
		}
		if (items.size() == 1) {
			return printItemDetailed(pos.getP(), pos.getY(), item, path);
		}

		pos = wrapPage(pos.getP(), pos.getY(), FONTMU.getLineHeight() * 6f);
		printStringFix(pos.getP(), pos.getY(), toX(0), toW(2), LEFT, FONTMN, item.getItemId(), path, path + "ItemId");
		String article = articleText(item);
		if (article != null) {
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), featureValueW(getItemX()), LEFT, FONTMN, article, path + "Extras");
		}
		if (item.getCustomerArticleId() != null) {
			printStringFix(pos.getP(), pos.getY(), getItemX(), toW(2), LEFT, FONTMU, translate("Edi3ItemCustomerArticleId"));
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), featureValueW(getItemX()), LEFT, FONTMN, item.getCustomerArticleId(), path + "CustomerArticleId");
		}
		if (item.getSupplierArticleId() != null) {
			printStringFix(pos.getP(), pos.getY(), getItemX(), toW(2), LEFT, FONTMU, translate("Edi3ItemSupplierArticleId"));
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), featureValueW(getItemX()), LEFT, FONTMN, item.getSupplierArticleId(), path + "SupplierArticleId");
		}
		pos = printExtras(pos.getP(), pos.getY(), getItemX(), item.getExtras(), path, Edi3Extra.EXTRAARTICLE);
		pos = printParent(pos.getP(), pos.getY(), item, path);

		pos.addY(-FONTMN.getLineHeight() * 0.5f);
		pos = printForecastTop(pos.getP(), pos.getY());
		i = -1;
		while (++i < items.size()) {
			pos = printForecast(pos.getP(), pos.getY(), all.get(items.get(i)), "Items_" + items.get(i) + "_");
		}
		pos = drawLineHorizontal(pos.getP(), pos.getY(), toX(0), toW(10), 0, FONTMU.getColor());
		return pos;
	}

	/**
	 * Prints the headline of a forecast.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printForecastTop(int p, float y) throws Exception {
		PdfPos pos = wrapPage(p, y, FONTMU.getLineHeight());
		printStringFix(pos.getP(), pos.getY(), getItemX(), toW(2), LEFT, FONTMU, translate("Edi3ItemQuantity"));
		printStringFix(pos.getP(), pos.getY(), getItemX() + toX(4) - toX(2), toW(2), LEFT, FONTMU, translate(PrintingForecastArrival ? "Edi3ItemArrival" : "Edi3ItemDispatch"));
		pos.addY(-FONTMN.getLineHeight());
		return drawLineHorizontal(pos.getP(), pos.getY(), getItemX(), toW(8) - (getItemX() - toX(2)), 0, FONTMU.getColor());
	}

	/**
	 * Prints one forecast line.
	 *
	 * @param p    The page, where the output starts.
	 * @param y    The vertical position on this page, where the output starts.
	 * @param item The item.
	 * @param path The path to the item.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printForecast(int p, float y, Edi3Item item, String path) throws Exception {
		PdfPos pos = wrapPage(p, y, FONTMN.getLineHeight());
		printStringFix(pos.getP(), pos.getY(), getItemX(), toW(10) + toX(0) - getItemX(), LEFT, FONTMN, formatQuantity(item.getQuantity(), item.getUnit()), path + "ItemId", path + "Unit", path + "Quantity");
		float x = getItemX() + (toX(4) - toX(2));
		Calendar earliest = (PrintingForecastArrival ? item.getArrivalEarliest() : item.getDispatchEarliest());
		Calendar latest = (PrintingForecastArrival ? item.getArrival() : item.getDispatch());
		if (latest == null) {
			latest = earliest;
		}
		float rowy = pos.getY();
		int rowp = pos.getP();
		if (latest != null) {
			String s = null;
			if (earliest == null || latest.equals(earliest)) {
				s = formatCalendar(latest);
			} else {
				if (latest.get(Calendar.YEAR) == earliest.get(Calendar.YEAR)) {
					int diff = latest.get(Calendar.DAY_OF_YEAR) - earliest.get(Calendar.DAY_OF_YEAR);
					if (diff >= 4 && diff <= 7 && latest.get(Calendar.WEEK_OF_YEAR) == earliest.get(Calendar.WEEK_OF_YEAR)) {
						String week = translate("Edi3ItemForecastWeek");
						s = latest.get(Calendar.WEEK_OF_YEAR) + ". " + (week == null ? "" : week + " ") + latest.get(Calendar.YEAR);
					} else if (diff >= 28 && diff <= 31) {
						String month = translate("Edi3ItemForecastMonth" + (latest.get(Calendar.MONTH) < 9 ? "0" : "") + (latest.get(Calendar.MONTH) + 1));
						s = (month == null ? "" : month + " ") + latest.get(Calendar.YEAR);
					}
				}
				if (s == null) {
					s = formatCalendar(earliest) + " - " + formatCalendar(latest);
				}
			}
			pos.max(printString(rowp, rowy, x, toW(2), LEFT, FONTMN, s, path + "Arrival", path + "ArrivalEarliest", path + "Dispatch", path + "DispatchEarliest"));
			x += toX(4) - toX(2);
		}
		String s = getForecastText(item);
		if (s != null) {
			pos.max(printString(rowp, rowy, x, toX(0) + toW(10) - x, LEFT, FONTMN, s, path + "Delivered", path + "Announced"));
		}
		if (pos.getP() == rowp && pos.getY() == rowy) {
			pos.addY(-FONTMN.getLineHeight());
		}
		return pos;
	}

	/**
	 * The text behind the quantity in a forecast.
	 */
	protected String getForecastText(Edi3Item item) throws Exception {
		if (item.isDelivered()) {
			return translate("Edi3ItemDelivered");
		} else if (item.isAnnounced()) {
			return translate("Edi3ItemAnnounced");
		}
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Prints the features of a message.
	 *
	 * @param p   The page, where the output starts.
	 * @param y   The vertical position on this page, where the output starts.
	 * @param edi The message.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtras(int p, float y, Edi3 edi) throws Exception {
		if (edi == null) {
			return new PdfPos(p, y);
		}
		return printExtras(p, y, toX(0), edi.getExtras(), "");
	}

	/**
	 * Prints the features of an item.
	 *
	 * @param p    The page, where the output starts.
	 * @param y    The vertical position on this page, where the output starts.
	 * @param item The item.
	 * @param path The path to the item.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtras(int p, float y, Edi3Item item, String path) throws Exception {
		if (item == null) {
			return new PdfPos(p, y);
		}
		return printExtras(p, y, getItemX(), item.getExtras(), path);
	}

	/**
	 * Prints the features of a party.
	 *
	 * @param p     The page, where the output starts.
	 * @param y     The vertical position on this page, where the output starts.
	 * @param party The party.
	 * @param path  The path to the party.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtras(int p, float y, Edi3Party party, String path) throws Exception {
		if (party == null) {
			return new PdfPos(p, y);
		}
		return printExtras(p, y, toX(2), party.getExtras(), path);
	}

	/**
	 * Prints the features of a reference to a previous message.
	 *
	 * @param p      The page, where the output starts.
	 * @param y      The vertical position on this page, where the output starts.
	 * @param parent The reference.
	 * @param path   The path to the reference.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtras(int p, float y, Edi3Parent parent, String path) throws Exception {
		if (parent == null) {
			return new PdfPos(p, y);
		}
		return printExtras(p, y, getItemX(), parent.getExtras(), path);
	}

	/**
	 * Prints the features of a tax.
	 *
	 * @param p    The page, where the output starts.
	 * @param y    The vertical position on this page, where the output starts.
	 * @param tax  The tax.
	 * @param path The path to the tax.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtras(int p, float y, Edi3Tax tax, String path) throws Exception {
		if (tax == null) {
			return new PdfPos(p, y);
		}
		return printExtras(p, y, getItemX(), tax.getExtras(), path);
	}

	/**
	 * Prints every feature of the given list, in {@link Edi3Extra#getSort()} order. A feature whose id starts with
	 * {@link Edi3Extra#PREFIXINTERNAL} is skipped. Each feature is drawn by the method of its type.
	 *
	 * @param p        The page, where the output starts.
	 * @param y        The vertical position on this page, where the output starts.
	 * @param x        The indent for the output.
	 * @param features The features.
	 * @param path     The path to the parent of the features.
	 * @param skip     Extra ids that are not printed (already shown elsewhere).
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtras(int p, float y, float x, Edi3Extras features, String path, String... skip) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		List<Edi3Extra> list = listExtras(features, skip);
		if (list.size() == 0) {
			return pos;
		}
		pos.addY(-FONTMN.getLineHeight() * 0.5f);
		int i = -1;
		while (++i < list.size()) {
			Edi3Extra feature = list.get(i);
			String subpath = path + "Extras_" + i + "_";
			if (feature instanceof Edi3ExtraAmount) {
				pos = printExtraAmount(pos.getP(), pos.getY(), x, (Edi3ExtraAmount) feature, subpath);
			} else if (feature instanceof Edi3ExtraDate) {
				pos = printExtraDate(pos.getP(), pos.getY(), x, (Edi3ExtraDate) feature, subpath);
			} else if (feature instanceof Edi3ExtraId) {
				pos = printExtraId(pos.getP(), pos.getY(), x, (Edi3ExtraId) feature, subpath);
			} else if (feature instanceof Edi3ExtraText) {
				pos = printExtraText(pos.getP(), pos.getY(), x, (Edi3ExtraText) feature, subpath);
			} else if (feature instanceof Edi3ExtraUrl) {
				pos = printExtraUrl(pos.getP(), pos.getY(), x, (Edi3ExtraUrl) feature, subpath);
			} else if (feature instanceof Edi3ExtraValue) {
				pos = printExtraValue(pos.getP(), pos.getY(), x, (Edi3ExtraValue) feature, subpath);
			}
		}
		return pos;
	}

	/**
	 * Prints a monetary feature. The amount is aligned with the price column.
	 *
	 * @param p       The page, where the output starts.
	 * @param y       The vertical position on this page, where the output starts.
	 * @param x       The indent for the output.
	 * @param feature The feature.
	 * @param path    The path to this feature.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtraAmount(int p, float y, float x, Edi3ExtraAmount feature, String path) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		String label = featureLabel(feature);
		PdfPos labelpos = printStringFix(pos.getP(), pos.getY(), x, toW(2), LEFT, FONTMU, label, path, path + "Extra");
		if (feature.getTaxId() != null && !Edi3ExtraAmount.TAXIDITEM.equals(feature.getTaxId())) {
			printStringFix(pos.getP(), pos.getY(), toX(7), toW(1), RIGHT, FONTSU, feature.getTaxId(), path + "TaxId");
		}
		PdfPos amountpos = printStringFix(pos.getP(), pos.getY(), toX(8), toW(2), RIGHT, FONTMN, DoubleFormat.format(feature.getAmount()) + currencySuffix(), path + "Amount");
		return pos.max(labelpos, amountpos);
	}

	/**
	 * Prints a date feature.
	 *
	 * @param p       The page, where the output starts.
	 * @param y       The vertical position on this page, where the output starts.
	 * @param x       The indent for the output.
	 * @param feature The feature.
	 * @param path    The path to this feature.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtraDate(int p, float y, float x, Edi3ExtraDate feature, String path) throws Exception {
		return printExtraLine(p, y, x, featureLabel(feature), formatCalendar(feature.getDate()), path, path + "Extra", path + "Date");
	}

	/**
	 * Prints an identification feature. A country of origin is printed with its country name.
	 *
	 * @param p       The page, where the output starts.
	 * @param y       The vertical position on this page, where the output starts.
	 * @param x       The indent for the output.
	 * @param feature The feature.
	 * @param path    The path to this feature.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtraId(int p, float y, float x, Edi3ExtraId feature, String path) throws Exception {
		String shown = feature.getId();
		if (shown != null && Edi3Extra.EXTRACOUNTRYOFORIGIN.equalsIgnoreCase(feature.getExtra())) {
			shown = countryLabel(shown);
		}
		return printExtraLine(p, y, x, featureLabel(feature), shown, path, path + "Extra", path + "Id");
	}

	/**
	 * Prints a text feature. The text is the value; the label is the feature name.
	 *
	 * @param p       The page, where the output starts.
	 * @param y       The vertical position on this page, where the output starts.
	 * @param x       The indent for the output.
	 * @param feature The feature.
	 * @param path    The path to this feature.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtraText(int p, float y, float x, Edi3ExtraText feature, String path) throws Exception {
		return printExtraLine(p, y, x, featureLabel(feature), feature.getText(), path, path + "Extra", path + "Text");
	}

	/**
	 * Prints a URL feature and makes the address a link.
	 *
	 * @param p       The page, where the output starts.
	 * @param y       The vertical position on this page, where the output starts.
	 * @param x       The indent for the output.
	 * @param feature The feature.
	 * @param path    The path to this feature.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtraUrl(int p, float y, float x, Edi3ExtraUrl feature, String path) throws Exception {
		PdfPos pos = printExtraLine(p, y, x, featureLabel(feature), feature.getUrl(), path, path + "Extra", path + "Url");
		String url = feature.getUrl();
		if (url != null && (url.startsWith("http://") || url.startsWith("https://") || url.startsWith("mailto:")) && pos.getP() == p) {
			PDAnnotationLink al = new PDAnnotationLink();
			float vx = featureValueX(x);
			float top = y;
			float bottom = pos.getY();
			if (top < bottom) {
				float swap = top;
				top = bottom;
				bottom = swap;
			}
			if (top - bottom < FONTMN.getLineHeight()) {
				bottom = top - FONTMN.getLineHeight();
			}
			float width = featureValueW(x);
			if (top - bottom <= FONTMN.getLineHeight() * 1.5f) {
				float textw = calcStringWidth(url, FONTMN);
				if (textw > 0 && textw < width) {
					width = textw;
				}
			}
			al.setRectangle(new PDRectangle(new BoundingBox(vx, bottom, vx + width, top)));
			PDBorderStyleDictionary border = new PDBorderStyleDictionary();
			border.setWidth(0);
			al.setBorderStyle(border);
			COSArray borderArray = new COSArray();
			borderArray.add(COSInteger.get(0));
			borderArray.add(COSInteger.get(0));
			borderArray.add(COSInteger.get(0));
			al.getCOSObject().setItem(COSName.BORDER, borderArray);
			PDActionURI au = new PDActionURI();
			au.setURI(url);
			al.setAction(au);
			getPage(p).getAnnotations().add(al);
		}
		return pos;
	}

	/**
	 * Prints a numeric feature with its unit.
	 *
	 * @param p       The page, where the output starts.
	 * @param y       The vertical position on this page, where the output starts.
	 * @param x       The indent for the output.
	 * @param feature The feature.
	 * @param path    The path to this feature.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printExtraValue(int p, float y, float x, Edi3ExtraValue feature, String path) throws Exception {
		String unit = unitLabel(feature.getUnit());
		String shown = DoubleFormat.format(feature.getValue()) + (unit == null || unit.length() == 0 ? "" : " " + unit);
		return printExtraLine(p, y, x, featureLabel(feature), shown, path, path + "Extra", path + "Value", path + "Unit");
	}

	/**
	 * Prints one label and one value of a feature.
	 */
	protected PdfPos printExtraLine(int p, float y, float x, String label, String value, String... path) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		PdfPos labelpos = printStringFix(pos.getP(), pos.getY(), x, toW(2), LEFT, FONTMU, label, path);
		PdfPos valuepos = printString(pos.getP(), pos.getY(), featureValueX(x), featureValueW(x), LEFT, FONTMN, value, path);
		return pos.max(labelpos, valuepos);
	}

	/**
	 * The label of a feature. A description stored on the feature is used for every type except a text feature, where
	 * that description is the value. Otherwise the translation {@code Edi3ExtraOption} + id is used.
	 */
	protected String featureLabel(Edi3Extra feature) throws Exception {
		if (feature == null) {
			return null;
		}
		if (!(feature instanceof Edi3ExtraText) && feature.getText() != null) {
			return feature.getText();
		}
		String label = translate(Edi3Util.OPTIONEXTRA + feature.getExtra());
		return label == null ? feature.getExtra() : label;
	}

	/**
	 * Extras to print, ordered by {@link Edi3Extra#getSort()}. A sort of 0 is printed last.
	 */
	protected List<Edi3Extra> listExtras(Edi3Extras features, String... skip) {
		List<Edi3Extra> result = new ArrayList<>();
		if (features == null) {
			return result;
		}
		addExtras(result, features.getTexts(), skip);
		addExtras(result, features.getIds(), skip);
		addExtras(result, features.getValues(), skip);
		addExtras(result, features.getDates(), skip);
		addExtras(result, features.getAmounts(), skip);
		addExtras(result, features.getUrls(), skip);
		int i = -1;
		while (++i < result.size() - 1) {
			int j = i;
			while (++j < result.size()) {
				if (featureAfter(result.get(i), result.get(j))) {
					Edi3Extra swap = result.get(i);
					result.set(i, result.get(j));
					result.set(j, swap);
				}
			}
		}
		return result;
	}

	/**
	 * Adds the printable features of one list.
	 */
	protected void addExtras(List<Edi3Extra> result, List<? extends Edi3Extra> features, String... skip) {
		if (features == null) {
			return;
		}
		int i = -1;
		while (++i < features.size()) {
			Edi3Extra feature = features.get(i);
			if (feature == null || feature.isEmpty() || feature.getExtra() == null || feature.getExtra().startsWith(Edi3Extra.PREFIXINTERNAL)) {
				continue;
			}
			boolean ignore = false;
			if (skip != null) {
				int s = -1;
				while (++s < skip.length) {
					if (skip[s] != null && skip[s].equalsIgnoreCase(feature.getExtra())) {
						ignore = true;
					}
				}
			}
			if (!ignore) {
				result.add(feature);
			}
		}
	}

	/**
	 * If "true", feature a is printed after feature b.
	 */
	protected boolean featureAfter(Edi3Extra a, Edi3Extra b) {
		int as = a.getSort() <= 0 ? Integer.MAX_VALUE : a.getSort();
		int bs = b.getSort() <= 0 ? Integer.MAX_VALUE : b.getSort();
		if (as != bs) {
			return as > bs;
		}
		return a.getExtra().compareToIgnoreCase(b.getExtra()) > 0;
	}

	/**
	 * Left position of a feature value, two columns to the right of the label.
	 */
	protected float featureValueX(float x) {
		return x + (toX(2) - toX(0));
	}

	/**
	 * Width of a feature value from {@link #featureValueX(float)} to the right margin.
	 */
	protected float featureValueW(float x) {
		float width = toX(0) + toW(10) - featureValueX(x);
		return width < 0 ? 0 : width;
	}

	/**
	 * The article description stored as {@link Edi3Extra#EXTRAARTICLE}.
	 */
	protected String articleText(Edi3Item item) {
		if (item == null || item.getExtras() == null) {
			return null;
		}
		Edi3ExtraText text = item.getExtras().findText(Edi3Extra.EXTRAARTICLE);
		return text == null ? null : text.getText();
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Prints the total.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printTotal(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (!Edi3Util.isPrice(M.getType())) {
			return pos;
		}
		int taxes = M.getTaxes().size();
		pos = wrapPage(pos.getP(), pos.getY(), FONTMN.getLineHeight() * (taxes > 0 ? 4f + taxes : 1f));
		printStringFix(pos.getP(), pos.getY(), toX(0), toW(8), LEFT, FONTMN, translate("Edi3NetAmount"));
		pos = printStringFix(pos.getP(), pos.getY(), toX(8), toW(2), RIGHT, FONTMN, DoubleFormat.format(M.getNetAmount()) + currencySuffix(), "NetAmount", "Currency");
		pos = drawLineHorizontal(pos.getP(), pos.getY(), toX(0), toW(10), 0, FONTMU.getColor());
		pos = printTax(pos.getP(), pos.getY());
		pos.addY(-FONTMN.getLineHeight());
		pos = printPayment(pos.getP(), pos.getY());
		return pos;
	}

	/**
	 * Prints the taxes.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printTax(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (M.getTaxes().size() == 0) {
			return pos;
		}
		String currency = currencySuffix();
		pos = wrapPage(pos.getP(), pos.getY(), FONTMN.getLineHeight() * (M.getTaxes().size() == 1 ? 3 : 3 + M.getTaxes().size()));
		int i = -1;
		while (++i < M.getTaxes().size()) {
			Edi3Tax tax = M.getTaxes().get(i);
			if (tax == null) {
				continue;
			}
			String path = "Taxes_" + i + "_";
			String s = tax.getTaxId();
			if (tax.getTaxText() != null) {
				s = (s == null ? "" : s + " / ") + tax.getTaxText();
			}
			List<String> ws = wrapString(toW(4), FONTMN, false, s);
			pos = wrapPage(pos.getP(), pos.getY(), (ws == null || ws.size() == 0 ? 1f : ws.size()) * FONTMN.getLineHeight());
			if (i == 0) {
				printStringFix(pos.getP(), pos.getY(), getItemX(), toW(2), LEFT, FONTMU, translate("Edi3Tax"));
			}
			printStringFix(pos.getP(), pos.getY(), toX(7), toW(1), RIGHT, FONTMN, DoubleFormat.format(tax.getPercent()) + " %", path + "Percent");
			printStringFix(pos.getP(), pos.getY(), toX(8), toW(2), RIGHT, (M.getTaxes().size() > 1 ? FONTMU : FONTMN), DoubleFormat.format(tax.getTaxAmount()) + currency, path, path + "TaxAmount");
			pos = printString(pos.getP(), pos.getY(), featureValueX(getItemX()), toW(3) - (getItemX() - toX(2)), LEFT, FONTMN, s, path + "TaxId", path + "TaxText");
			pos = printExtras(pos.getP(), pos.getY(), tax, path);
		}
		if (M.getTaxes().size() > 1 || Math.round(100.0 * M.getTaxes().get(0).getTaxAmount()) != Math.round(100.0 * M.getTaxAmount())) {
			printStringFix(pos.getP(), pos.getY(), getItemX(), toW(6) - (getItemX() - toX(2)), LEFT, FONTMU, translate("Edi3TaxAmount"));
			pos = printStringFix(pos.getP(), pos.getY(), toX(8), toW(2), RIGHT, FONTMN, DoubleFormat.format(M.getTaxAmount()) + currency, "TaxAmount");
		}
		pos = drawLineHorizontal(pos.getP(), pos.getY(), toX(0), toW(10), 0, FONTMU.getColor());
		printStringFix(pos.getP(), pos.getY(), toX(0), toW(8), LEFT, FONTMN, translate("Edi3GrossAmount"));
		pos = printStringFix(pos.getP(), pos.getY(), toX(8), toW(2), RIGHT, FONTMN, DoubleFormat.format(M.getGrossAmount()) + currency, "GrossAmount");
		pos = drawLineHorizontal(pos.getP(), pos.getY(), toX(0), toW(10), 0, FONTMU.getColor());
		return pos;
	}

	/**
	 * Prints the payment conditions.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printPayment(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (M.getPaymentId() == null && M.getPaymentText() == null && M.getPaymentDue() == null) {
			return pos;
		}
		if (M.getPaymentId() != null || M.getPaymentText() != null) {
			List<String> ws = wrapString(toW(8) - (getItemX() - toX(2)), FONTMN, false, (M.getPaymentId() == null ? "" : M.getPaymentId()) + (M.getPaymentId() == null || M.getPaymentText() == null ? "" : " / ") + (M.getPaymentText() == null ? "" : M.getPaymentText()));
			pos = wrapPage(pos.getP(), pos.getY(), ws.size() * FONTMN.getLineHeight());
			printStringFix(pos.getP(), pos.getY(), toX(0), toW(2) - (getItemX() - toX(2)), LEFT, FONTMU, translate("Edi3PaymentText"));
			pos = printString(pos.getP(), pos.getY(), getItemX(), toW(8) - (getItemX() - toX(2)), LEFT, FONTMN, ws, "PaymentId", "PaymentText");
		}
		if (M.getPaymentDue() != null) {
			printStringFix(pos.getP(), pos.getY(), toX(0), toW(2) - (getItemX() - toX(2)), LEFT, FONTMU, translate("Edi3PaymentDue"));
			pos = printString(pos.getP(), pos.getY(), getItemX(), toW(8) - (getItemX() - toX(2)), LEFT, FONTMN, formatCalendar(M.getPaymentDue()), "PaymentDue");
		}
		return pos;
	}

	/**
	 * Prints an address and the features of that party.
	 *
	 * @param p     The page, where the output starts.
	 * @param y     The vertical position on this page, where the output starts.
	 * @param party The party.
	 * @param title The heading.
	 * @param path  The path to the party.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printParty(int p, float y, Edi3Party party, String title, String path) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (party == null || party.isEmpty()) {
			return pos;
		}
		pos.addY(-FONTMN.getLineHeight() * 0.5f);
		pos = wrapPage(pos.getP(), pos.getY(), 3f * FONTMN.getLineHeight());
		PdfPos pos0 = printStringFix(pos.getP(), pos.getY(), toX(0), toW(2), LEFT, FONTMU, title);
		String s = party.getName();
		if (party.getStreet() != null) {
			s = (s == null ? "" : s + " / ") + party.getStreet();
		}
		if (party.getCity() != null || party.getPostalCode() != null) {
			s = (s == null ? null : s + " /");
			s = appendPlace(s, party);
		}
		if (party.getCountry() != null) {
			s = (s == null ? "" : s + " / ") + countryLabel(party.getCountry());
		}
		if (party.getPartyId() != null && (party.getName() == null || !party.getPartyId().equals(party.getName()))) {
			s = (s == null ? "" : s + " ") + "(" + party.getPartyId() + ")";
		}
		pos = printString(pos.getP(), pos.getY(), toX(2), toW(8), LEFT, FONTMN, s, path, path + "PartyId", path + "Name", path + "Street", path + "PostalCode", path + "City", path + "Region", path + "Country");
		if (party.getTaxPayerId() != null) {
			pos = printString(pos.getP(), pos.getY(), toX(2), toW(8), LEFT, FONTSU, translate("Edi3PartyTaxPayerIdShort") + " " + party.getTaxPayerId(), path + "TaxPayerId");
		}
		pos = printGeo(pos.getP(), pos.getY(), party, path);
		pos = printContact(pos.getP(), pos.getY(), party, "", path);
		pos = printExtras(pos.getP(), pos.getY(), party, path);
		pos.max(pos0);
		return pos;
	}

	/**
	 * Prints the geo-location.
	 */
	protected PdfPos printGeo(int p, float y, Edi3Party party, String path) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (party != null && party.getGeo() != null) {
			pos = printString(pos.getP(), pos.getY(), toX(2), toW(8), LEFT, FONTMN, party.getGeo(), path + "Geo");
		}
		return pos;
	}

	/**
	 * Prints information about the transport.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printTransport(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		String s = M.getTransportId();
		if (M.getTransportText() != null) {
			s = (s == null ? "" : s + " / ") + M.getTransportText();
		}
		List<String> ws = wrapString(toW(8), FONTMN, false, s);
		if (ws != null && ws.size() > 0) {
			pos.addY(-FONTMN.getLineHeight() * 0.5f);
			pos = wrapPage(pos.getP(), pos.getY(), ws.size() * FONTMN.getLineHeight());
			printStringFix(pos.getP(), pos.getY(), toX(0), toW(2), LEFT, FONTMU, translate("Edi3TransportText"));
			pos = printString(pos.getP(), pos.getY(), toX(2), toW(8), LEFT, FONTMN, ws, "TransportId", "TransportText");
		}
		return pos;
	}

	/**
	 * Prints the header repeated at the top of a following page.
	 */
	protected PdfPos printPageHeader(int p, float y) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (PrintingItem) {
			pos = printItemTop(pos.getP(), pos.getY());
		}
		return pos;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Postal code, city and region in the order used for the language.
	 */
	protected String appendPlace(String s, Edi3Party party) {
		if (party == null) {
			return s;
		}
		if ("DE".equals(Language)) {
			if (party.getPostalCode() != null) {
				s = (s == null ? "" : s + " ") + party.getPostalCode();
			}
			if (party.getCity() != null) {
				s = (s == null ? "" : s + " ") + party.getCity();
			}
		} else {
			if (party.getCity() != null) {
				s = (s == null ? "" : s + " ") + party.getCity();
			}
			if (party.getPostalCode() != null) {
				s = (s == null ? "" : s + " ") + party.getPostalCode();
			}
		}
		if (party.getRegion() != null) {
			s = (s == null ? "" : s + " ") + party.getRegion();
		}
		return s;
	}

	/**
	 * The translated country name, or the code itself.
	 */
	protected String countryLabel(String country) throws Exception {
		if (country == null) {
			return null;
		}
		String label = translate(Edi3Util.OPTIONCOUNTRY + country);
		return label == null ? country : label;
	}

	/**
	 * The translated unit, or the code itself.
	 */
	protected String unitLabel(String unit) throws Exception {
		if (unit == null) {
			return "";
		}
		String label = translate(Edi3Util.toUnitVerbal(unit));
		return label == null || label.length() == 0 ? unit : label;
	}

	/**
	 * Currency code with a leading space. Empty when the message has no currency.
	 */
	protected String currencySuffix() {
		if (M == null || M.getCurrency() == null || M.getCurrency().length() == 0) {
			return "";
		}
		return " " + M.getCurrency();
	}

	/**
	 * If "true", both strings are null/empty or equal.
	 */
	protected static boolean same(String a, String b) {
		if (a == null || a.length() == 0) {
			return b == null || b.length() == 0;
		}
		return a.equals(b);
	}

	/**
	 * A filename made only of letters, digits and {@code ._-}.
	 */
	protected static String toFilename(String value) {
		value = Edi3Util.toNull(value, 0);
		if (value == null) {
			return "edi3";
		}
		StringBuilder result = new StringBuilder();
		int i = -1;
		while (++i < value.length() && result.length() < 80) {
			char c = value.charAt(i);
			if ((c >= '0' && c <= '9') || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_' || c == '-' || c == '.') {
				result.append(c);
			}
		}
		if (result.length() == 0) {
			return "edi3";
		}
		return result.toString();
	}

	/**
	 * Returns the translation for the given language-key in the requested language. <code>${key}</code> is resolved once.
	 */
	protected String translate(String key) throws Exception {
		if (key == null) {
			return null;
		}
		if (key.startsWith("${") && key.endsWith("}") && key.length() > 3) {
			key = key.substring(2, key.length() - 1);
		}
		return Edi3Util.translate(key, Language);
	}

	/**
	 * Formats a timestamp for the PDF.
	 */
	protected String formatCalendar(Calendar c) throws Exception {
		if (c == null) {
			return null;
		}
		try {
			return CalendarFormat.format(c.getTime());
		} catch (Exception ignore) {
			return null;
		}
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The size of the area to be filled on the page.
	 */
	protected static PDRectangle getMediaBox(PDDocument pdf, int p) throws Exception {
		PDPage page = getPage(pdf, p);
		if (page == null) {
			return null;
		}
		return page.getMediaBox();
	}

	/**
	 * The size of the area to be filled on the page.
	 */
	protected static PDRectangle getArtBox(PDDocument pdf, int p) throws Exception {
		PDPage page = getPage(pdf, p);
		if (page == null) {
			return null;
		}
		return page.getArtBox();
	}

	/**
	 * Returns the X coordinate (in pt) of the specified column in the fillable area, which is separated into the given
	 * number of columns. Between each column a spacing of 1mm is inserted.
	 *
	 * @param col The columns for the X coordinate (0...cols).
	 */
	protected float toX(int col) {
		float mm = toPt(1);
		float c = (ArtBox.getWidth() - mm * 9f) / 10f;
		return ArtBox.getLowerLeftX() + (col > 0 ? (c + mm) * (float) col : 0);
	}

	/**
	 * Returns the width (in pt) of the given number of columns, when the fillable area is separated into the given
	 * number of columns. Between each column a spacing of 1mm is inserted.
	 *
	 * @param n The number of columns for the width (0...cols).
	 */
	protected float toW(int n) {
		float mm = toPt(1);
		float c = (ArtBox.getWidth() - mm * 9f) / 10f;
		return (n > 1 ? c * (float) n + mm * (float) (n - 1) : c);
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Converts millimetres to PDF points. 25.4 mm is 72 points, so A4 is about 595 by 842 points.
	 * Page sizes passed to the constructor are in points. Use this when you think in millimetres.
	 */
	public static float toPt(double mm) {
		return ((float) mm) * 72.0f / 25.4f;
	}

	/**
	 * Converts PDF points to millimetres. The reverse of {@link #toPt}.
	 */
	public static float toMm(double pt) {
		return ((float) pt) * 25.4f / 72.0f;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns the PDF-page for the specified page number.
	 */
	protected PDPage getPage(int p) throws Exception {
		while (p > Pdf.getDocumentCatalog().getPages().getCount()) {
			PDPage page = new PDPage();
			page.setMediaBox(new PDRectangle(new BoundingBox(MediaBox.getLowerLeftX(), MediaBox.getLowerLeftY(), MediaBox.getUpperRightX(), MediaBox.getUpperRightY())));
			page.setCropBox(null);
			page.setArtBox(new PDRectangle(new BoundingBox(ArtBox.getLowerLeftX(), ArtBox.getLowerLeftY(), ArtBox.getUpperRightX(), ArtBox.getUpperRightY())));
			Pdf.addPage(page);

			PdfPos pos = printPageHeader(Pdf.getDocumentCatalog().getPages().getCount(), ArtBox.getUpperRightY());
			PDRectangle artbox = page.getArtBox();
			artbox.setUpperRightY(pos.Y);
			page.setArtBox(artbox); // It is not enough to make setUpperRightY()
		}
		return Pdf.getDocumentCatalog().getPages().get(p - 1);
	}

	/**
	 * Returns the PDF-page for the specified page number.
	 */
	protected static PDPage getPage(PDDocument pdf, int p) throws Exception {
		if (p > pdf.getDocumentCatalog().getPages().getCount()) {
			return null;
		}
		return pdf.getDocumentCatalog().getPages().get(p - 1);
	}

	/**
	 * Returns the ContentStream of the specified page number.
	 */
	protected final Map<Integer, PDPageContentStream> CurrentContentStreams = new LinkedHashMap<>();

	/**
	 * The open content stream of page {@code p}, creating the page and the stream when they do not exist yet.
	 * Page numbers start at 1. Use this only when you draw into a document this renderer is building.
	 * Close every stream with {@link #closeContentStreams()} before you save.
	 */
	public PDPageContentStream getContentStream(int p) throws Exception {
		PDPageContentStream cs = CurrentContentStreams.get(p);
		if (cs == null) {
			synchronized (this) {
				cs = CurrentContentStreams.get(p);
				if (cs == null) {
					PDPage page = getPage(p);
					if (page != null) {
						cs = new PDPageContentStream(Pdf, page, AppendMode.APPEND, false, true);
						CurrentContentStreams.put(p, cs);
					}
				}
			}
		}
		return cs;
	}

	/**
	 * Closes every content stream opened by {@link #getContentStream}.
	 * Call this before saving. Streams that fail to close are ignored.
	 */
	public void closeContentStreams() {
		for (Integer p : CurrentContentStreams.keySet()) {
			try {
				CurrentContentStreams.get(p).close();
			} catch (Exception igonore) {
			}
		}
		CurrentContentStreams.clear();
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks, if the given Height fits on the page and adds a new page if necessary.
	 *
	 * @param p The page, where the output starts.
	 * @param y The vertical position on this page, where the output starts.
	 * @param h The height of the new area to be filled.
	 * @return The upper position, where the area may be inserted.
	 */
	protected PdfPos wrapPage(int p, float y, float h) throws Exception {
		if (h != 0) {
			PDPage page = getPage(p);
			if (page == null) {
				throw new Exception("${ErrorNotFound|" + p + "}");
			}
			if (h < page.getArtBox().getHeight() && y - h < page.getArtBox().getLowerLeftY()) { // Only wrap, if it may fit
				page = getPage(p + 1); // Generate the new page
				return new PdfPos(p + 1, page.getArtBox().getUpperRightY());
			}
		}
		return new PdfPos(p, y);
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Replaces all characters in the String that cannot be displayed in a PDF.
	 */
	protected static String toPdf(String value, PdfFont font) {
		if (value == null) {
			return null;
		}
		StringBuilder s = new StringBuilder();
		int i = -1;
		while (++i < value.length()) {
			try {
				String c = value.substring(i, i + 1);
				if (c.charAt(0) > 32) {
					font.Font.encode(c);
					s.append(c);
				} else if (c.charAt(0) == 10) {
					s.append("\n");
				} else {
					s.append(" ");
				}
			} catch (Exception e) { // Could not be rendered
				s.append('_');
			}
		}
		return s.toString();
	}

	/**
	 * Prints exactly one line of text in the given width.
	 *
	 * @param p     The page, where the output starts.
	 * @param y     The vertical position on this page, where the output starts.
	 * @param x     The left position of the text.
	 * @param w     The max. width of the area.
	 * @param align The alignment LEFT, CENTER or RIGHT.
	 * @param font  The font used.
	 * @param value The text to be printed.
	 * @param path  The path(s) of the printed element(s).
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printStringFix(int p, float y, float x, float w, int align, PdfFont font, String value, String... path) throws Exception {
		List<String> wrap = wrapString(w, font, true, value);
		while (wrap.size() > 1) {
			wrap.remove(1);
		}
		return printString(p, y, x, w, align, font, wrap, path);
	}

	/**
	 * Prints a flowing text.
	 *
	 * @param p     The page, where the output starts.
	 * @param y     The vertical position on this page, where the output starts.
	 * @param x     The left position of the text.
	 * @param w     The max. width of the area.
	 * @param align The alignment LEFT, CENTER or RIGHT.
	 * @param font  The font used.
	 * @param value The text to be printed.
	 * @param path  The path(s) of the printed element(s).
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printString(int p, float y, float x, float w, int align, PdfFont font, String value, String... path) throws Exception {
		List<String> wrap = wrapString(w, font, false, value);
		return printString(p, y, x, w, align, font, wrap, path);
	}

	/**
	 * Prints a flowing text.
	 *
	 * @param p        The page, where the output starts.
	 * @param y        The vertical position on this page, where the output starts.
	 * @param x        The left position of the text.
	 * @param w        The max. width of the area.
	 * @param align    The alignment LEFT, CENTER or RIGHT.
	 * @param font     The font used.
	 * @param wrap     The wrapped contents to be printed out.
	 * @param bookmark The path(s) of the printed element(s).
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos printString(int p, float y, float x, float w, int align, PdfFont font, List<String> wrap, String... bookmark) throws Exception {
		PdfPos pos = new PdfPos(p, y);
		if (wrap != null && wrap.size() > 0 && font != null) {
			// Height of the font above the baseline = height of "E"
			float hdelta = font.Font.getFontDescriptor().getCapHeight() * font.FontHeight / 1000f;
			PDPage page = getPage(p);
			PDPageContentStream cs = getContentStream(p);
			cs.beginText();
			cs.setFont(font.Font, font.FontHeight);
			cs.setNonStrokingColor(font.Color);
			cs.newLineAtOffset(x, y + font.LineHeight - (font.LineHeight - hdelta) / 2f - hdelta);
			int bookmarkp = p;
			float bookmarky = y;
			float dx;
			int i = -1;
			while (++i < wrap.size()) {
				switch (align) {
					case RIGHT:
						dx = w - calcStringWidth(wrap.get(i), font);
						break;
					case CENTER:
						dx = (w - calcStringWidth(wrap.get(i), font)) / 2;
						break;
					case LEFT:
					default:
						dx = 0;
						break;
				}
				if (y - font.LineHeight < page.getArtBox().getLowerLeftY()) {
					cs.endText();

					p++; // Continue on the next page
					page = getPage(p);
					cs = getContentStream(p);
					cs.beginText();
					cs.setFont(font.Font, font.FontHeight);
					cs.setNonStrokingColor(font.Color);
					y = page.getArtBox().getUpperRightY();
					cs.newLineAtOffset(x, y + font.LineHeight - hdelta);
				}
				cs.newLineAtOffset(dx, -font.LineHeight);
				y -= font.LineHeight;
				cs.showText(toPdf(wrap.get(i), font));
				if (align == RIGHT || align == CENTER) {
					cs.newLineAtOffset(-dx, 0);
				}
			}
			cs.endText();

			pos = new PdfPos(p, y);
			if (bookmark != null) {
				i = -1;
				while (++i < bookmark.length) { // More complicated because of line feed
					if (bookmark[i] != null) {
						Bookmarks.put(bookmark[i], new PdfPos(bookmarkp, bookmarky));
					}
				}
			}
		}
		return pos;
	}

	/**
	 * Wraps a flowing text.
	 *
	 * @param w        The max. width of the area.
	 * @param font     The font used.
	 * @param hardwrap If "true", the words are wrapped hard (not at a space).
	 * @param value    The text to be wrapped.
	 * @return The wrapped text.
	 */
	protected static List<String> wrapString(float w, PdfFont font, boolean hardwrap, String value) throws Exception {
		List<String> result = new ArrayList<>();
		value = toPdf(value, font);
		if (value == null || value.length() == 0) {
			return result;
		}
		value = value.replace('\t', ' ').replace("\r", "");
		while (value.length() > 0) {
			int i = value.indexOf('\n');
			String ss;
			if (i < 0) {
				ss = value;
				value = "";
			} else {
				ss = value.substring(0, i); // \n is skipped
				value = value.substring(i + 1);
			}
			float ssw = calcStringWidth(ss, font);
			if (ssw <= w) { // Separate line at CR/LF
				while (ss.length() > 0 && ss.charAt(ss.length() - 1) == (int) ' ') { // Only spaces in the back
					ss = ss.substring(0, ss.length() - 1);
				}
				result.add(ss);
			} else { // Separate line at space
				String t = "";
				float tw = 0;
				while (ss.length() > 0) {
					int j = ss.indexOf(' ');
					int jj = ss.indexOf('-');
					String sss;
					if (j < 0 && jj < 0) {
						sss = ss;
						ss = "";
					} else {
						if (j < 0 || (jj >= 0 && jj < j)) {
							j = jj;
						}
						sss = ss.substring(0, j + 1);
						ss = ss.substring(j + 1);
					}
					float sssw = calcStringWidth(sss, font);
					if (!hardwrap && sssw <= w) {
						if (tw + sssw <= w) {
							t = t + sss;
							tw = tw + sssw;
						} else {
							while (t.length() > 0 && t.charAt(t.length() - 1) == (int) ' ') { // Clear the following spaces
								t = t.substring(0, t.length() - 1);
							}
							result.add(t);
							t = sss;
							tw = sssw;
						}
					} else { // The text is too long => break text
						int k = -1;
						while (++k < sss.length()) {
							float ssssw = calcStringWidth(String.valueOf(sss.charAt(k)), font);
							if (tw + ssssw <= w) {
								t = t + sss.charAt(k);
								tw = tw + ssssw;
							} else {
								result.add(t);
								t = String.valueOf(sss.charAt(k));
								tw = ssssw;
							}
						}
					}
				}
				result.add(t);
			}
		}
		return result;
	}

	/**
	 * Calculates the width in pt of the given text in the given font.
	 */
	protected static float calcStringWidth(String value, PdfFont font) throws Exception {
		return font.Font.getStringWidth(toPdf(value, font)) * font.FontHeight / 1000f;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Draws a line.
	 *
	 * @param p         The The page to draw the line on.
	 * @param y1        The vertical position of the 1. end-point.
	 * @param x1        The horizontal position of the 1. end-point.
	 * @param y2        The vertical position of the 2. end-point.
	 * @param x2        The horizontal position of the 2. end-point.
	 * @param thickness The thickness in pt of the line.
	 * @param color     The color of the line.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos drawLine(int p, float y1, float x1, float y2, float x2, float thickness, Color color) throws Exception {
		if (color != null) {
			if (thickness == 0) {
				thickness = 0.5f;
			}

			PDPage page = getPage(p);
			PDPageContentStream cs = getContentStream(p);
			cs.setLineWidth(thickness);
			cs.setStrokingColor(color);
			cs.moveTo(x1, y1);
			cs.lineTo(x2, y2);
			cs.stroke();
		}
		return new PdfPos(p, y1 < y2 ? y1 : y2);
	}

	/**
	 * Draws an horizontal line.
	 *
	 * @param p         The page, where the output starts.
	 * @param y         The vertical position on this page, where the output starts.
	 * @param x         The horizontal position of the left side of the line.
	 * @param w         The width of the line.
	 * @param thickness The thickness in pt of the line.
	 * @param color     The color of the line.
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos drawLineHorizontal(int p, float y, float x, float w, float thickness, Color color) throws Exception {
		PdfPos pos = wrapPage(p, y, toPt(2));
		pos.addY(-toPt(1));
		pos = drawLine(pos.getP(), pos.getY(), x, pos.getY(), x + w, thickness, color);
		pos.addY(-toPt(1));
		return pos;
	}

	/**
	 * Draws a frame.
	 *
	 * @param p          The page, where the output starts.
	 * @param y          The vertical position on this page, where the output starts.
	 * @param x          The horizontal position of the left side of the frame to be rendered.
	 * @param h          The height of the frame.
	 * @param w          The width of the frame.
	 * @param thickness  The thickness of the line.
	 * @param color      The color of the line (null=none).
	 * @param background The color of the background (null=empty).
	 * @return The resulting position of the lower edge of the filled area.
	 */
	protected PdfPos drawFrame(int p, float y, float x, float h, float w, float thickness, Color color, Color background) throws Exception {
		if (color != null || background != null) {
			if (thickness == 0) {
				thickness = 0.5f;
			}

			PdfPos pos = wrapPage(p, y, h);
			p = pos.getP();
			y = pos.getY();
			PDPage page = getPage(p);
			PDPageContentStream cs = getContentStream(p);
			if (background != null) {
				cs.setNonStrokingColor(background);
			}
			if (color != null) {
				cs.setLineWidth(thickness);
				cs.setStrokingColor(color);
			}
			cs.moveTo(x, y);
			cs.lineTo(x + w, y);
			cs.lineTo(x + w, y - h);
			cs.lineTo(x, y - h);
			cs.lineTo(x, y);
			if (background != null && color != null) {
				cs.fillAndStroke();
			} else if (background != null) {
				cs.fill();
			} else if (color != null) {
				cs.stroke();
			}

			y -= h;
		}
		return new PdfPos(p, y);
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Adds the specified image to the current PDF.
	 *
	 * @param key   The key of the image.
	 * @param image The data of the image.
	 */
	protected void addImage(String key, PDImageXObject image) {
		if (key == null) {
			return;
		}
		if (image == null) {
			ImageBuffer.remove(key);
		}
		ImageBuffer.put(key, image);
	}

	/**
	 * Adds the image from the specified URL to the current PDF.
	 */
	protected void addImage(String key, byte[] bytes, String name) {
		try {
			addImage(key, bytes == null ? null : PDImageXObject.createFromByteArray(Pdf, bytes, name));
		} catch (Exception e) {
			System.err.println("ERROR: Adding Image " + name);
			e.printStackTrace();
			addImage(key, null);
		}
	}

	/**
	 * Returns the image with the specified key.
	 */
	protected PDImageXObject getImage(String key) {
		return ImageBuffer.get(key);
	}

	/**
	 * Renders a picture from a file.
	 *
	 * @param p     The page, where the output starts.
	 * @param y     The vertical position on this page, where the output starts.
	 * @param x     The horizontal position of the left side of the image.
	 * @param maxw  The max. width of the area to be filled (0=unlimited).
	 * @param maxh  The max. height of the area to be filled (0=unlimited).
	 * @param align The alignment of the picture (1-9), where 1 is the lower left corner and 9 is the upper right
	 *              corner.
	 * @param key   The key of the image to be rendered.
	 * @return The resulting rectangle of the filled area (null=nothing printed).
	 */
	protected PDRectangle drawImage(int p, float y, float x, float maxh, float maxw, int align, String key) throws Exception {
		PDImageXObject image = ImageBuffer.get(key);
		if (image == null) {
			return null;
		}
		if (maxw == 0) {
			maxw = ArtBox.getWidth() - x + ArtBox.getLowerLeftX();
		}
		if (maxh == 0) {
			maxh = (maxw - toPt(2)) / 3f;
		}
		// Size of the image
		float ix = 0;
		float iy = 0;
		float iw = maxw;
		float ih = maxh;
		if (((float) image.getWidth()) / ((float) image.getHeight()) > maxw / maxh) {
			iw = maxw;
			ih = maxw * ((float) image.getHeight()) / ((float) image.getWidth());
		} else {
			iw = maxh * ((float) image.getWidth()) / ((float) image.getHeight());
			ih = maxh;
		}
		if (iw < maxw - 0.0001f) {
			if (align == 2 || align == 5 || align == 8) { // Center
				ix = (maxw - iw) / 2f;
			} else if (align == 3 || align == 6 || align == 9) { // Right
				ix = (maxw - iw);
			}
		}
		if (ih < maxh - 0.0001) {
			if (align == 4 || align == 5 || align == 6) { // Center
				iy = (maxh - ih) / 2f;
			} else if (align == 7 || align == 8 || align == 9) { // Top
				iy = (maxh - ih);
			}
		}

		PDPageContentStream cs = getContentStream(p);
		cs.drawImage(image, x + ix, y - maxh + iy, iw, ih);

		return new PDRectangle(new BoundingBox(x + ix, y - maxh + iy, x + ix + iw, y - maxh + iy + ih));
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Adds a bookmark to the given PDF.
	 *
	 * @param p        The page, where the output starts.
	 * @param y        The vertical position on this page, where the output starts.
	 * @param title    The title of the bookmark.
	 * @param subtitle The sub-title of the bookmark.
	 */
	protected static void setBookmark(PDDocument pdf, int p, float y, String title, String subtitle) throws Exception {
		if (pdf == null) {
			return;
		}
		if (title == null) {
			title = subtitle;
			subtitle = null;
		}
		if (title == null) {
			throw new Exception("${ErrorMissing}");
		}

		if (pdf.getDocumentCatalog().getDocumentOutline() == null) {
			pdf.getDocumentCatalog().setDocumentOutline(new PDDocumentOutline());
		}
		PDOutlineItem parent = pdf.getDocumentCatalog().getDocumentOutline().getFirstChild();
		while (parent != null && !parent.getTitle().equals(title)) {
			parent = parent.getNextSibling();
		}
		if (parent == null) {
			parent = new PDOutlineItem();
			parent.setTitle(title);
			pdf.getDocumentCatalog().getDocumentOutline().addFirst(parent);
		}
		PDPageFitWidthDestination pd = new PDPageFitWidthDestination();
		pd.setPageNumber(p - 1);
		pd.setTop(Math.round(y));
		PDOutlineItem oi = new PDOutlineItem();
		oi.setDestination(pd);
		oi.setTitle(subtitle);
		parent.addLast(oi);
	}

	/**
	 * Returns the position of the searched bookmark.
	 *
	 * @param pdf      The PDF which is rendered.
	 * @param title    The title of the bookmark.
	 * @param subtitle The sub-title of the bookmark.
	 */
	protected static PdfPos getBookmark(PDDocument pdf, String title, String subtitle) throws Exception {
		if (pdf == null) {
			return null;
		}
		if (title == null) {
			throw new Exception("${ErrorMissing|title}");
		}
		if (subtitle == null) {
			throw new Exception("${ErrorMissing}");
		}

		if (pdf.getDocumentCatalog().getDocumentOutline() == null) {
			return null;
		}
		PDOutlineItem parent = pdf.getDocumentCatalog().getDocumentOutline().getFirstChild();
		while (parent != null && !parent.getTitle().equals(title)) {
			parent = parent.getNextSibling();
		}
		if (parent == null) {
			return null;
		}
		PDOutlineItem found = null;
		PDOutlineItem oi = parent.getLastChild();
		while (oi != null) {
			if (subtitle.startsWith(oi.getTitle())) {
				if (found == null || found.getTitle().length() < oi.getTitle().length()) { // Searches for the longest reference
					found = oi;
				}
			}
			oi = oi.getPreviousSibling();
		}
		if (found == null) {
			return null;
		}
		if (found.getDestination() != null) {
			PdfPos result = null;
			if (PDPageFitRectangleDestination.class.isAssignableFrom(found.getDestination().getClass())) {
				PDPageFitRectangleDestination pd = (PDPageFitRectangleDestination) found.getDestination();
				result = new PdfPos(pd.retrievePageNumber() + 1, pd.getTop()); // right!
			} else if (PDPageFitWidthDestination.class.isAssignableFrom(found.getDestination().getClass())) {
				PDPageFitWidthDestination pd = (PDPageFitWidthDestination) found.getDestination();
				result = new PdfPos(pd.retrievePageNumber() + 1, pd.getTop());
			} else if (PDPageXYZDestination.class.isAssignableFrom(found.getDestination().getClass())) {
				PDPageXYZDestination pd = (PDPageXYZDestination) found.getDestination();
				result = new PdfPos(pd.retrievePageNumber() + 1, pd.getTop());
			} else if (PDPageDestination.class.isAssignableFrom(found.getDestination().getClass())) {
				PDPageDestination pd = (PDPageDestination) found.getDestination();
				int p = pd.retrievePageNumber();
				PDPage page = getPage(pdf, p);
				if (page != null) {
					result = new PdfPos(p + 1, page.getMediaBox().getHeight());
				}
			}
			return result;
		}
		return null;
	}

	/**
	 * Finds the bookmark-position (normally at the top) for the specified path.
	 */
	protected static PdfPos findBookmark(PDDocument pdf, String path) throws Exception {
		PdfPos result;
		int p;
		while ((result = getBookmark(pdf, BOOKMARKTITLE, path)) == null) {
			p = path.lastIndexOf('.', path.length() - 2);
			if (p < 0) {
				return null;
			}
			path = path.substring(0, p + 1);
		}
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Attaches the message JSON to the PDF, replacing a previous {@code _edi3.json} attachment.
	 * The file name is the message id plus {@link #FILENAMEEDI3} plus {@code .json}.
	 * Does nothing when the PDF or the message is {@code null}. {@link #serialize()} calls this when embedding is on.
	 *
	 * @param pdf The PDF that should carry the data.
	 * @param edi The message. Written with {@link Edi3Util#serializeJson}.
	 */
	public static void embedEdi3(PDDocument pdf, Edi3 edi) throws Exception {
		if (pdf == null || edi == null) {
			return;
		}
		removeFile(pdf, FILENAMEEDI3);
		embedFile(pdf, Edi3Util.serializeJson(edi).getBytes(StandardCharsets.UTF_8), FILENAMEEDI3, "application/json", null, true);
	}

	/**
	 * Reads the Edi-Bot-3-message back out of a PDF. The attachment whose name ends with {@code _edi3.json} wins.
	 * When there is none, the last {@code .json} attachment is tried. Returns {@code null} when the PDF is missing
	 * or no JSON attachment can be read as a Edi-Bot-3-message.
	 */
	public static Edi3 getEdi3(PDDocument pdf) throws Exception {
		if (pdf == null) {
			return null;
		}
		return Edi3Util.deserializeJson(new String(getFile(pdf, FILENAMEEDI3), StandardCharsets.UTF_8));
	}

	/**
	 * Reads every embedded file that is neither the message JSON nor an original.
	 * Returns {@code null} when there is no such file. The map key is the file name stored in the PDF.
	 *
	 * @param pdf The PDF.
	 */
	public static Map<String, byte[]> getAttachments(PDDocument pdf) throws Exception {
		if (pdf == null) {
			return null;
		}
		Map<String, byte[]> attachments = new LinkedHashMap<>();
		List<String> filenames = getFilenames(pdf);
		int i = filenames.size();
		while (--i >= 0) {
			int p = filenames.get(i).lastIndexOf('.');
			String filename = filenames.get(i).substring(0, p < 0 ? filenames.get(i).length() : p);
			if (!FILENAMEEDI3.equalsIgnoreCase(filename)) {
				attachments.put(filenames.get(i), getFile(pdf, filenames.get(i)));
			}
		}
		if (!attachments.isEmpty()) {
			return attachments;
		}
		return null;
	}

	/**
	 * Attaches one file to the PDF and registers it as an associated file, which PDF/A-3 requires.
	 * Does nothing when the PDF, the bytes or the file name is missing.
	 *
	 * @param pdf         The PDF.
	 * @param bytes       The file contents.
	 * @param filename    The name inside the PDF. Characters a file name cannot contain are removed.
	 * @param mime        The media type. {@code null} uses the extension: JSON, XML, plain text, or {@code application/octet-stream}.
	 * @param created     When the file was created. {@code null} means now.
	 * @param alternative {@code true} when the file is another representation of the same document, which is the case
	 *                    for the JSON and for originals. {@code false} marks a supplement.
	 */
	public static void embedFile(PDDocument pdf, byte[] bytes, String filename, String mime, Calendar created, boolean alternative) throws Exception {
		if (pdf == null || bytes == null || bytes.length == 0 || filename == null) {
			return;
		}
		filename = toFilename(filename);
		if (Edi3Util.toNull(mime, 0) == null) {
			if (filename.toLowerCase().endsWith(".json")) {
				mime = "application/json";
			} else if (filename.toLowerCase().endsWith(".xml")) {
				mime = "text/xml";
			} else if (filename.toLowerCase().endsWith(".dat") || filename.toLowerCase().endsWith(".edi") || filename.toLowerCase().endsWith(".txt")) {
				mime = "text/plain";
			} else {
				mime = "application/octet-stream";
			}
		}
		if (created == null) {
			created = Calendar.getInstance();
		}

		PDDocumentNameDictionary dnd = new PDDocumentNameDictionary(pdf.getDocumentCatalog());
		PDEmbeddedFilesNameTreeNode efs = dnd.getEmbeddedFiles();
		if (efs == null) {
			efs = new PDEmbeddedFilesNameTreeNode();
		}
		Map<String, PDComplexFileSpecification> oldnames = efs.getNames();
		Map<String, PDComplexFileSpecification> names = new LinkedHashMap<>();
		if (oldnames != null) {
			names.putAll(oldnames);
		}

		PDComplexFileSpecification cfs = new PDComplexFileSpecification();
		cfs.setFile(filename);
		cfs.getCOSObject().setString(COSName.UF, filename); // Set the filename as unicode (needed for PDF/A-3B)
		cfs.getCOSObject().setString("AFRelationship", alternative ? "Alternative" : "Supplement"); // JSON is alternative representation of the PDF (needed for PDF/A-3B)
		PDEmbeddedFile ef = new PDEmbeddedFile(pdf, new ByteArrayInputStream(bytes));
		ef.setSubtype(mime);
		ef.setSize(bytes.length);
		ef.setCreationDate(created);
		ef.setModDate(created);
		cfs.setEmbeddedFile(ef);
		names.put(filename, cfs);

		efs.setNames(names);

		List<PDNameTreeNode<PDComplexFileSpecification>> kids = efs.getKids();
		boolean found = false;
		if (kids == null) {
			kids = new ArrayList<>();
		} else {
			int i = -1;
			while (++i < kids.size()) {
				if (kids.get(i).getNames() != null && kids.get(i).getNames().get(filename) != null) {
					kids.get(i).setNames(names);
					found = true;
				}
			}
		}
		if (!found) {
			PDEmbeddedFilesNameTreeNode efnfile = new PDEmbeddedFilesNameTreeNode();
			efnfile.setNames(names);
			kids.add(efnfile);
			efs.setKids(kids);
		}

		dnd.setEmbeddedFiles(efs);
		pdf.getDocumentCatalog().setNames(dnd);

		COSArray pdfArray = new COSArray(); // Set the AFRelation (needed for PDF/A-3B)
		pdfArray.add(cfs.getCOSObject());
		pdf.getDocumentCatalog().getCOSObject().setItem("AF", pdfArray);
	}

	/**
	 * The names of every file embedded in the PDF, in alphabetical order.
	 * An empty list means there are none. A {@code null} PDF also returns an empty list.
	 *
	 * @param pdf The PDF.
	 */
	public static List<String> getFilenames(PDDocument pdf) throws Exception {
		Set<String> filenames = new HashSet<>();
		if (pdf != null) {
			PDDocumentNameDictionary dnd = new PDDocumentNameDictionary(pdf.getDocumentCatalog());
			PDEmbeddedFilesNameTreeNode efs = dnd.getEmbeddedFiles();
			if (efs != null) {
				Map<String, PDComplexFileSpecification> names = efs.getNames();
				if (names != null) {
					Iterator<String> inames = names.keySet().iterator();
					while (inames.hasNext()) {
						String name = inames.next();
						PDComplexFileSpecification cfs = names.get(name);
						if (cfs != null && cfs.getEmbeddedFile() != null) {
							if (cfs.getFilename() != null) {
								name = cfs.getFilename();
							}
							filenames.add(name);
						}
					}
				}
				List<PDNameTreeNode<PDComplexFileSpecification>> kids = efs.getKids();
				if (kids != null) {
					int ikids = -1;
					while (++ikids < kids.size()) {
						names = kids.get(ikids).getNames();
						if (names != null) {
							Iterator<String> inames = names.keySet().iterator();
							while (inames.hasNext()) {
								String name = inames.next();
								PDComplexFileSpecification cfs = names.get(name);
								if (cfs != null && cfs.getEmbeddedFile() != null) {
									if (cfs.getFilename() != null) {
										name = cfs.getFilename();
									}
									filenames.add(name);
								}
							}
						}
					}
				}
			}
		}
		List<String> result = new ArrayList<>(filenames);
		result.sort(Comparator.naturalOrder());
		return result;
	}

	/**
	 * The bytes of one embedded file. {@code filename} may be the name in the name tree or the name stored on the file.
	 * Returns {@code null} when the PDF, the name or the file is missing.
	 */
	public static byte[] getFile(PDDocument pdf, String filename) throws Exception {
		if (pdf == null || filename == null) {
			return null;
		}
		PDDocumentNameDictionary dnd = new PDDocumentNameDictionary(pdf.getDocumentCatalog());
		PDEmbeddedFilesNameTreeNode efs = dnd.getEmbeddedFiles();
		if (efs != null) {
			Map<String, PDComplexFileSpecification> names = efs.getNames();
			if (names != null) {
				Iterator<String> inames = names.keySet().iterator();
				while (inames.hasNext()) {
					String name = inames.next();
					PDComplexFileSpecification cfs = names.get(name);
					if (cfs != null && cfs.getEmbeddedFile() != null) {
						if (filename.equals(name) || filename.equals(cfs.getFilename())) {
							return cfs.getEmbeddedFile().toByteArray();
						}
					}
				}
			}
			List<PDNameTreeNode<PDComplexFileSpecification>> kids = efs.getKids();
			if (kids != null) {
				int ikids = -1;
				while (++ikids < kids.size()) {
					names = kids.get(ikids).getNames();
					if (names != null) {
						Iterator<String> inames = names.keySet().iterator();
						while (inames.hasNext()) {
							String name = inames.next();
							PDComplexFileSpecification cfs = names.get(name);
							if (cfs != null && cfs.getEmbeddedFile() != null) {
								if (filename.equals(name) || filename.equals(cfs.getFilename())) {
									return cfs.getEmbeddedFile().toByteArray();
								}
							}
						}
					}
				}
			}
		}
		return null;
	}

	/**
	 * Removes every embedded file.
	 */
	public static void removeAllFiles(PDDocument pdf, String namestart, String nameend) throws Exception {
		if (pdf == null) {
			throw new Exception("${ErrorMissing|${Edi3Pdf}}");
		}
		PDDocumentNameDictionary dnd = new PDDocumentNameDictionary(pdf.getDocumentCatalog());
		dnd.setEmbeddedFiles(new PDEmbeddedFilesNameTreeNode());
		pdf.getDocumentCatalog().setNames(dnd);
	}

	/**
	 * Removes one embedded file. Does nothing when the PDF or the name is missing.
	 *
	 * @param pdf      The PDF.
	 * @param filename The name passed to {@link #embedFile}.
	 */
	public static void removeFile(PDDocument pdf, String filename) throws Exception {
		if (pdf == null || filename == null) {
			return;
		}
		filename = toFilename(filename);

		PDDocumentNameDictionary dnd = new PDDocumentNameDictionary(pdf.getDocumentCatalog());
		PDEmbeddedFilesNameTreeNode efs = dnd.getEmbeddedFiles();
		if (efs == null) {
			efs = new PDEmbeddedFilesNameTreeNode();
		}
		Map<String, PDComplexFileSpecification> oldnames = efs.getNames();
		Map<String, PDComplexFileSpecification> names = new LinkedHashMap<>();
		if (oldnames != null) {
			names.putAll(oldnames);
			names.remove(filename);
		}
		efs.setNames(names);

		List<PDNameTreeNode<PDComplexFileSpecification>> kids = efs.getKids();
		boolean found = false;
		if (kids == null) {
			kids = new ArrayList<>();
		} else {
			int i = -1;
			while (++i < kids.size()) {
				if (kids.get(i).getNames() != null && kids.get(i).getNames().get(filename) != null) {
					kids.get(i).setNames(names);
					found = true;
				}
			}
		}
		if (!found) {
			PDEmbeddedFilesNameTreeNode efnfile = new PDEmbeddedFilesNameTreeNode();
			efnfile.setNames(names);
			kids.add(efnfile);
			efs.setKids(kids);
		}
		dnd.setEmbeddedFiles(efs);
		pdf.getDocumentCatalog().setNames(dnd);
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * A place on the PDF: a page number and the vertical position on that page.
	 * Page numbers start at 1. {@code y} is in PDF points and grows upwards, so a smaller {@code y} is lower on the page.
	 * The renderer returns this from a drawing call so the next block can start underneath.
	 */
	public static class PdfPos {
		/**
		 * A position at page 0 and y 0. Set the page and the y before using it.
		 */
		public PdfPos() {
		}

		/**
		 * A position on page {@code p} at {@code y} points from the bottom.
		 */
		public PdfPos(int p, float y) {
			P = p;
			Y = y;
		}

		/**
		 * The position among {@code other} that is furthest along: a later page wins, and on the same page the lower y wins.
		 */
		public PdfPos(PdfPos... other) {
			max(other);
		}

		// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

		/**
		 * The page number. The first page is 1.
		 */
		protected int P = 0;

		/**
		 * The page number. The first page is 1.
		 */
		public void setP(int value) {
			P = value;
		}

		/**
		 * The page number. The first page is 1.
		 */
		public int getP() {
			return P;
		}

		/**
		 * Moves this position by {@code value} pages. A positive value goes forward.
		 */
		public void addP(int value) {
			P += value;
		}

		// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

		/**
		 * Distance from the bottom of the page, in PDF points.
		 */
		protected float Y = 0;

		/**
		 * Distance from the bottom of the page, in PDF points.
		 */
		public void setY(float value) {
			Y = value;
		}

		/**
		 * Distance from the bottom of the page, in PDF points.
		 */
		public float getY() {
			return Y;
		}

		/**
		 * Moves this position up by {@code value} points. A negative value moves it down.
		 */
		public void addY(float value) {
			Y += value;
		}

		// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

		/**
		 * Moves this position forward to the furthest of {@code other}: a later page, or a lower y on the same page.
		 * Returns this position, so calls can be chained. {@code null} entries are ignored.
		 */
		public PdfPos max(PdfPos... other) {
			if (other != null && other.length > 0) {
				int i = -1;
				while (++i < other.length) {
					if (other[i] != null && (getP() < other[i].getP() || (getP() == other[i].getP() && getY() > other[i].getY()))) {
						setP(other[i].getP());
						setY(other[i].getY());
					}
				}
			}
			return this;
		}

		// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

		/**
		 * A new position with the same page and the same y.
		 */
		@Override
		public PdfPos clone() {
			return new PdfPos(getP(), getY());
		}
	}

	/**
	 * One typeface used while drawing: the PDF font, its size, the distance to the next line, and the colour.
	 * Sizes are in PDF points. The line height is larger than the font height so lines do not touch.
	 */
	public static class PdfFont {
		/**
		 * A typeface. {@code fontheight} is the size of the glyphs. {@code lineheight} is how far the next line moves down.
		 */
		public PdfFont(PDFont font, float fontheight, float lineheight, Color color) {
			Font = font;
			FontHeight = fontheight;
			LineHeight = lineheight;
			Color = color;
		}

		// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

		/**
		 * The PDFBox font, for example Helvetica.
		 */
		protected PDFont Font;

		/**
		 * The PDFBox font, for example Helvetica.
		 */
		public void setFont(PDFont value) {
			Font = value;
		}

		/**
		 * The PDFBox font, for example Helvetica.
		 */
		public PDFont getFont() {
			return Font;
		}

		// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

		/**
		 * Size of the glyphs, in PDF points.
		 */
		protected float FontHeight;

		/**
		 * Size of the glyphs, in PDF points.
		 */
		public void setFontHeight(float value) {
			FontHeight = value;
		}

		/**
		 * Size of the glyphs, in PDF points.
		 */
		public float getFontHeight() {
			return FontHeight;
		}

		// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

		/**
		 * Distance from one baseline to the next, in PDF points.
		 */
		protected float LineHeight;

		/**
		 * Distance from one baseline to the next, in PDF points.
		 */
		public void setLineHeight(float value) {
			LineHeight = value;
		}

		/**
		 * Distance from one baseline to the next, in PDF points.
		 */
		public float getLineHeight() {
			return LineHeight;
		}

		// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

		/**
		 * Colour the glyphs are drawn in.
		 */
		protected Color Color;

		/**
		 * Colour the glyphs are drawn in.
		 */
		public void setColor(Color value) {
			Color = value;
		}

		/**
		 * Colour the glyphs are drawn in.
		 */
		public Color getColor() {
			return Color;
		}
	}
}
