public class E3_2 {
    private int length = 6;
    private int width = 10;
    public void getValue(int l, int w){
        length = l;
        width = w;
    }
    public int getC(){
        int c = 2*(length+width);
        return c;
    }
    public void getS(){
        int s = length*width;
        System.out.println("矩形的面积："+s);
    }
    public static void main(String[] args) {
        E3_2 ex32 = new E3_2();
        int c = ex32.getC();
        System.out.println("矩形的周长为 =  " + c);
        ex32.getS();
        ex32.getValue(3,5);
        c = ex32.getC();
        System.out.println("c = "+c);
        ex32.getS();
    }
}
