package com.edi_bot.edi3example.client;

import com.edi_bot.edi3.bean.Edi3;
import com.edi_bot.edi3.bean.Edi3Response;
import com.edi_bot.edi3.client.Edi3Client;
import com.edi_bot.edi3.hub.Edi3Hub;
import com.edi_bot.edi3.util.Edi3Pdf;
import com.edi_bot.edi3.util.Edi3Util;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.pdmodel.PDDocument;

/**
 * An example client using e-mails as communication channel.
 */
public class ExampleClient extends Edi3Client {
	/**
	 * The startpoint of the application.
	 */
	public static void main(String[] args) throws Exception {
		if (args.length != 3) {
			System.out.println("This is an example client for Edi-Bot3-messaging.");
			System.out.println("1. argument: The path to the outbound folder containing Edi-Bot-3-JSON-files to be sent.");
			System.out.println("2. argument: The path to the inbound folder. Here we will put received messages (PDF+JSON).");
			System.exit(-1);
			return;
		}

		File out = new File(args[1]);
		if (!out.exists() || !out.isDirectory()) {
			System.out.println("The outbound path '" + out.getCanonicalPath() + "' is not a folder.");
			System.exit(-1);
			return;
		}
		File in = new File(args[2]);
		if (!in.exists() || !in.isDirectory()) {
			System.out.println("The inbound path '" + in.getCanonicalPath() + "' is not a folder.");
			System.exit(-1);
			return;
		}

		Edi3Client client = new ExampleClient();

		// Sending JSON files to the business partner(s)
		File[] outfiles = out.listFiles();
		if (outfiles != null) {
			int i = -1;
			while (++i < outfiles.length) {
				if (outfiles[i].isFile() && !outfiles[i].getName().startsWith(".") && !outfiles[i].getName().toLowerCase().startsWith("sent-") && !outfiles[i].getName().toLowerCase().startsWith("received-") && !outfiles[i].getName().toLowerCase().startsWith("error-") && outfiles[i].getName().toLowerCase().endsWith(".json")) {
					try {
						FileInputStream fis = new FileInputStream(outfiles[i]);
						Edi3 edi = Edi3Util.deserializeJson(new String(Edi3Util.toBytes(fis), "UTF-8"));
						fis.close();
						if (edi == null) {
							throw new Exception("File could not be read as JSON.");
						}

						byte[] bytes = client.send(edi); // Sending the file to the Edi-Bot-3-network

						FileOutputStream fos = new FileOutputStream(new File(outfiles[i].getParentFile(), "sent-" + outfiles[i].getName().substring(0, outfiles[i].getName().length() - 5) + ".pdf"));
						fos.write(bytes);
						fos.close();
						outfiles[i].renameTo(new File(outfiles[i].getParentFile(), "sent-" + outfiles[i].getName()));
					} catch (Exception e) {
						System.err.println(outfiles[i].getCanonicalPath() + ":");
						e.printStackTrace();

						outfiles[i].renameTo(new File(outfiles[i].getParentFile(), "error-" + outfiles[i].getName()));
					}
				}
			}
		}

		// Receiving Edi-Bot-3-PDFs via e-mail
		int count = 0;
		byte[] bytes;
		while (++count <= 3 && (bytes = client.receiveEmail()) != null) { // Receiving max. 3 e-mails using the client
			PDDocument pdf = null;
			Edi3 edi = null;
			String partnerpartyid = null;
			Edi3Hub hub = null;
			try {
				bytes = Edi3Pdf.decrypt(bytes, Edi3Pdf.getPrivateKey(client.getPrivatePem())); // If there is a private key decrypt the bytes of the PDF first

				pdf = Edi3Pdf.deserializeBytes(bytes);
				edi = Edi3Pdf.getEdi3(pdf); // Retrieving the embedded Edi-Bot-3-JSON file
				if (edi == null) {
					throw new Exception("Missing edi-bot-3.json.");
				}
				if (edi.getType() == null) {
					throw new Exception("Missing field 'Type'.");
				}
				if (edi.getMessageId() == null) {
					throw new Exception("Missing field 'MessageId'.");
				}
				FileOutputStream fos = new FileOutputStream(new File(in, "received-" + Edi3Util.toId(edi.getMessageId(), 32) + ".pdf"));
				fos.write(bytes);
				fos.close();
				fos = new FileOutputStream(new File(in, "received-" + Edi3Util.toId(edi.getMessageId(), 32) + ".json"));
				fos.write(Edi3Util.serializeJson(edi).getBytes(StandardCharsets.UTF_8));
				fos.close();

				boolean customer = Edi3Util.isCustomer(false, edi.getType());
				partnerpartyid = customer ? edi.findSupplier().getPartyId() : edi.findCustomer().getPartyId();
				if (partnerpartyid == null) {
					throw new Exception("Missing field '" + (customer ? "Supplier" : "Customer") + "_PartyId'.");
				}
				hub = client.getHub(partnerpartyid);
				if (hub == null) {
					throw new Exception("Partner '" + partnerpartyid + "' not found in the Edi-Bot-Hub.");
				}
				if (hub.getPublicPem() != null && !Edi3Pdf.verify(pdf, Edi3Pdf.getCertificate(hub.getPublicPem()))) {
					throw new Exception("Verification of the signature failed.");
				}
			} catch (Exception e) {
				if (edi != null) {
					System.err.println("received-" + Edi3Util.toId(edi.getMessageId(), 32) + ".json:");
					e.printStackTrace();
				}
			} finally {
				if (pdf != null) {
					pdf.close();
				}
			}
		}
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The ID of the party using this client at <a href="https://hub.edi-bot.net">Edi-Bot-Hub (hub.edi-bot.net)</a>.
	 */
	@Override
	public String getPartyId() {
		// TODO: Put here the party ID you got from the Edi-Bot-Hub https://hub.edi-bot.net
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The username of the client at the <a href="https://hub.edi-bot.net">Edi-Bot-Hub (hub.edi-bot.net)</a>.
	 */
	@Override
	protected String getHubUsername() {
		// TODO: Put here the username you got from the Edi-Bot-Hub https://hub.edi-bot.net
		return null;
	}

	/**
	 * The password of the client at the <a href="https://hub.edi-bot.net">Edi-Bot-Hub (hub.edi-bot.net)</a>.
	 */
	@Override
	protected String getHubPassword() {
		// TODO: Put here the password you got from the Edi-Bot-Hub https://hub.edi-bot.net
		return null;
	}

	/**
	 * If there is a store for Edi-Bot-Hub information of the partners, this delivers the stored Edi-Bot-Hub data.
	 *
	 * @param partnerpartyid The unique ID of the business partner.
	 */
	@Override
	public Edi3Hub loadHub(String partnerpartyid) {
		// In this example we don't store Edi-Bot-Hub information. 
		// For a resilient implementation you should store it to enable a working application even if the Edi-Bot-Hub is 
		// not online.
		return null;
	}

	/**
	 * If there is a store for Edi-Bot-Hub information of the partners, this stores new data in it.
	 *
	 * @param hub The Edi-Bot-Hub information of the partner.
	 */
	@Override
	public void storeHub(Edi3Hub hub) {
		// In this example we don't store Edi-Bot-Hub information. 
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) bytes of the *.png-file of the logo of the client to print it in the PDFs sent to the partners
	 * ({@code null}=skipped). If the file has more than 1 MB, the logo is rejected, to keep the PDF small.
	 */
	@Override
	public byte[] getLogo() {
		// Put here the bytes of the *.png-file of your logo. This logo appears
		return null;
	}

	/**
	 * The (optional) public key as contents of a *.pem-file or *.crt-file of the client to be used by the business
	 * partners for checking the signature and encrypting ({@code null}=no signature will be applied and no encrypting).
	 * The contents should look like "-----BEGIN CERTIFICATE-----\n...\n-----END CERTIFICATE-----". This key must fit
	 * the {@link #getPrivatePem()} below and it is published at
	 * <a href="https://hub.edi-bot.net">Edi-Bot-Hub (hub.edi-bot.net)</a>.
	 * To generate a public key your have to build the private key (here "mycertificate.key") first:
	 * Linux or MacOS: {@code openssl genrsa -out mycertificate.key 4096}
	 * After that you can generate the public key (here "mycertificate.pem"):
	 * Linux or MacOS: {@code openssl rsa -in mycertificate.key -outform PEM -pubout -out mycertificate.pem}
	 */
	@Override
	public String getPublicPem() {
		// This example doesn't use signatures and encryption.
		return null;
	}

	/**
	 * The (optional) private key as contents of a *.key-file of the client used for the signature and
	 * decrypting ({@code null}=no signature will be applied and no decrypting). This key must fit the
	 * {@link #getPublicPem()} above.
	 * The contents should look like "-----BEGIN PRIVATE KEY-----\n...\n-----END PRIVATE KEY-----".
	 * At {@link #getPublicPem()} you find a description how to generate the private and the public key.
	 */
	@Override
	public String getPrivatePem() {
		// This example doesn't use signatures and encryption.
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) e-mail-address from which the e-mails are sent ({@code null}=no sending of e-mails possible).
	 */
	@Override
	protected String getSendEmail() {
		// TODO: Put the e-mail-address you use for sending the Edi-Bot-3-messages here.
		return null;
	}

	/**
	 * The (optional) URL of the server used to send e-mails ({@code null}=no sending of e-mails possible).
	 */
	@Override
	protected String getSendEmailUrl() {
		// TODO: Put the URL of your SMTP-server here.
		return null;
	}

	/**
	 * The (optional) type of the server used to send e-mails ({@code 0}=no sending of e-mails possible).
	 */
	@Override
	protected int getSendEmailType() {
		// TODO: Put the port of your SMTP-server here.
		return SENDTYPE465;
	}

	/**
	 * The (optional) username of the server used to send e-mails ({@code null}=no sending of e-mails possible).
	 */
	@Override
	protected String getSendEmailUsername() {
		// TODO: Put the username you have on your SMTP-server here.
		return null;
	}

	/**
	 * The (optional) password of the server used to send e-mails ({@code null}=no sending of e-mails possible).
	 */
	@Override
	protected String getSendEmailPassword() {
		// TODO: Put the password you have on your SMTP-server here.
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) e-mail-address to which partners can send e-mails ({@code null}=no receiving of e-mails possible).
	 */
	@Override
	protected String getReceiveEmail() {
		// TODO: Put the e-mail-address you use for receiving the Edi-Bot-3-messages here.
		return getSendEmail(); // This is often the same as getSendEmail()
	}

	/**
	 * The (optional) URL of the server to receive e-mails from ({@code null}=no receiving of e-mails possible).
	 */
	@Override
	protected String getReceiveEmailUrl() {
		// TODO: Put the URL of your IMAP/POP3-server here.
		return getSendEmailUrl(); // This is often the same as getSendUrl()
	}

	/**
	 * The (optional) port of the server to receive e-mails from ({@code 0}=no receiving of e-mails possible).
	 */
	@Override
	protected int getReceiveEmailType() {
		// TODO: Put the port of your IMAP/POP3-server here.
		return RECEIVETYPE993; // IMAP + TLS
	}

	/**
	 * The (optional) username of the server to receive e-mails from ({@code null}=no receiving of e-mails possible).
	 */
	@Override
	protected String getReceiveEmailUsername() {
		// TODO: Put the port of your IMAP/POP3-server here.
		return getSendEmailUsername(); // This is often the same as getSendUsername()
	}

	/**
	 * The (optional) password of the server to receive e-mails from ({@code null}=no receiving of e-mails possible).
	 */
	@Override
	protected String getReceiveEmailPassword() {
		// TODO: Put the port of your IMAP/POP3-server here.
		return getSendEmailPassword(); // This is often the same as getSendPassword()
	}

	/**
	 * The (optional) folder to receive e-mails from ({@code null}=no receiving of e-mails possible).
	 */
	@Override
	protected String getReceiveEmailFolder() {
		// TODO: Put the folder of your IMAP/POP3-server here.
		return "INBOX";
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) URL of the web service to send messages to this client (used only in {@link #updateHub()};
	 * {@code null}=no pushing of messages via web service possible). This is used only to tell the partners, where the
	 * web service is found to push messages to.
	 */
	@Override
	protected String getReceiveUrl() {
		// We don't use pushing in this example
		return null;
	}

	/**
	 * The (optional) IPs of the web service to send messages to this client (used only in {@link #updateHub()}). This
	 * is used only to tell the partners, which IPs the firewall should open (outbound at the partner).
	 */
	@Override
	protected String getIps() {
		return null;
	}

	/**
	 * The (optional) username of the web service to send messages to this client (used only in {@link #updateHub()}).
	 * This is used only to tell the partners how to get access to the web service to push messages to.
	 */
	@Override
	protected String getReceiveUrlUsername() {
		return null;
	}

	/**
	 * The (optional) password of the web service to send messages to this client (used only in {@link #updateHub()}).
	 * This is used only to tell the partners how to get access to the web service to push messages to.
	 */
	@Override
	protected String getReceiveUrlPassword() {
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
		// We don't use pulling in this example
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
}
