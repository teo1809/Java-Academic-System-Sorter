public class Person {
    String name;
    String address;
    int age;

    Person(String name, String address, int age){
        this.name=name;
        this.address=address;
        this.age=age;
    }
    public void setAddress(String address){
        this.address=address;
    }
    public String getAddress(){
        return address;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getAName(){
        return name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return age;
    }

}
