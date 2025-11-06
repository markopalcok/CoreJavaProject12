public class PrinterTask implements Runnable{
    final private String name;
    PrinterTask(final String name){
        this.name = name;
    }
    @Override
    public void run(){
        for(int i = 1; i <= 5;i++){
            try {
                System.out.println(this.name+ ": Running task " + i);
                Thread.sleep(1000);
            } catch (final InterruptedException e) {
                System.out.println("Not a good");
            }

        }
    }
}
