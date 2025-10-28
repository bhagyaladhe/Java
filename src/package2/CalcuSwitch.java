package package2;

public class CalcuSwitch {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        char opr ='+';
        int c;

        switch(opr){
            case '+':
                c = a + b;
                System.out.println("Addition "+ c);
                break;
            case '-':
                 c = a - b;
                System.out.println("Subtraction "+ c);
                break;
            case '*':
                 c = a * b;
                System.out.println("Multiplication "+ c);
                break;
        }
    }
}
