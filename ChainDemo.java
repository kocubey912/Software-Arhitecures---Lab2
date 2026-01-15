package behavioral;

abstract class Handler {
    Handler next;

    void setNext(Handler next) {
        this.next = next;
    }

    abstract void handle(int value);
}

class LowHandler extends Handler {
    void handle(int value) {
        if (value < 10)
            System.out.println("Low handled " + value);
        else if (next != null)
            next.handle(value);
    }
}

class HighHandler extends Handler {
    void handle(int value) {
        System.out.println("High handled " + value);
    }
}

public class ChainDemo {
    public static void main(String[] args) {
        Handler low = new LowHandler();
        Handler high = new HighHandler();
        low.setNext(high);

        low.handle(5);
        low.handle(20);
    }
}
