/**
 * Класс матриц с числом строк <b>rows</b> и числом столбцов <b>columns</b>
 * @author Андрей Безухов
 * @version 1.0
 */
public class Matrix {
    /**Поле строки */
    private int rows;
    /**Поле столбцы */
    private int columns;
    /**Поле двумерного массива матрицы комплексных чисел */
    Complex[][] table;
    /**Двухпараметрический конструктор, принимающий значения числа строк и столбцов
     * @param x - число строк
     * @param y - число столбцов
     * @see Matrix#Matrix(int,int)
     * */
    public Matrix(int x, int y){
        this.rows=x;
        this.columns=y;
        table= new Complex[x][y];
    }
    /**Конструктор по умолчанию
     * @see Matrix#Matrix()
     * */
    public Matrix(){
        this.rows=2;
        this.columns=2;
        table= new Complex[rows][columns];
    }
    /**Однопараметрический конструктор, принимающий значение размерности матрицы, создаёт квадратную матрицу
     * @param size - размерность матрицы
     * @see Matrix#Matrix(int)
     * */
    public Matrix(int size){
        this(size,size);
    }
    /**Конструктор копирования, создаёт аналогичную аргументу матрицу
     * @param matrix - матрица
     * @see Matrix#Matrix(Matrix)
     * */
    public Matrix(Matrix matrix){
        this.rows= matrix.rows;
        this.columns=matrix.columns;
        this.table=new Complex[rows][columns];
        for(int i=0;i<rows;i++){
            for(int g=0;g<columns;g++){
                this.table[i][g]=matrix.table[i][g];
            }
        }
    }
    /**Конструктор, создающий матрицу по данному двумерному массиву
     * @param table - данный двумерный массив комплексных чисел
     * @see Matrix#Matrix(Complex[][])
     * */
    public Matrix(Complex[][] table){
        this.rows= table.length;
        this.columns=table[0].length;
        this.table=new Complex[rows][columns];
        for(int i=0;i<rows;i++){
            for(int g=0;g<columns;g++){
                this.table[i][g]=table[i][g];
            }
        }
    }
    /**Функция сложения матриц
     * @param m2 - второй операнд сложения (матрица)
     * @return новый объект-матрицу, результат сложения
     * */
    public Matrix sum(Matrix m2) throws NumberFormatException{
        if(this.rows==m2.rows && this.columns==m2.columns){
            Matrix res = new Matrix(this);
            for(int i=0;i<m2.rows;i++){
                for(int j=0;j<m2.columns;j++){
                    res.table[i][j]=res.table[i][j].sum(m2.table[i][j]);
                }
            }
            return res;
        }
        else{
            throw new NumberFormatException("Нельзя сложить матрицы разных размерностей");
        }
    }
    /**Функция вычитания матриц
     * @param m2 - вычитаемое (матрица)
     * @return новый объект-матрицу, разность
     * */
    public Matrix sub(Matrix m2) throws NumberFormatException{
        if(this.rows==m2.rows && this.columns==m2.columns){
            Matrix res = new Matrix(this);
            for(int i=0;i<m2.rows;i++){
                for(int j=0;j<m2.columns;j++){
                    res.table[i][j]=res.table[i][j].sub(m2.table[i][j]);
                }
            }
            return res;
        }
        else{
            throw new NumberFormatException("Нельзя проводить операцию вычитания между матрицами разных размерностей");
        }
    }
    /**Функция умножения матриц
     * @param m2 - второй множитель (матрица)
     * @return новый объект-матрицу, произведение
     * */
    public Matrix mul(Matrix m2) throws NumberFormatException{
        if(this.columns==m2.rows){
            Matrix res = new Matrix(this.rows,m2.columns);
            for(int i=0;i<this.rows;i++){
                for(int j=0;j<m2.columns;j++){
                    Complex temp=new Complex();
                    for(int g=0;g<m2.rows;g++){
                        temp=temp.sum(this.table[i][g].mul(m2.table[g][j]));
                    }
                    res.table[i][j]=temp;
                }
            }
            return res;
        }
        else{
            throw new NumberFormatException("Размерности матриц не подходят для перемножения");
        }
    }
    /**Функция транспонирования матрицы
     * @return новый объект, транспонированную матрицу
     * */
    public Matrix trans(){
        Matrix res=new Matrix(this.columns,this.rows);
        for(int i=0;i<this.rows;i++){
            for(int g=0;g<this.columns;g++){
                res.table[g][i]=this.table[i][g];
            }
        }
        return res;
    }
    /**Функция вычисление определителя матрицы
     * @return комплексное число - определитель матрицы
     * */
    public Complex determinant() throws NumberFormatException {
        if(this.rows==this.columns){
            Complex res=new Complex();
            if(this.rows==2 && this.columns==2){
                return res.sum(new Complex(this.table[0][0].mul(this.table[1][1]).sub(this.table[0][1].mul(this.table[1][0]))));
            }
            else{
                for(int i=0;i<this.columns;i++){
                    Matrix sub = new Matrix(this.rows-1,this.columns-1);
                    for(int g=1;g<this.rows;g++){
                        for(int j=0;j<this.columns;j++){
                            if(j>i){
                                sub.table[g-1][j-1]=this.table[g][j];
                            }
                            else if(j<i){
                                sub.table[g-1][j]=this.table[g][j];
                            }
                        }
                    }
                    res=res.sum(sub.determinant().mul(new Complex(Math.pow(-1,i)*this.table[0][i].getRe(),Math.pow(-1,i)*this.table[0][i].getIm())));
                }
                return res;
            }
        }
        else{
            throw new NumberFormatException("Нельзя высчитать определитель неквадратной матрицы");
        }
    }
    /**Геттеры:
     * Возвращают {@link Matrix#rows}, {@link Matrix#columns}, {@link Matrix#table}
     * @see Matrix#getRows()
     * @see Matrix#getColumns()
     * @see Matrix#getTable()
     * @return возвращают значения соответствующих полей*/
    public int getRows(){
        return this.rows;
    }
    public int getColumns(){
        return this.columns;
    }
    public Complex[][] getTable(){
        return this.table;
    }
}
