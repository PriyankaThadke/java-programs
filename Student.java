 class StudentDemo
{
  public  String name;
   public  int age;
    public void acceptDetails(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
   public  void displayDetails()
    {
        System.out.println("*****Stduent Details*****");
        System.out.println("Name::"+name);
        System.out.println("age:" +age);
    }
}
class Student 
{
    public static void main(String args[])
    {
        StudentDemo s1=new StudentDemo();
        s1.acceptDetails("Priyanka",19);
        s1.displayDetails();
    }
}