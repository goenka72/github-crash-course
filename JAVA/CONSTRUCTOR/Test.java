class Test
{
    Test() //Constructor Syntax
    {
        System.out.println("Constructor");
    }
public static void main(String[] args) {
    Test t1=new Test();
    Test t2=new Test();
    Test t3=new Test(); // Total 5 Object Creation
    Test t4=new Test();
    Test t5=new Test();
}
}