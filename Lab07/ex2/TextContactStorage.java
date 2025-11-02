import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class TextContactStorage extends ContactsStorage{

    public boolean saveContacts(ContactsStorageInterface store, List<Contact> list,String filename){
        try {
            FileWriter contactWriter = new FileWriter("files/"+filename+".txt");
            for(Contact c:ContactList){
            contactWriter.write(c.getName()+"\s"+c.getNumber()+"\n");
        }
            contactWriter.close();  // must close manually
            System.out.println("Successfully wrote to the file.");
          } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
          }
        store.saveContacts(list);
        return true;
    }

  public List<Contact> loadContacts(ContactsStorageInterface store, String filename){
    List<Contact> ContactList = new ArrayList<Contact>();
    File myFile = new File("files/"+filename+".txt");
    try (Scanner fileReader = new Scanner(myFile)) {
      while (fileReader.hasNextLine()) {
        String[] contactInfo = ((fileReader.nextLine()).split("\\n"));
        for(int i=0;i<contactInfo.length;i++){
          String[] contactInfosplit = contactInfo[i].split("\\s");
          Contact c = new Contact(contactInfosplit[0], contactInfosplit[1]);
          ContactList.add(c);
        }
      }
    }  catch (FileNotFoundException e) {
      System.out.println("An error occurred.");
      e.printStackTrace();
    }
    store.saveContacts(ContactList);
    return ContactList;
  }
}