import java.util.ArrayList;
import java.util.List;
public class ContactsStorage implements ContactsStorageInterface{
    List<Contact> ContactList = new ArrayList<Contact>();

    public List<Contact> loadContacts(){
        return ContactList;
    }
    public boolean saveContacts(List<Contact> list){
        ContactList = list;
        return true;
    }
}