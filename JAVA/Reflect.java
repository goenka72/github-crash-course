// class Reflect{
//   public static void main(String[] args) {
//     Reflect a=new Reflect();
//     Class c=a.getClass(); // get class is the Object class 
//     System.out.println(c);
//   }  
// }
// class Reflect 
// {
//     public static void main(String[] args) {
//         Class c=String.class;
//         System.out.println(c);
//     }
// }

// 

// import java.lang.reflect.Field;

// class Reflect{
//     public static void main(String[] args) {
//         try{
//         Class c=Class.forName(args[0]);
//         c.newInstance();
//         Field f[]=c.getDeclaredFields(); //same as .getDeclaredMethods();,.getDeclaredConstructors();
//         for(Field ff:f)
//             System.out.println(ff);

//         System.out.println(c);
        
//     }
//     catch(Exception e)
//     {
//         System.out.println(e);
//     }
// }
// }
// import java.lang.reflect.Field;

// class Reflect{
//     public static void main(String[] args) {
//         try{
//         Class c=Class.forName(args[0]);
//         c.newInstance();
//         Method m[]=c.getDeclaredFields(); //same as .getDeclaredMethods();,.getDeclaredConstructors();
//         System.out.println("****NETHODS_ARE*****");
//         for(Field ff:f)
//             System.out.println(ff);

//         System.out.println(c);
        
//     }
//     catch(Exception e)
//     {
//         System.out.println(e);
//     }
// }
// }

import java.lang.reflect.Modifier;

class Reflect
{
    public static void main(String[] args) {
       
        try
         {
            Class c= Class.forName(args[0]);
            System.out.println(c.getName());
            System.out.println(c.getSuperclass().getName());
            System.out.println(c.isInterface());
            int i=c.getModifiers();
            System.out.println(Modifier.isPublic(i));
            System.out.println(Modifier.isFinal(i));
            System.out.println(Modifier.isPrivate(i));
            System.out.println(Modifier.isAbstract(i));
        }catch(Exception e)
        {
            System.out.println(e);
        }
       
    }
}