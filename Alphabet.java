public class Alphabet{
    public static void chara(char c1, char c2){
        while(c1 <= c2){
            System.out.print(c1 + " ");
            c1++;
        }
    }
    public static void main(String[] args){
    
        char c1 = 'A', c2 = 'Z';
        chara(c1, c2);

       
    }
    }
    