import java.util.LinkedList;
import java.util.Queue;

public class Printerqueue{
    public static void main(String [] args) {
        Queue<String>printer=new LinkedList<>();
        //decoment are sent to the printer(enqueue at rear)
        printer.add("report.pdf");
        printer.add("Notes.docx");
        printer.add("Photo.png");
        System.out.println("Jobs waiting: " + printer);
        System.out.println("Next to print: " + printer.peek());


        // The printer prints the first job (dequeue from the front)
        System.out.println("Printing: " + printer.remove());
        System.out.println("Jobs left: " + printer.size());
        System.out.println("Queue now: " + printer);
    }
}



