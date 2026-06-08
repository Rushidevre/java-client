package qns17;

class Outer {

    class Inner {
        void show() {
            System.out.println("inner class");
        }
    }

    void display(Inner obj) {
        obj.show();
    }
}

public class Main {
    public static void main(String[] args) {

        Outer o = new Outer();
        Outer.Inner i = o.new Inner();

        o.display(i);
    }
}