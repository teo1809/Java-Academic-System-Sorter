public class Teacher extends Person implements Comparable<Teacher>{
   int nrCursuri;
    Teacher(String name, String address, int age, int nrCursuri) {
        super(name, address, age);
        this.nrCursuri=nrCursuri;
    }

    @Override
    public int compareTo(Teacher o) {
        return Integer.compare(this.nrCursuri,o.nrCursuri);
    }
    @Override
    public String toString() {
        return name + " | " + address + " | " + age + " ani | nr cursuri: " + nrCursuri;
    }

}
