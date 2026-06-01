class SharedData {

    volatile boolean flag = true;

}

public class VolatileKeyWord {

    public static void main(String[] args) {

        SharedData data = new SharedData();

        Thread t1 = new Thread(() -> {

            System.out.println("Thread started");

            while (data.flag) {
                // waiting until flag becomes false
            }

            System.out.println("Thread stopped");
        });

        Thread t2 = new Thread(() -> {

            try {
                Thread.sleep(3000);
            } catch (Exception e) {
            }

            data.flag = false;

            System.out.println("Flag changed to false");
        });

        t1.start();
        t2.start();
    }
}