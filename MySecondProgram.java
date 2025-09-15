public class MySecondProgram {
    public static void main(String[] args) {
        String string1 = "Hello";
        String string2 = "Class";

        int num1 = 22 ;
        double num2 = 1.5;

        char third = string1.charAt(2);
        
        double sum = num1 + num2;

        char second = Character.toUpperCase(string2.charAt(1));

        char a = string2.charAt(0);

        char b = string2.charAt(1);

        int c = num1;

        char d = string1.charAt(string1.length() - 1);

        double e = num2;

        char f = '!';
    
        String password = "" + a + b + c + d + e + f;

        System.out.println("Third character from string1: " + third);
        System.out.println("Sum of numbers: " + sum);
        System.out.println("Second character from string2 (uppercase): " + second);
        System.out.println("Password: " + password);


    }
}
