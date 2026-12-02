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
                System.out.println("hello the old method");
            }
        };
        o1.show(89);
        //this above is the old method
        //here we can use the lambda expression to reduce the line of the code
        //here as you can see the new keyword and all the other
        A o2 = (int i ) -> { 
            System.out.println("yoooo, this is the new and cool lambda method");
        };
        o2.show(78);
    }
}
