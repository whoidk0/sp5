import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int n = 1000;

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt( 1, 10001);
        }

        int minimal = arr[0];
        for (int num : arr) {
            if (num < minimal) minimal = num;
        }
        int duo = 0;
        int max = 0;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] % 16 == minimal || arr[i + 1] % 16 == minimal) {
                duo++;
                max = Math.max(max, arr[i] + arr[i + 1]);
            }
        }
        System.out.println("Максимальная сумма: " + max);
        System.out.println("Минимальный элемент: " + minimal);
        System.out.println("Количество пар: " + duo);
    }
}