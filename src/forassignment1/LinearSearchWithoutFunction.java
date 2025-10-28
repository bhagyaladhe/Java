package forassignment1;

public class LinearSearchWithoutFunction {
    public static void main(String[] args) {
        char[] arr = {'B','H','U','R'};
        char letter = 'H';
        int index = -1;

        for(int i=0; i<arr.length; i++){
            if (arr[i] == letter){
                index=i;
            }
        }
        System.out.println("Letter at index "+ index);
    }
}
