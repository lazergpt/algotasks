package by.algotsk;

import java.util.Arrays;
import java.util.HashSet;

/**
 * Есть сортированный массив чисел. Нужно найти такие два значения в массиве, которые после суммирования дадут заданное число k.
 *
 * Решение1: Нужен хэш сет. Проходим по массиву в цикле, считаем rezult - source[i] и проверяем есть ли ответ в HashSet,
 * Если в мапе нет разницы, тогда кладём в неё текущий элемент.
 * Если есть, тогда мы нашли пару и сразу возвращаем new int[]{source[i], rezult - source[i]} - где "rezult - source[i] - по сути то, что лежит в мапе.
 *
 * Сложность: O(n) по сложности и O(n) по памяти, т.к. в худшем случае почти все элементы улетят в сет.
 *
 * Решение 2: Если массив отсортирован изначально, можно решить бинарным поиском.
 * Сложность: O(n * logn) по сложности и O(1) по памяти.
 *
 * Решение 3: Через два указателя для сортированного масива. Два указателя указывают на противоположные концы массива
 * мы суммируем два активных числа и сравниваем с резуьтатом.
 * Если сумма меньше чем результат, тогда левое нам не подходит и мы двигаем левый указатель т.к. даже в сумме с самым большим мы получили результат меньше необходимого.
 * Если сумма больше чем результат, тогда правое нам не подходит и мы двигаем правый указатель т.к. даже в сумме с самым маленьким мы получили результат больше необходимого.
 * Если сумма равна, тогда мы нашли искомое значение.
 *
 * Сложность: O(n) по сложности и O(1) по памяти.
 */
public class FindTwoNumberInArrayWhichGiveTheResultAfterSum {

    static void main() {
        System.out.println("First solution");

        System.out.println(Arrays.toString(findPair(new int[]{-3, 0, 2, 4, 5}, 7)));
        System.out.println(Arrays.toString(findPair(new int[]{-3, 0, 2, 4, 5}, 6)));
        System.out.println(Arrays.toString(findPair(new int[]{-3, -1, 0, 2, 6}, 6)));
        System.out.println(Arrays.toString(findPair(new int[]{-2, 4, 5}, 8)));
        System.out.println(Arrays.toString(findPair(new int[]{-2, -1, 1, 2}, 0)));

        System.out.println("Second solution");

        System.out.println(Arrays.toString(findPairSolution2(new int[]{-3, 0, 2, 4, 5}, 7)));
        System.out.println(Arrays.toString(findPairSolution2(new int[]{-3, 0, 2, 4, 5}, 6)));
        System.out.println(Arrays.toString(findPairSolution2(new int[]{-3, -1, 0, 2, 6}, 6)));
        System.out.println(Arrays.toString(findPairSolution2(new int[]{-2, 4, 5}, 8)));
        System.out.println(Arrays.toString(findPairSolution2(new int[]{-2, -1, 1, 2}, 0)));

    }

    // Решение 1.
    static int [] findPair(int[] source, int rezult)
    {
        HashSet<Integer> buffer = new HashSet<>(source.length);

        for(int i = 0; i < source.length; i++)
        {
            if (buffer.contains(rezult - source[i]))
            {
                return new int[]{source[i], rezult - source[i]};
            }

            buffer.add(source[i]);
        }

        return new int[2];
    }

    // Решение 2.
    static int [] findPairSolution2(int[] source, int rezult)
    {
        int left = 0, right = source.length - 1;

        while(left < right)
        {
            int tempRezult = source[left] + source[right];
            if (tempRezult < rezult)
            {
                left++;
                continue;
            }

            if (tempRezult > rezult)
            {
                right--;
                continue;
            }

            return new int[]{source[left], source[right]};
        }

        return new int[2];
    }
}
