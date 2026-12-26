package by.algotsk;

/**
 * Задача: Есть двумерный массив. Значения в нём отсортированый следующим образом. Строчки отсортированы с лева на право. Столбцы осортированы с верху в низ.
 * Необходимо понять, есть ли в нём заданное значение.
 *
 * Решение: Важно! Нужно двигаться с правого угла на лево, правый угол содержит самые большие значения: двигаемся на лево пока значение не станет меньше искомого,
 * Если стало, начинаем двигаться в низ, пока значение не станет больше искомому, затем опять на лево и т.д. пока не попадём в искомое.
 * Если вышли за пределы или не нашли искомое, то возвращаем false.
 *
 * Сложность: O(n + m)
 */

public class FindNumberInSortedTwoDimensionalArray {

    static void main() {
        int[][] sortedMatrix = new int[][]{
                {1, 4, 7, 11, 15, 16},
                {2, 5, 8, 12, 19, 22},
                {3, 6, 9, 16, 22, 24},
                {10, 13, 14, 17, 24, 27},
                {18, 21, 23, 26, 30, 36}
        };

        System.out.println(SearchInSortedMatrix(sortedMatrix, 14));
    }

    private static boolean SearchInSortedMatrix( int[][] sortedMatrix, int searchable )
    {
        if (sortedMatrix == null || sortedMatrix.length == 0 || sortedMatrix[0].length == 0)
        {
            return false;
        }

        int i = 0, j = sortedMatrix[0].length - 1;

        while ( i < sortedMatrix.length && j >= 0 )
        {
            if (sortedMatrix[i][j] == searchable)
            {
                System.out.printf("i - %d, j - %d%n", i, j);
                return true;
            }

            if (sortedMatrix[i][j] > searchable)
            {
                j--;
            }
            else {
                i++;
            }
        }

        return false;
    }
}
