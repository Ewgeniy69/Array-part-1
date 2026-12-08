import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Домашнее задание курса");

        System.out.println("Task 1");

        int[] array = new int[]{1, 2, 3};

        double[] array2 = {1.57, 7.654, 9.986};

        int[] array3 = new int[5];
        array3[0] = 5;
        array3[1] = 10;
        array3[2] = 15;
        array3[3] = 20;
        array3[4] = 25;

        System.out.println("Task 2");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        for (int i = 0; i < array2.length - 1; i++) {
            System.out.print(array2[i] + ", ");
        }
        System.out.println(array2[2]);
        for (int i = 0; i < array3.length - 1; i++) {
            System.out.print(array3[i] + ", ");
        }
        System.out.println(array3[4]);

        System.out.println("Task 3");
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
        System.out.println("Task 4");
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 != 0) {
                array[i]++;
            }
            System.out.print(array[i] + " ");
        }
        System.out.println();
        System.out.println("Задачи от ИИ");
        System.out.println("---1");
        int[] aI = {5, 10, 15, 20, 25};
        int sum = 0;
        for (int a : aI) {
            sum = sum + a;
        }
        System.out.println(sum);

        System.out.println("---2");
        int[] aI2 = {3, 5, 7, 9, 4};
        int max = aI2[0];
        for (int i : aI2) {
            if (i > max) {
                max = i;
            }
        }
        System.out.println(max);
        System.out.println("---3");
        int[] aI3 = {4, 8, 15, 16, 23, 42};
        sum = 0;
        for (int i : aI3) {
            sum += i;
        }
        sum = sum / aI3.length;
        System.out.println("Среднее значение массива - " + sum);
        System.out.println("---4");
        aI = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int count = 0;
        for (int i : aI) {
            if (i % 2 == 0) {
                count++;
            }
        }
        System.out.println("Всего четных чисел в массиве - " + count);
        System.out.println("---5");
        aI = new int[]{-5, 3, -2, 7, 0, -1, 4};
        for (int i : aI) {
            if (i > 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        System.out.println("---6");
        aI = new int[]{1, 2, 3, 4, 5};
        for (int i = 0; i < aI.length / 2; i++) {
            int temp = aI[i];
            aI[i] = aI[aI.length - 1 - i];
            aI[aI.length - 1 - i] = temp;
        }
        for (int i : aI) {
            System.out.print(i + " ");

        }
        System.out.println();
        System.out.println("---7 SWAP");
        int a = 20;
        int b = 30;
        int box = a;
        a = b;
        b = box;
        System.out.println("A - " + a + " B - " + b);

        System.out.println("---8 SWAP");
        aI = new int[]{5, 10, 15, 20};
        box = aI[0];
        aI[0] = aI[3];
        aI[3] = box;
        for (int i : aI) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("---9 SWAP");
        aI = new int[]{1, 2, 3, 4, 5, 6};
        for (int i = 0; i < aI.length - 1; i += 2) {
            box = aI[i];
            aI[i] = aI[i + 1];
            aI[i + 1] = box;
        }
        for (int i : aI) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("---10 SWAP");

        aI = new int[]{10, 20, 30, 40, 50, 60};
        for (int i = 0; i < aI.length / 2; i++) {
            box = aI[i];
            aI[i] = aI[aI.length - 1 - i];
            aI[aI.length - 1 - i] = box;
        }
        for (int i:aI) {
            System.out.print (i + " ");

        }
        System.out.println();
        System.out.println("---Цикл For-each # 1");
        aI = new int[]{1, 2, 3, 4, 5, 6};
        for (int i : aI) {
            System.out.println(i);
        }

        System.out.println("---Цикл For-each # 2");
        aI = new int[]{9, 3, 5, 7, 1};
        sum = 0;
        for (int i : aI) {
            sum +=i;
        }
        System.out.println(sum);

        System.out.println("---Цикл For-each # 3");
        aI = new int[]{2, 10, 11, 12, 4, 9, 14, 3, 7};
        count = 0;
        for (int i : aI) {
            if (i % 2 == 0) {
                count ++;
            }
        }
        System.out.println(count);

        System.out.println("---Цикл For-each # 4");
        aI = new int[]{3, 7, 5, 1, 9, 8};
        max = aI[0];
        for (int i : aI) {
            if (i > max) {
                max = i;
            }
        }
        System.out.println(max);

        System.out.println("---Цикл For-each # 5");
        aI = new int[]{-3, 7, -5, -1, -9, 8, 0};
        for (int i : aI) {
            if (i > 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println("Практика на уроке");
        int[] weights = {59, 60, 67, 54, 90, 0};
        int[] weightsCopy = {59, 60, 67, 54, 90, 0};
        boolean arraysAreEqual = true;
        arraysAreEqual = weights.length == weightsCopy.length;
        if (arraysAreEqual) {
            for (int i = 0; i < weights.length; i++) {
                if (weights[i] != weightsCopy[i]) {
                    arraysAreEqual = false;
                }
            }
        }
        if (arraysAreEqual) {
            System.out.println("Arrays ok");
        } else {
            System.out.println("Arrays not OK");
        }
        int maxWeight = -1;
        for (int i : weights) {
            if (i > maxWeight) {
                maxWeight = i;
            }
        }
        System.out.println(maxWeight);
        for (int i = 0; i < weights.length - 1 && weights[i + 1] != 0; i++) {
            System.out.print(weights[i + 1] - weights[i]);
            if (i < weights.length - 2) {
                System.out.print(",");
            }
            Arrays.sort(weights);
        }
        System.out.println();
        System.out.println(Arrays.toString(weights));
        int[] arrays = new int[10];
        Arrays.fill(arrays, 1);
        for (int i : arrays) {
            System.out.print(arrays[i]);
        }


        System.out.println();
        System.out.println("Домашнее задание из курса!!!");
        System.out.println("Task # 1");

        int[] pay = new int[]{40, 20, 60, 3};
        int sum3 = 0;
        for (int number : pay) {
            sum3 += number;
        }
        System.out.println("Сумма трат за месяц составила " + sum + " руб.");

        System.out.println("Task # 2");

        int max2 = pay[0];
        int min = pay[0];
        for (int number : pay) {
            if (number > max2) {
                max2 = number;
            }
            if (number <= min) {
                min = number;
            }
        }
        System.out.println("Минимальная трата за месяц составила " + min + " руб. Максимальная трата за месяц составила " + max + " руб.");

        System.out.println("Task # 3");
        sum = 0;
        for (int number : pay) {
            sum += number;
        }
        double average = (double) sum / pay.length;
        System.out.println("Средняя сумма трат за месяц составила " + average + " руб.");
//Код для SWAP с добавлением новой переменной внутри цикла
        System.out.println("Task # 4");
        char[] reverseFulName = {'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        for (int i = 0; i < reverseFulName.length / 2; i++) {
            int j = reverseFulName.length - 1 - i;
            char temp = reverseFulName[i];
            reverseFulName[i] = reverseFulName[j];
            reverseFulName[j] = temp;
        }
        for (int elm: reverseFulName) {
            System.out.print(elm);
        }
        System.out.println();
//Более простой код для SWAP
        System.out.println("Еще одно решение задачи № 4");
        char[] reverseFulName1 = {'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        int left = 0;
        int right = reverseFulName1.length-1;
        while (left < right) {
            char temp = reverseFulName1[left];
            reverseFulName1[left] = reverseFulName1[right];
            reverseFulName1[right] = temp;
            left++;
            right--;
        }
        for (char name: reverseFulName1) {
            System.out.print(name);
        }
        System.out.println();
//Пишу код для массива без разворота, а просто обратный вывод
        int[] practice = new int[]{1, 2, 3, 4, 5};
        for (int i = practice.length - 1; i >= 0; i--)
            System.out.print(practice[i]);

        System.out.println("Практика по методам массивов");
        // БЛОК № 1
        int[] arrayEx = new int[]{5, 2, 8, 1, 9};
        // 1 Вывод массива
        System.out.println(Arrays.toString(arrayEx));
        // 2 Сортировка и (получается) фактическое изменение массива
        Arrays.sort(arrayEx);
        System.out.println(Arrays.toString(arrayEx));
        // 3 Сравнение массивов. Будет false, так как на предыдущем шаге мы изменили массив путем его сортировки
        int[] array22 = new int[]{5, 2, 8, 1, 9};
        boolean arraysEquals = Arrays.equals(arrayEx, array22);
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
        int left1 = 0;
        int right1 = seven.length - 1;
        while (left1 < right1) {
            int box1 = seven[left1];
            seven[left1] = seven[right1];
            seven[right1] = box1;
            left1++;
            right1--;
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
        int sumT = 0;
        int[] sumMetod = {3, 7, 1, 9, 4};
        for (int elm : sumMetod) {
            sumT += elm;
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










