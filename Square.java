public class Square{
    double side;
    void get(double s){
        s=side;
    }
    double calArea()
    {
        return side*side;

    }
    public static void main(String args[]){
        Square s1=new Square();
        s1.get(4.5);
        System.out.println("area"+s1.calArea());
    }
}