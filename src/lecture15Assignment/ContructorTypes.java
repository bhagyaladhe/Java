package lecture15Assignment;

public class ContructorTypes {

    ContructorTypes()
    {
        System.out.println("This is a Non Parameterize Constructor");
    }

    ContructorTypes(int num)
    {
        System.out.println("Number is: "+ num);
    }

    ContructorTypes(int a, int b)
    {
         System.out.println("Values are "+a+" and "+b);
    }

    ContructorTypes(String name)
    {
        System.out.println(name);
    }
}
