public class Main {
    public static void main(String[] args) {
        Result result = new Result();
        Thread chicken = new Thread(new Chicken(result), "Chicken");
        Thread egg = new Thread(new Egg(result), "Egg");
        chicken.start();
        egg.start();
        try {
            chicken.join();
            egg.join();
        } catch (InterruptedException _) {}
        if (!chicken.isAlive() && !egg.isAlive()) {
            result.getWinner();
        }
    }
}
class Result {
    String winner;
    public synchronized void printt(String word) {
        System.out.println(word);
        winner = word;
    }
    public synchronized void getWinner() {
        if (winner.equals("Курица")) {
            System.out.println("Победила " + winner);
        } else {
            System.out.println("Победило " + winner);
        }

    }
}

class Chicken implements Runnable {
    Result result;
    Chicken(Result result) {
        this.result = result;
    }
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            result.printt("Курица");
            try{
                Thread.sleep(100);
            } catch (InterruptedException _) {}
        }
    }
}
class Egg implements Runnable {
    Result result;

    Egg(Result result) {
        this.result = result;
    }
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            result.printt("Яйцо");
            try{
                Thread.sleep(100);
            } catch(InterruptedException _){}
        }
    }
}
