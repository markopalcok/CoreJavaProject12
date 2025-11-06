public class Main {
    void main(){
        // TODO: Create a single PrinterTask object
        final Thread thread1 = new Thread(new PrinterTask("Worker-1"));
        final Thread thread2 = new Thread(new PrinterTask("Worker-2"));

        // TODO: Create two threads using the same task
        // Name them "Worker-1" and "Worker-2"

        // TODO: Start both threads
        thread1.start();
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        thread2.start();


        try{
            thread1.join();
            thread2.join();
        }
        catch(final InterruptedException e){
            System.out.println("Interuted not a good");
        }
        // TODO: Use join() to wait for both threads to finish
    }
}
