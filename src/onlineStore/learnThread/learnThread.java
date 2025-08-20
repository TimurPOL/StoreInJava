package onlineStore.learnThread;

public class learnThread  {
    public static int count = 0;


    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new MyThread());
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 50000 ; i++) {
                    count += 1;
                }
            }
        });
        thread1.start();
        thread.start();
        thread.join();
        thread1.join();
        System.out.println(count);

    }

    static class MyThread implements Runnable {

        @Override
        public void run() {
            for (int i = 0; i < 10000; i++) {
                count += 1 ;
            }
        }


    }
}
