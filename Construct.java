public class Construct {
    int x,y;
    float p,q;
    Construct(){
        x=10;
        y=11;
        p=10.5f;
        q=0.5f;
    }
    Construct(int m,int n){
        x = m;
        y = n;
    }
    Construct(int a,float b){
        x=a;
        p=b;
    }
    Construct(int c,int d,float g,float h){
        x=c;
        y=d;
        p=g;
        q=h;
    }

    void display(){
        System.out.println(x+" "+y+" "+p+" "+q);
    }
    public static void main(String[] args) {
        Construct c1 = new Construct();
        Construct c2 = new Construct(10,20);
        Construct c3 = new Construct(12,2.5f);
        Construct c4 = new Construct(15,20,5.65f,25.5f);

        c1.display();
        c2.display();
        c3.display();
        c4.display();

    }
}
