import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try{
            Scanner sc=new Scanner(System.in);
            int a;
            int b;
            a=sc.nextInt();
            b=sc.nextInt();
            Matrix m1 = new Matrix(IO.InputMatrix(a,b));
            int c;
            int d;
            c=sc.nextInt();
            d=sc.nextInt();
            Matrix m2=new Matrix(IO.InputMatrix(c,d));
            IO.Print(m1.trans());
            IO.Print(m2.determinant());
            System.out.print("\n");
            IO.Print(m1.mul(m2));
        }
        catch(NullPointerException|NumberFormatException ex){
            System.out.println(ex);
        }
    }
}