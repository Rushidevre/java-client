package qns7;

class Outer {

    class Inner {
        void show() {
            System.out.println("inner class");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Outer o = new Outer();
        Outer.Inner i = o.new Inner();

        i.show();
    }
}
