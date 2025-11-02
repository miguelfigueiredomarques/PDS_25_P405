public class Contact{
    String name;
    String number;

    Contact(String name,String number){
        this.name = name;
        this.number = number;
    }

    public String getName(){
        return name;
    }

    public String getNumber(){
        return number;
    }

    public void setName(String newname){
        name = newname;
    }
    
    public void setNumber(String newnumber){
        number = newnumber;
    }
}