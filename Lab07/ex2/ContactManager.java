public class ContactManager {
    public static void main(String[] args) {
        Contact c1 = new Contact("Paulo", "915660902");
        Contact c2 = new Contact("Jorge", "994051623");
        Contact c3 = new Contact("Maria", "910367022");

        ContactsStorage storage = new ContactsStorage();
        TextContactStorage textstore = new TextContactStorage();
        BinaryContactStorage binstore = new BinaryContactStorage();
        Contacts contacts = new Contacts();

        contacts.openAndLoad(storage);
        contacts.add(c1);
        contacts.add(c2);
        contacts.add(c3);

        System.out.println(contacts.getByName("Maria"));
        System.out.println(contacts.getByName("aoidasoidj"));

        contacts.saveAndClose(textstore);
        textstore.saveContacts(storage,contacts.ContactList,"contactos");

        textstore.loadContacts(storage,"contactos");
        System.out.println(contacts.getByName("Maria"));

        binstore.saveContacts(storage,contacts.ContactList,"contactos2");

        binstore.loadContacts(storage,"contactos2");
        System.out.println(contacts.getByName("Maria"));


    }
}
