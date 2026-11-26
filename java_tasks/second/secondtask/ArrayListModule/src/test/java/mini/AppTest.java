package mini;

import static org.junit.jupiter.api.Assertions.assertTrue;
import mini.ArrayListFile;

import java.io.IOException;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    @Test
    public void shouldCreateTxt() {
        ArrayList<Double> mas = new ArrayList<>();
        mas.add(2.0);
        mas.add(3.0);
        mas.add(5.9);
        mas.add(-3.3);
        try {
        ArrayListFile.writeALF(mas);

        } catch (IOException e) {
            System.out.println("Ошибка записи: IOException");
        }



    }
    @Test
    public void shouldAnswerWithTrue() {
        assertTrue(true);
    }
}
