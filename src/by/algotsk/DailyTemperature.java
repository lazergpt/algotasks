package by.algotsk;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
/**
 * Дан массив целых чисел `temperatures`, представляющий ежедневные температуры. Необходимо вернуть массив `answer`, где `answer[i]` — это количество дней, которое нужно подождать после `i`-го дня,
 * чтобы наступил более теплый день. Если в будущем такого дня не предвидится, то `answer[i]` должно быть равно `0`.
 *
 * Решение 1: Два цикла, первый идёт по всем цифрам, второй считает от текущего элемента до следующего большего чем i-ый.
 * Сложность: О(n^2), память O(n) - для массива ответа.
 *
 * Решение 2: Два цикла, первый идёт по всем цифрам с права на лево, второй цикл удаляет из стека все дни, которые по температуре ниже нашего.
 * После второго цикла стек либо пуст, либо имеет день теплее нашего.
 * После второго цикла, если стек не пуст, тогда берём его вершину и достаём индекc для вычисления разницы между теплейшим и текущим (index - i)
 * В конце первого цикла добавляем информацию о новом дне в стек.
 * Сложность: О(N) на вложенный цикл. В стек мы кладём всегда один элемент и, или ничего не достаём, или достаём несколько за раз, но в сумме получается не больше N на все проходы, память O(n) - для массива ответа.
 */
public class DailyTemperature {
    static void main() {
        int[] days = {13, 12, 15, 11, 9, 12, 16};

        System.out.println(Arrays.toString(temperatures(days)));
        System.out.println(Arrays.toString(temperatures2(days)));
    }

    // Решение 1.
    private static int[] temperatures(int[] days)
    {
        int[] answers = new int[days.length];
        int counter;

        for (int i = 0; i < days.length; i++) {
            counter = 0;
            for (int j = i; j < days.length; j++ )
            {
                if (days[i] < days[j])
                {
                    answers[i] = counter;
                    break;
                }

                counter++;
            }
        }

        return answers;
    }

    record C(int value, int index){}

    // Решение 1.
    private static int[] temperatures2(int[] days)
    {
        int[] answers = new int[days.length];
        Deque<C> stack = new LinkedList<>();

        for (int i = days.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek().value <= days[i]){
                System.out.println("!");
                stack.pop();
            }

            if (!stack.isEmpty()) {
                answers[i] = stack.peek().index - i;
            }


          stack.push(new C(days[i], i));
        }

        return answers;
    }
}