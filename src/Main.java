//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.lang.Math;
public class Main {
    public static void main(String[] args) {
        System.out.println("КОЗИОИ Лаб1 Знаменщиков И.С.");

        double Yзаб = 50;
        double Xзаб = 50;
        double Yок = 30;
        double Xокн1 = 20;
        double Xокн2 = 30;
        double Yин = 15;
        double Xин = 25;
        int n = 100;
        double l1_i, l2_i, l2_1, l2_2;
        double step = Xзаб / n;
        double Pок1 = 0.2, Pок2 = 0.4, k1 = 1, k2 = 0.5;


        // Переменные для хранения минимальных значений и соответствующих точек
        double Pi1min = Double.MAX_VALUE;
        double Pi2min = Double.MAX_VALUE;
        int minPointPi1 = -1;
        int minPointPi2 = -1;
        double minX_i_Pi1 = 0;
        double minX_i_Pi2 = 0;
        double minL1_i = 0;
        double minL2_i = 0;


        //Фиксированные значения l2_1 и l2_2
        l2_1 = Math.sqrt(Math.pow(Xин - Xокн1, 2) + Math.pow(Yин - Yок, 2));
        l2_2 = Math.sqrt(Math.pow(Xин - Xокн2, 2) + Math.pow(Yин - Yок, 2));
        System.out.printf("%nФиксированные расстояния:%n");
        System.out.printf("От окна 1 до цели: l2_1 = %.2f%n", l2_1);
        System.out.printf("От окна 2 до цели: l2_2 = %.2f%n", l2_2);

        //Итерации для l1_i
        System.out.println("Итерации для l1_i");
        for (int i = 0; i <= n; i++)
        {
            double X_i = i * step;
            l1_i = Math.sqrt(Math.pow(Xокн1 - X_i, 2) + Math.pow(Yок - Yзаб, 2));
            double Pi1 = (k1/l1_i) * Pок1 * (k2/l2_1);
            System.out.printf("l1_i Точка %d: X_i = %.1f l1_i = %.2f Pi1 = %.7f%n", i, X_i, l1_i, Pi1);
            // Поиск минимума для Pi1
            if (Pi1 < Pi1min) {
                Pi1min = Pi1;
                minPointPi1 = i;
                minX_i_Pi1 = X_i;
                minL1_i = l1_i;
            }
        }

        System.out.println("\n\n");
        System.out.println("Итерации для l2_1");
        //Итерации для l2_i
        for (int i = 0; i <= n; i++)
        {
            double X_i = i * step;
            l2_i = Math.sqrt(Math.pow(Xокн2 - X_i, 2) + Math.pow(Yок - Yзаб, 2));
            double Pi2 = (k1/l2_i) * Pок2 * (k2/l2_2);
            System.out.printf("l2_i Точка %d: X_i = %.1f l2_i = %.2f Pi2 = %.7f%n", i, X_i, l2_i, Pi2);
            // Поиск минимума для Pi2
            if (Pi2 < Pi2min) {
                Pi2min = Pi2;
                minPointPi2 = i;
                minX_i_Pi2 = X_i;
                minL2_i = l2_i;
            }
        }

        // Вывод результатов
        System.out.println("\n" + "=".repeat(70));
        System.out.println("РЕЗУЛЬТАТЫ МИНИМАЛЬНЫХ ВЕРОЯТНОСТЕЙ:");
        System.out.println("=".repeat(70));

        System.out.printf("Минимальная вероятность проникновения через ОКНО 1:%n");
        System.out.printf("Точка: %d, X_i = %.1f, l1_i = %.2f, Pi1_min = %.7f%n",
                minPointPi1, minX_i_Pi1, minL1_i, Pi1min);

        System.out.printf("%nМинимальная вероятность проникновения через ОКНО 2:%n");
        System.out.printf("Точка: %d, X_i = %.1f, l2_i = %.2f, Pi2_min = %.7f%n",
                minPointPi2, minX_i_Pi2, minL2_i, Pi2min);

        System.out.println("\n" + "=".repeat(70));
        System.out.println("ОБЩИЙ РЕЗУЛЬТАТ (минимальная из двух вероятностей):");

        if (Pi1min < Pi2min) {
            System.out.printf("Наиболее уязвимый маршрут: через ОКНО 1%n");
            System.out.printf("Минимальная вероятность проникновения: Pi_min = %.7f%n", Pi1min);
            System.out.printf("Точка проникновения: X_i = %.1f (точка №%d)%n", minX_i_Pi1, minPointPi1);
        } else {
            System.out.printf("Наиболее уязвимый маршрут: через ОКНО 2%n");
            System.out.printf("Минимальная вероятность проникновения: Pi_min = %.7f%n", Pi2min);
            System.out.printf("Точка проникновения: X_i = %.1f (точка №%d)%n", minX_i_Pi2, minPointPi2);
        }

    }
}