import java.util.Scanner;
public class ScientificFrom{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        double a = sc.nextDouble();
        System.out.printf("%.4e\n", a);
    }
}