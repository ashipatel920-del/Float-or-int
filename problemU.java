    import java.util.Scanner;
 
public class problemU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double N = sc.nextDouble();
        int A = (int)N;
        if(N==A)
            System.out.println("int " + A );
        else
            System.out.printf("float %d %.3f" ,A,(N-A));
    }
}