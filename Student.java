class Student
{
    int rollno;
    String name;

    // Constructor
    Student(int r, String n)
    {
        rollno = r;
        name = n;
    }

    void display()
    {
        System.out.println("Student Details");
        System.out.println("----------------");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
    }

    public static void main(String args[])
    {
        Student obj = new Student(11, "Anu");
        obj.display();
    }
}
