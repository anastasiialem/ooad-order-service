package ua.edu.ucu.apps.orders.mail;

/** A birthday letter: the subject mentions the birthday, the body starts with the greeting. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\n\nHappy birthday from the Flower Store! Come in this week for a free bouquet.";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
