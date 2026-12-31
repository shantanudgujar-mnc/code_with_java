                         //variable
class  variable
{
     int a=10;//instance variable
     static int b=20; //static variable
        
    public static void main(String[]args)
    {
         int c=30;//local variable
         variable obj=new variable();
         System.out.println(obj.a);
         System.out.println(b);
         System.out.print(c);
         
 
        
    }
}
