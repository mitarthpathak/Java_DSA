package study;

@FunctionalInterface 
interface A 
    {
        void show (int i );
    }

public class LambdaExpression {
 
    public static void main(String[] args){
        A o1 = new A() {
            public void show(int i)
            {
                System.out.println("hello nigga");
            }
        };
        o1.show(89);

    }
}
