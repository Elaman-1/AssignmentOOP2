public abstract class Person implements Payable, Comparable<Person>  {
    public abstract double getPaymentAmount();
    private static int nextid = 0;
    private int id;
    private String name;
    private String surname;
    public Person(){
        this.id=++nextid;
    }
    public Person(String name,String surname){
        this.name=name;
        this.surname=surname;
        this.id=++nextid;

    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getSurname(){
        return surname;
    }
    public void setSurname(String surname){
        this.surname=surname;
    }
    @Override
    public String toString(){
        return id+". "+name+" "+surname;
    }
    public String getPosition(){
        return "Student";
    }
}
