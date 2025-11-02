import java.util.ArrayList;
import java.util.List;

public class Contacts implements ContactsInterface {
    List<Contact> ContactList = new ArrayList<Contact>();

    public void openAndLoad(ContactsStorageInterface store){
        ContactList = store.loadContacts();
    }

    public void saveAndClose(){}

    public void saveAndClose(ContactsStorageInterface store){
        store.saveContacts(ContactList);
    }

    public boolean exist(Contact contact){
        for (Contact c: ContactList){
            if(c == contact) return true;
        }
        return false;
    }

    public Contact getByName(String name){
        for (Contact c: ContactList){
            if(c.getName() == name){
                return c;
            }
        }
        return null;
    }

    public boolean add(Contact contact){
        if (exist(contact)) return false;
        ContactList.add(contact);
        return true;
    }

    public boolean remove(Contact contact){
        if (exist(contact)){
        ContactList.remove(contact);
        return true;}
        return false;
    }
}