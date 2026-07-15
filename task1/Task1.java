import java.util.ArrayList;
import java.util.List;

public class Task1 {
    public static void main(String[] args) {
        if (args.length < 4) {
            System.err.println("Ошибка: необходимо передать параметры n1 m1 n2 m2");
            System.exit(1);
        }

        try {
            int n1 = Integer.parseInt(args[0]);
            int m1 = Integer.parseInt(args[1]);
            int n2 = Integer.parseInt(args[2]);
            int m2 = Integer.parseInt(args[3]);

            String path1 = getCircularPath(n1, m1);
            String path2 = getCircularPath(n2, m2);

            System.out.println(path1 + path2);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: параметры должны быть целыми числами");
            System.exit(1);
        }
    }

    private static String getCircularPath(int n, int m) {
        StringBuilder path = new StringBuilder();
        int curr = 0;

        while (true) {
            path.append(curr + 1);
            curr = (curr + m - 1) % n;
            if (curr == 0) {
                break;
            }
        }
        return path.toString();
    }
}