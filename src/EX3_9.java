class book {
    boolean flag;
    private float price;
    book(boolean f,float p){
        flag = f;
        price = p;
    }
    void change(book a_book,boolean f,float p){
        a_book.flag = f;
        a_book.price = p;
    }
    public void output(){
        System.out.println("是否订阅："+flag+" "+"价格"+price);
    }
}
public class EX3_9{
    public static void main(String[] args) {
        book b = new book(false,36.5f);
        System.out.println("调用之前");
        b.output();
        b.change(b,true,100f);
        System.out.println("调用之后");
        b.output();
    }
}
