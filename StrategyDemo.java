package behavioral;

interface Strategy {
    void execute();
}

class FastStrategy implements Strategy {
    public void execute() {
        System.out.println("Fast algorithm");
    }
}

class SafeStrategy implements Strategy {
    public void execute() {
        System.out.println("Safe algorithm");
    }
}

class Context {
    Strategy strategy;

    Context(Strategy strategy) {
        this.strategy = strategy;
    }

    void run() {
        strategy.execute();
    }
}

public class StrategyDemo {
    public static void main(String[] args) {
        Context c1 = new Context(new FastStrategy());
        Context c2 = new Context(new SafeStrategy());

        c1.run();
        c2.run();
    }
}
