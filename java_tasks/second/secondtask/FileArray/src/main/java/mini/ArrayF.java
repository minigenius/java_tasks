package mini;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.*;
import java.util.Locale;
import java.io.BufferedWriter;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.nio.file.Path;
/**
 * Hello world!
 */
public class ArrayF {

   static double[] loadArrayF(String pathArray) throws FileNotFoundException, InputMismatchException{
       File fileArray = new File(pathArray);
       double[] mas;
       int length = 0;
       try (Scanner sc = new Scanner(fileArray)) {
           while (sc.hasNext()) {
               sc.useLocale(Locale.US);
               double number = sc.nextDouble();
               length += 1;
           }
       }
       mas = new double[length];
       try (Scanner sc = new Scanner(fileArray)){

           for (int i = 0; i < length; i ++) {

               sc.useLocale(Locale.US);
               mas[i] = sc.nextDouble();
           }



       }
       return mas;
   }

   public static void loadArrayF(double[] mas) throws IOException{
       Path pathArray = Paths.get("Array.txt");
       BufferedWriter writer = Files.newBufferedWriter(pathArray);

       for ( int i = 0; i < mas.length; i ++){
           writer.write(String.format(Locale.US, "%.4f", mas[i]));
           writer.newLine();
       }
       writer.close();

   }
}
