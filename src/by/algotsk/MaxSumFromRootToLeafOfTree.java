package by.algotsk;

/**
 * Задача: Необходимо найти путь от корня к листу с максимальной суммой.
 * Решение: рекурсивно проваливаемся до самого низа и возвращаем максимальное из левого и правого ребёнка + value.
 * Сложность: Время - O(n), т.к. функция вызывается один раз для каждого узла.
 *            Память - O(n)
 */

public class MaxSumFromRootToLeafOfTree {

    public static void main()
    {
        System.out.println(findSum(populateTree()));
        System.out.println(findSumSecond(populateTree()));
    }

    /**
     * Решение 1:
     * @param tree
     * @return
     */
    private static int findSum( TreeNode tree )
    {
        int maxLeftSum = 0;
        int maxRightSum = 0;

        if (tree.left() == null)
        {
            maxLeftSum += 0;
        }
        else
        {
            maxLeftSum += findSum(tree.left());
        }

        if(tree.right() == null)
        {
            maxRightSum += 0;
        }
        else
        {
            maxRightSum += findSum(tree.right());
        }

        return tree.value() + Math.max(maxLeftSum, maxRightSum);
    }

    /**
     * Решение 2. Более красивое.
     * @return
     */
    private static int findSumSecond( TreeNode tree )
    {
        if (tree == null)
        {
            return 0;
        }

        int maxLeftPath = findSumSecond(tree.left());
        int maxRightPath = findSumSecond(tree.right());
        return Math.max(maxLeftPath, maxRightPath) + tree.value();
    }

    private static TreeNode populateTree()
    {
        TreeNode leaf1 = new TreeNode(2, null, null);
        TreeNode leaf2 = new TreeNode(2, null, null);
        TreeNode branch1 = new TreeNode(3, leaf1, null);
        TreeNode leaf3 = new TreeNode(5, null, null);
        TreeNode leaf4 = new TreeNode(4, null, null);
        TreeNode branch2 = new TreeNode(4, leaf2, branch1);
        TreeNode branch3 = new TreeNode(7, leaf3, leaf4);

        return new TreeNode(1, branch2, branch3);
    }
}

record TreeNode (int value, TreeNode left, TreeNode right){}