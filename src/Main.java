import java.io.File;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try{
            File obj=new File("studenti.txt");
            Scanner scanner=new Scanner(obj);

            int nr=scanner.nextInt();
            scanner.nextLine();
            System.out.println("Nr de studenti: "+nr);

            Student[] students=new Student[nr];

            for(int i=0;i<nr;i++){
                String name=scanner.nextLine();
                String address=scanner.nextLine();
                int age=scanner.nextInt();
                scanner.nextLine();
                double grade=scanner.nextDouble();
                scanner.nextLine();

                students[i]=new Student(name,address,age,grade);

                }
            Arrays.sort(students);
            for(Student st:students){
                System.out.println("Studentii sunt: "+st);
            }
        } catch (Exception e) {
            System.out.println("File not found!");
        }

        try{
            File obj=new File("teachers.txt");
            Scanner scanner=new Scanner(obj);

            int nr=scanner.nextInt();
            scanner.nextLine();
            System.out.println("Nr de profesori este: "+nr);

            Teacher[] teachers=new Teacher[nr];

            for(int i=0;i<nr;i++){
                String name=scanner.nextLine();
                String address=scanner.nextLine();
                int age=scanner.nextInt();
                scanner.nextLine();
                int cursuri=scanner.nextInt();
                scanner.nextLine();

                teachers[i]=new Teacher(name,address,age,cursuri);
            }

            Arrays.sort(teachers);
            for(Teacher ts:teachers){
                System.out.println("Profesorii sunt: "+ts);
            }
        } catch (Exception e) {
            System.out.println("File not found!");
        }

        try{
            
        } catch (Exception e) {
            System.out.println("File not found!");
        }
    }
}