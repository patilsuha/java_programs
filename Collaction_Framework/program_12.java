import java.util.*;
class Student
{
     public int Rno;
     public String Name;
     public float Marks;
     public String City;

     public String toString()
     {
          return  "inside toString method";
     }
}
class program_12
{
     public static void main(String A[])
     {
          Student sobj=new Student();
          
          sobj.Rno=11;
          sobj.Name="Amit";
          sobj.Marks=89.79f;
          sobj.City="Punt";

          System.out.println(sobj);   //implicite call to toString

     }
}