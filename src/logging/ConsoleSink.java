package logging;

public class ConsoleSink implements Sink{
   public void write(String line){
       System.out.println(line);
   }
}
