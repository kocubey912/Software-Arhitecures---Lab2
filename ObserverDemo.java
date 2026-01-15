package behavioral;

import java.util.*;

interface Observer {
    void update(String msg);
}

class Subscriber implements Observer {
    private String name;

    Subscriber(String name) {
        this.name = name;
    }

    public void update(String msg) {
        System.out.println(name + " got: " + msg);
    }
}

class Publisher {
    private List<Observer> observers = new ArrayList<>();

    void addObserver(Observer o) {
        observers.add(o);
    }

    void notifyAllObservers(String msg) {
        for (Observer o : observers) {
            o.update(msg);
        }
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        Publisher p = new Publisher();

        p.addObserver(new Subscriber("Ana"));
        p.addObserver(new Subscriber("Ion"));

        p.notifyAllObservers("New Java lab uploaded");
    }
}
