public class Factors {
    public static void printFactor(int number) {
        System.out.println("factors of " + number + " ARE :");
 for (int i=1; i <= number; i++) {
    if(number % i == 0)
        System.out.println(i);

    
}
System.out.println("");
    }
    public static void main(String[] args) {
        int i = 8;
        printFactor(i);
    }
}