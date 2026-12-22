import java.lang.*;
import java.util.*;

public class ConcateInteger{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        String s = Integer.toString(a) + Integer.toString(b);
        int res = Integer.parseInt(s);

        System.out.println(res);


    }
}