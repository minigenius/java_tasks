package mini;
import java.util.ArrayList;
import java.nio.file.Files;
import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.Locale;
/**
 * Hello world!
 */
public class ArrayListFile {
   public static ArrayList<Double> readALFile(String fileName) throws IOException{
       File fileArray = new File(fileName);
       ArrayList<Double> list = new ArrayList<>();



              try (Scanner sc = new Scanner(fileArray)){

                  while(sc.hasNextDouble()) {

                      sc.useLocale(Locale.US);
                      list.add( sc.nextDouble());
                  }



              }
              return list;
   }


   public static void writeALF(ArrayList<Double> mas) throws IOException {
       Path pathArray = Path.of("Array.txt");
       try(BufferedWriter writer =  Files.newBufferedWriter(pathArray)){
           for ( Double element : mas){
               writer.write(element.toString());
               writer.newLine();
           }
       }


       }
   }
