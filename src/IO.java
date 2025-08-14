import java.util.Scanner;

public class IO {
    public static void Print(Matrix matrix){
        Complex[][] table = matrix.getTable();
        for(int i=0;i<matrix.getRows();i++){
            for(int g=0;g<matrix.getColumns();g++){
                IO.Print(table[i][g]);
                System.out.print(' ');
            }
            System.out.print('\n');
        }
    }
    public static void Print(Complex complex){
        double r = Math.sqrt(Math.pow(complex.getRe(),2)+Math.pow(complex.getIm(),2));
        double phi=Math.acos(complex.getRe()/r);
        if(r==0){
            System.out.print(r+"*(cos(inf)+i*sin(inf))");
        }
        else{
            System.out.print(r+"*(cos("+phi+")+i*sin("+phi+"))");
        }
    }
    public static Matrix InputMatrix(int x, int y) throws NumberFormatException, NullPointerException{
        Scanner in = new Scanner(System.in);
        Complex[][] table=new Complex[x][y];
        for (int i = 0; i < x; i++) {
            String input = in.nextLine();
            String[] columns = input.split(" ");
            if (columns[0].equals("") && columns.length == y+1) {
                for (int g = 1; g < y; g++) {
                    table[i][g] = Input(columns[g]);
                }
            }
            else if (!columns[0].equals("") && columns.length == y) {
                for (int g = 0; g < y; g++) {
                    table[i][g] = Input(columns[g]);
                }
            }
            else{
                throw new NumberFormatException("Неверное заполнение матрицы");
            }
        }
        return new Matrix(table);
    }
    public static Complex Input(String expr) throws NumberFormatException, NullPointerException{
        String[] parts =expr.split("[-+]");
        double re=0;
        double im=0;
        int where=0;
        try{
            if(parts.length==3){
                if(parts[0].equals("")){
                    where++;
                    re = Double.parseDouble(parts[1]);
                    if(expr.charAt(0)=='-'){
                        re*=-1;
                    }
                    where+=parts[1].length();
                    if(parts[2].contains("i")){
                        im=Double.parseDouble(parts[2].substring(0,parts[2].length()-1));
                        if(expr.charAt(where)=='-'){
                            im*=-1;
                        }
                    }
                    else{
                        throw new NumberFormatException();
                    }

                }
                else{
                    throw new NumberFormatException();
                }
            }
            else if (parts.length==2){
                if(parts[0].equals("")){
                    if(parts[1].contains("i")){
                        im=Double.parseDouble(parts[1].substring(0,parts[1].length()-1));
                        if(expr.charAt(0)=='-'){
                            im*=-1;
                        }
                    }
                    else {
                        re = Double.parseDouble(parts[1]);
                        if(expr.charAt(0)=='-'){
                            re*=-1;
                        }
                    }
                }
                else{
                    if(parts[1].contains("i")) {
                        re = Double.parseDouble(parts[0]);
                        where += parts[0].length();
                        im = Double.parseDouble(parts[1].substring(0, parts[1].length() - 1));
                        if (expr.charAt(where) == '-') {
                            im *= -1;
                        }
                    }
                    else{
                        throw new NumberFormatException();
                    }
                }
            }
            else if(parts.length==1){
                if(parts[0].contains("i")){
                    im = Double.parseDouble(parts[0].substring(0, parts[0].length() - 1));
                }
                else{
                    re = Double.parseDouble(parts[0]);
                }
            }
            else{
                throw new NumberFormatException();
            }
        }
        catch(NumberFormatException|NullPointerException ex){
            throw new NumberFormatException("Неверный формат ввода числа");
        }
        return new Complex(re,im);
    }
}
