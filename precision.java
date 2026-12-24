public class precision{
    public static void precise(float a, float b){
        System.out.printf("%.3f%n", a / b);

    }
    public static void main(String[] args){
        float a = 5.23f;
        float b = 4.23f;
        precise(a, b);
    }
}