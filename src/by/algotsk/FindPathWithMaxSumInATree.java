package by.algotsk;

/**
 * Есть дерево, которое может содержать отрицательные числа. Нужно найти путь с максимальной сумой значений, но этот путь не обязательно от корня и до листа. В каждую ноду можно заходить только один раз.
 * Решение: Нужно посчитать максимальную суму для каждого поддерева и среди всех поддеревьев мы выберем максимальный путь.
 * Сложность: Время - O(n), т.к. функция вызывается один раз для каждого узла.
 *            Память - O(n)
 */
public class FindPathWithMaxSumInATree {
    private static int result = Integer.MIN_VALUE;

    public static void main()
    {
        System.out.println(maxPathSum(populateTree()));
    }

    private static int maxPathSum(TreeNode root)
    {
        if (root == null)
        {
            return 0;
        }

        int maxLeftPath = maxPathSum(root.left());
        int maxRightPath = maxPathSum(root.right());
        result = Math.max(result, maxLeftPath + maxRightPath + root.value());
        return Math.max(maxLeftPath, maxRightPath) + root.value();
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
