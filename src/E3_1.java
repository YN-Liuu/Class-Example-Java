public class E3_1 {
    public final float PI  = 3.14f;
    private double r = 2;
    public double getArea(){
        double area = PI*r*r;
        return area;
    }
    public void getCircule(){
        double c = PI*2*r;
        System.out.println("圆的周长为："+c);
    }
    public static void main(String[] args) {
            E3_1 circle = new E3_1();
            double area = circle.getArea();
            System.out.println("圆的面积为: " + area);
            circle.getCircule();
        }
    }