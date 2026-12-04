import java.util.*;

class program_37
{
     public static void main(String A[])
     {
        //Non Synchronised 
         HashMap <Integer,String> hobj=new HashMap<Integer,String>();

         hobj.put(11,"Amit");
         hobj.put(12,"Amit");   //duplicat value
         hobj.put(13,"Rohit");
         hobj.put(14,"Pooja");
         hobj.put(13,"RohitX");  //duplicate key,override value

         System.out.println(hobj);


         

         
        
     }
}