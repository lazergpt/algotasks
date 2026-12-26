package by.algotsk;

/**
 * В кинотеатре только один ряд сидений представленный массивом из 0 и 1. 1 - место занято, 0 свободно.
 * Необходимо вывести значение, которое указывает на максимальное удаление от других мест.
 *
 * Решение: Идём по массиву и считаем к-во пустых мест пока не наткнёмся на занятое.
 * Если насткнулись на занятое, тогда прикидываем, полученный промежуток больше предыдущих, если да то сохраняем его как самый большой промежуток.
 *
 * Сложность: О(n) - один проход по массиву. О(1) - по памяти, храним только макс значение + одно промежуточное.
 */
public class FromPeopleFarAway {

    static void main() {
        System.out.println(maxDistanceToThePearson(new int[]{1, 0, 0, 0, 1}));
        System.out.println(maxDistanceToThePearson(new int[]{1, 0, 1, 0, 0, 1, 0, 0, 0, 1}));
        System.out.println(maxDistanceToThePearson(new int[]{1, 0, 1, 0}));
    }

    public static int maxDistanceToThePearson(int []array)
    {
        int maxWidth = 0;
        int widthCounter = 0;

        for (int i = 0; i < array.length; i++)
        {
            if (array[i] == 1)
            {
                maxWidth = Math.max(maxWidth, widthCounter);
                widthCounter = 0;
                continue;
            }
            widthCounter++;
        }

        return (int)Math.ceil(maxWidth/2.0);
    }
}
