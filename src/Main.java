//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        System.out.println("\nHomework 8");

        System.out.println("\nЗадача 1");

        int[] array = new int[]{1, 2, 3};

        double[] array2 = new double[]{1.57, 7.654, 9.986};

        boolean[] array3 = new boolean[]{true, false, true};

        System.out.println("\nЗадача 2");

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(); // Переход на новую строку

        for (int i = 0; i < array2.length; i++) {
            System.out.print(array2[i]);
            if (i < array2.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = 0; i < array3.length; i++) {
            System.out.print(array3[i]);
            if (i < array3.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        System.out.println("\nЗадача 3");

        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = array2.length - 1; i >= 0; i--) {
            System.out.print(array2[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int i = array3.length - 1; i >= 0; i--) {
            System.out.print(array3[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        System.out.println("\nЗадача 4");

        for (int i = 0; i < array.length; i++) {
            // Проверяем, является ли элемент нечётным (остаток от деления на 2 не равен 0)
            if (array[i] % 2 != 0) {
                // Если число нечётное, прибавляем 1 — оно становится чётным
                array[i] = array[i] + 1;
            }
        }
        System.out.println(java.util.Arrays.toString(array));
    }
}