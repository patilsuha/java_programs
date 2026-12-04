import java.util.*;

class program_26
{
     public static void main(String A[])
     {
          Stack<String> sobj=new Stack <String>();
          System.out.println(sobj.empty());
          
          sobj.push("Pune");
          sobj.push("Mumbai");
          sobj.push("Satara");
          sobj.push("Nashik");
          sobj.push("thane");
         

          System.out.println(sobj);
          System.out.println(sobj.search("Satara"));
          System.out.println(sobj.search("Sangli"));
          System.out.println(sobj.search("thane"));
          System.out.println(sobj.empty());



     }
}