package thread;

public class Thread1 extends Thread{
    public void run(){
        for (int i = 0; i < 10; i++) {
            System.out.println("This is from thread");
        }
    }
}

class Thread2 implements Runnable{

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("This is from runnable");
        }
    }
}

class Main{
    public static void main(String[] args) {
        Thread1 t = new Thread1();
        t.start();
        Thread2 t2 = new Thread2();
        Thread t3 = new Thread(t2);
        t3.start();
        for (int i = 0; i < 10; i++) {
            System.out.println("this is main method");
        }
    }
}
