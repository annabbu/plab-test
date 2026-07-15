import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Task4 {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Ошибка: укажите путь к файлу с числами в аргументах");
            System.exit(1);
        }

        String filePath = args[0];
        List<Integer> nums = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    nums.add(Integer.parseInt(line));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Ошибка при чтении файла или неверный формат чисел: " + e.getMessage());
            System.exit(1);
        }

        if (nums.isEmpty()) {
            System.err.println("Ошибка: файл пуст");
            System.exit(1);
        }

        Collections.sort(nums);

        int median = nums.get(nums.size() / 2);

        int moves = 0;
        for (int num : nums) {
            moves += Math.abs(num - median);
        }

        if (moves > 20) {
            System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
        } else {
            System.out.println(moves);
        }
    }
}