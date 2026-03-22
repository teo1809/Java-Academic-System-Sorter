public class Student extends Person implements Comparable<Student>{
    double grade;
    Student(String name, String address, int age, double grade) {
        super(name, address, age);
        this.grade=grade;
    }

    @Override
    public int compareTo(Student o) {
        return Double.compare(this.grade,o.grade);
    }
    @Override
    public String toString(){
        return name + " | " + address + " | " + age + " ani | media: " + grade;
    }
}
