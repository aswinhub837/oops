import java.util.Scanner;
public class Employ2 {
    int empid;
    String name,address,Subject;
    double salary;
    Employee(int no,String na,double sal,String addr){
        empid=no;
        name=na;
        salary=sal;
        address=addr;
    }

}
class Teacher extends Employee{
    String dept,sub;
    Teacher(int no,String na,double sal,String addr,String sub){
        dept=dep;
        subject=sub;

    }
    void display(){
        System.out.println("employee id"+empid);
        System.out.println("name"+name);
        System.out.println("Salary"+address);
        System.out.println("address"+address);
        System.out.println("department"+dept);
        System.out.println("subject"+subject);

    }
}
class 