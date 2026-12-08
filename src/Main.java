import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Практика по методам массивов");
        // БЛОК № 1
        int[] array = new int[]{5, 2, 8, 1, 9};
        // 1 Вывод массива
        System.out.println(Arrays.toString(array));
        // 2 Сортировка и (получается) фактическое изменение массива
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));
        // 3 Сравнение массивов. Будет false, так как на предыдущем шаге мы изменили массив путем его сортировки
        int[] array2 = new int[]{5, 2, 8, 1, 9};
        boolean arraysEquals = Arrays.equals(array, array2);
        System.out.println(arraysEquals);
        // 4 Копирование массива
        int[] arr = {10, 20, 30};
        int[] copy = Arrays.copyOf(arr, 3);
        System.out.println(Arrays.toString(copy) + " " + Arrays.toString(arr));
        // 5 Заполнение массива
        int[] arr2 = new int[10];
        Arrays.fill(arr2, 7);
        System.out.println(Arrays.toString(arr2));

        // БЛОК № 2
        // 6 Поиск элемента
        int[] numbers = new int[]{4, 8, 16, 23, 42};
        int no = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 15) {
                no = i;
                break;
            }
        }
        System.out.println(no);

        // 7
        int[] seven = new int[]{1, 2, 3, 4, 5};
        int left = 0;
        int right = seven.length - 1;
        while (left < right) {
            int box = seven[left];
            seven[left] = seven[right];
            seven[right] = box;
            left++;
            right--;
        }
        for (int sev : seven) {
            System.out.print(sev + " ");
        }
        // Console: 5 4 3 2 1
        System.out.println();

        // 8 Пузырьковая сортировка
        int[] bubbles = new int[]{5, 2, 8, 1, 9, 12, 13, 10, 7, 4};
        for (int i = 0; i < bubbles.length - 1; i++) { // На данном шаге мы идем по индексам массива с 0 до 4
            for (int j = 0; j < bubbles.length - 1 - i; j++) { // Затем добавляется цикл, который идет по тому же массиву НО до предпоследнего индекса (при i = 0  до 3)
                if (bubbles[j] > bubbles[j + 1]) { // и при этом еще сравниваем первый и второй значения, потом 2 и 3 и тд
                    int temp = bubbles[j]; // Тут все свапается
                    bubbles[j] = bubbles[j + 1];// и свапается
                    bubbles[j + 1] = temp;// и все еще свапается
                }
            }
        }
        for (int bubble : bubbles) { // тут ясно цикл и вывод нового массива отсортированного пузырьковой сортировкой
            System.out.print(bubble + " ");
        }
        System.out.println();

        // 9 Второй максимум (решил делать по образу пузырьковой сортировки)
        int[] secondMax = new int[]{10, 5, 8, 20, 3}; // задаем массив
        for (int i = 0; i < secondMax.length - 1; i++) {//запускаем цикл проходов по массиву
            for (int j = 0; j < secondMax.length - 1 - i; j++) {// внутри делаем цикл в рамках которого сравниваем и сортируем
                if (secondMax[j] > secondMax[j + 1]) {// далее свапаем и этими свапами хочу сортировать чтобы в конце было максимальное значение
                    int temp = secondMax[j];// свапаю
                    secondMax[j] = secondMax[j + 1];// магия
                    secondMax[j + 1] = temp;// магия и оп...
                }
            }
        }
        System.out.println("Второй максимум в массиве - " + secondMax[secondMax.length - 2]);// вывод максимума, так как это второе с конца значение

        //БЛОК 3
        // 10 Сумма метода
        int sum = 0;
        int[] sumMetod = {3, 7, 1, 9, 4};
        for (int elm : sumMetod) {
            sum += elm;
        }
        System.out.println(sum);
        int sum2 = Arrays.stream(sumMetod).sum();
        System.out.println(sum2);

        // 11 Вывод массива без дубликатов
        int[] twix = {1, 2, 2, 3, 3, 3, 4};
        System.out.print(twix[0] + " ");
        for (int i = 1; i < twix.length; i++) {
            if (twix[i] != twix[i - 1]) {
                System.out.print(twix[i] + " ");
            }
        }
        System.out.println();

        // 12 Слияние массивов
        int[] arrayOne = {1, 3, 5};
        int[] arrayTwo = {2, 4, 6};
        int[] newArray = new int[arrayOne.length + arrayTwo.length];
        int index = 0;
        for (int elm: arrayOne) {
            newArray[index] = elm;
            index++;
        }
        for (int elm: arrayTwo) {
            newArray[index] = elm;
            index++;
        }
        Arrays.sort(newArray);
        System.out.print(Arrays.toString(newArray));

    }
}










