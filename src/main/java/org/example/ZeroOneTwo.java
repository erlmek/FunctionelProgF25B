package org.example;

public class ZeroOneTwo {

    public interface ZeroArgument {
        public void myFunc();
    }

    public interface OneArgument {
        public void myFunc(String str);
    }

    public static void printZero(ZeroArgument z0) {
        z0.myFunc();
    }

    public interface TwoArgument {
        public int myFunc(int a, int b);
    }

    public static void main(String[] args) {
        ZeroArgument z = () -> System.out.println("Hello I am an interface");
        printZero(z);

        OneArgument out = (str) -> System.out.println(str);
        out.myFunc("Kalder med denne string som parameter");

        TwoArgument two = (x, y) -> x + y;
        int i1 = two.myFunc(1, 2);
        System.out.println(i1);

    }

}
