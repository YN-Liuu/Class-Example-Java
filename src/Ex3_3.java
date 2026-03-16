public class Ex3_3 {
    public final float PI = 3.14f;
    private double r =  2;
    public double getArea(){
        double area = PI*r*r;
        return area;
    }
    public void getCirum(){
        double c = 2*PI*r;
        System.out.println("圆的周长："+c);
    }

    public double getR() {
        return r;
    }

    public void setR(double r) {
        this.r = r;
    }

    public static void main(String[] args) {
        Ex3_3 ex33 = new Ex3_3();
        Ex3_3 ex34 = new Ex3_3();
//        ex33.r = 10;
//        ex34.r = 20;
        ex34.setR(30);
        ex33.setR(20);
        double A = ex33.getArea();
        double B = ex34.getArea();
        System.out.println("B = " + B);
        System.out.println("A = " + A);
        ex33.getCirum();
        ex34.getCirum();
    }
}