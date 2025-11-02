import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class BinaryContactStorage extends ContactsStorage{
    public boolean saveContacts(ContactsStorageInterface store, List<Contact> list,String filename){
        try(FileOutputStream Stream = new FileOutputStream("files/"+filename+".bin")){
            for(Contact c: list){
                byte[] nameBytes = (c.getName()+"\s").getBytes(StandardCharsets.US_ASCII);
                Stream.write(nameBytes);
                byte[] numberBytes = (c.getNumber()+"\n").getBytes(StandardCharsets.US_ASCII);
                Stream.write(numberBytes);
            }
            Stream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        store.saveContacts(list);
        return true;
    }

    public List<Contact> loadContacts(ContactsStorageInterface store, String filename){
        List<Contact> ContactList = new ArrayList<Contact>();
        try{InputStream inputStream = new FileInputStream("files/"+filename+".bin");
            
        int data;
        char[] binChars = new char[1000];
        int i = 0;
        while ((data = inputStream.read()) != -1) {
             binChars[i] = ((char) data);
             i++;
        }
        inputStream.close();

        String[] contactInfo = String.valueOf(binChars).split("\n");
        for(int j=0;i<contactInfo.length;j++){
            String[] contactInfosplit = contactInfo[j].split("\\s");
            Contact c = new Contact(contactInfosplit[0], contactInfosplit[1]);
            ContactList.add(c);
          }


    }  catch (IOException e) {
        e.printStackTrace();
    }
    store.saveContacts(ContactList);
    return ContactList;
}
}
