package lecture15Assignment;

public class CallMethods {
    public static void main(String[] args) {

        MethodsTypes obj = new MethodsTypes();
        MethodsTypes.staticMethod();               //Static method calling
        obj.nonStaticMethod();                     //Non static method calling
        obj.nonParameterizeMethod();               //Non parameterization method
        obj.ParameterizeMethod("This is a Parameterize Method");     //Parameterization method
        System.out.println(obj.returnTypeMethod());                        //Return type method without parameterization
        int multiply= obj.returnWithParamMethod(4,5);                //Return type with parameterization
        System.out.println(multiply);
        obj.voidMethod();                                                  //void method
    }
}
