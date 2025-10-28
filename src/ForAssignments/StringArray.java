package ForAssignments;

public class StringArray {
    public static void main(String[] args) {
        String[] studentNames = {"Bhagyashri", "Yogesh", "Pradnya", "Mugdha"};

        for(int i=0; i<studentNames.length; i++){
            System.out.println("Student name for the "+i+ " is "+ studentNames[i]);
        }

        for(String names:studentNames){
            System.out.println("Student names is "+ names);

        }

    }
}
