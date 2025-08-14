public class Complex {
    private double re;
    private double im;

    public Complex(){
        this.re=0;
        this.im=0;
    }
    public Complex(Complex x){
        this.re=x.re;
        this.im=x.im;
    }
    public Complex(double re,double im){
        this.re=re;
        this.im=im;
    }
    public Complex(double re){
        this(re,0);
    }

    public Complex sum(Complex val2){
        Complex res=new Complex(this);
        res.im+=val2.im;
        res.re+=val2.re;
        return res;
    }
    public Complex sub(Complex val2){
        Complex res=new Complex(this);
        res.im-=val2.im;
        res.re-=val2.re;
        return res;
    }
    public Complex mul(Complex val2){
        Complex res=new Complex();
        res.re = (this.re * val2.re) - (this.im * val2.im);
        res.im = (this.re * val2.im) + (val2.re * this.im);
        return res;
    }

    public double getRe(){
        return this.re;
    }
    public double getIm(){
        return this.im;
    }
}
