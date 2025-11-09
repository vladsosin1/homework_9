import java.util.Random;

public class Generate {

    // пустой массив из 3 строк
    private int[] array = new int[3];
    private Random random = new Random();

    // метод, который заполняет массив
    public void randomNumbers() {
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(3);
        }
    }

    public void printRandomNumber() {
        randomNumbers();
        int randomIndex = random.nextInt(3);

        System.out.println("Значение из массива: " + array[randomIndex]);
    }

}