class Thread1 extends Thread {
    @Override
    public void run() {
        System.out.println("Helo");
    }
}

class Thread2 {
    public static void main(String[] args) throws InterruptedException {
        Thread1 t1 = new Thread1();
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());
        Thread.sleep(2000);
        System.out.println(t1.getState());
        t1.join();
        System.out.println(t1.getState());
    }
}
