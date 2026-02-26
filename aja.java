

public class aja {
    public static void main(String[] args) {
        Runnable task = ()-> 
            System.out.println(""+ Thread.currentThread().getName());
        
        task.start();
    }
}
