import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Ошибка: укажите пути к двум файлам в аргументах");
            System.exit(1);
        }

        String ellipseFile = args[0];
        String pointsFile = args[1];

        try {
            double[] ellipseData = readEllipse(ellipseFile);
            double x0 = ellipseData[0];
            double y0 = ellipseData[1];
            double a = ellipseData[2];
            double b = ellipseData[3];

            if (a == 0 || b == 0) {
                System.err.println("Ошибка: радиусы эллипса не могут быть равны 0");
                System.exit(1);
            }

            List<double[]> points = readPoints(pointsFile);
            for (double[] point : points) {
                double px = point[0];
                double py = point[1];

                double value = Math.pow(px - x0, 2) / Math.pow(a, 2) + Math.pow(py - y0, 2) / Math.pow(b, 2);

                double epsilon = 1e-9;
                if (Math.abs(value - 1.0) < epsilon) {
                    System.out.println(0);
                } else if (value < 1.0) {
                    System.out.println(1);
                } else {
                    System.out.println(2);
                }
            }

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файлов: " + e.getMessage());
            System.exit(1);
        }
    }

    private static double[] readEllipse(String filePath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line1 = br.readLine();
            String line2 = br.readLine();
            if (line1 == null || line2 == null) {
                throw new IOException("Неверный формат файла эллипса");
            }
            String[] center = line1.trim().split("\\s+");
            String[] radius = line2.trim().split("\\s+");

            return new double[]{
                Double.parseDouble(center[0]),
                Double.parseDouble(center[1]),
                Double.parseDouble(radius[0]),
                Double.parseDouble(radius[1])
            };
        }
    }

    private static List<double[]> readPoints(String filePath) throws IOException {
        List<double[]> points = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\s+");
                points.add(new double[]{
                    Double.parseDouble(parts[0]),
                    Double.parseDouble(parts[1])
                });
            }
        }
        return points;
    }
}