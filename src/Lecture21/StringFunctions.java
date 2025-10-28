package Lecture21;
public class StringFunctions {
    public static void main(String[] args) {
        String str = "Bhagyashri";
        String str1 = " is Stad solutions student";
        String str3 = " Bha1gyashri ";

        System.out.println("Length of the string is "+str.length());
        System.out.println(str.isEmpty());
        System.out.println(str3.trim());
        System.out.println(str.equalsIgnoreCase(str3));
        System.out.println(10+20+str);
        System.out.println(str.concat(str1));
        System.out.println(str1.replace("is","was"));
        System.out.println(str1.replaceFirst("is","was"));
        System.out.println(str3.replaceAll("\\d",":"));
        System.out.println(str.indexOf("i"));
        System.out.println(str.lastIndexOf("a"));
        System.out.println(str.charAt(9));
        System.out.println(str.contains("shri"));
        System.out.println(str.startsWith("gya"));
        System.out.println(str.endsWith("shri"));
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());
        char [] chr = str.toCharArray();
        for(char c: chr){
            System.out.println(c);
        }
        int a =3333;
        String str5= String.valueOf(a);
        System.out.println(str5);

        System.out.println(str+10+20);
        System.out.println(str+10);
        System.out.println(str+20/10);
        System.out.println(str+str1);

    }



}
