import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Введите число X: ");
        int x = sc.nextInt();

        System.out.println("Пары индексов, сумма которых равна X:");
        boolean found = false;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] + a[j] == x) {
                    System.out.println(i + " " + j);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Таких пар нет");
        }
    }
}