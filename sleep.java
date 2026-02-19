class A extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(i);
        
        try{
            Thread.sleep(5000);
        }catch(InterruptedException e){
            System.out.println("Interrupt error");
        }
    }
    }
}
public class sleep{
    public static void main(String[] args) {
        A obj = new A();
        obj.start();
    }
}