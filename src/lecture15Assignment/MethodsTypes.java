package lecture15Assignment;

public class MethodsTypes {

    public static void staticMethod()
    {
        System.out.println("This is a Static Method");
    }
    public void nonStaticMethod()
    {
        System.out.println("This is a Non Static Method");
    }
    public void nonParameterizeMethod()
    {
        System.out.println("This is a Non Parameterize Method");
    }
    public  void ParameterizeMethod(String name)
    {
        System.out.println(name);
    }
    public  String returnTypeMethod()
    {
        return "This is a Return Type Method";
    }
    public int returnWithParamMethod(int a, int b){
        return a*b;
    }
    public  void voidMethod()
    {
        System.out.println("This is a Void Method");
    }

}
