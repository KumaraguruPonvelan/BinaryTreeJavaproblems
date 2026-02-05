package PracticeBT;
import java.util.*;
class TreeNodess {
    int val;
    TreeNodess left;
    TreeNodess right;

    TreeNodess(){

    }

    TreeNodess(int val){
        this.val =val;
    }

    TreeNodess(int val, TreeNodess left, TreeNodess right){
        this.val = val;
        this.left = left;
        this.right=right;
    }
}

class Solutionss {
    public int minDepth(TreeNodess root) {
        if (root == null){
            return 0;
        }

        Queue<TreeNodess> queue =new LinkedList<>();
        queue.offer(root);

        int depth = 1;

        while (!queue.isEmpty()) {

            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {

                TreeNodess currentNode = queue.poll();

                // If leaf node found, return depth
                if (currentNode.left == null && currentNode.right == null) {
                    return depth;
                }

                if (currentNode.left != null) {
                    queue.offer(currentNode.left);
                }

                if (currentNode.right != null) {
                    queue.offer(currentNode.right);
                }
            }

            depth++;
        }

        return depth;
    }
}



public class depth {
    public static void main(String[] args) {
        TreeNodess root = new TreeNodess(1);
        root.left = new TreeNodess(2);
        root.right = new TreeNodess(3);
        root.right.right = new TreeNodess(4);

        Solutionss solutionss = new Solutionss();
        int minDepth = solutionss.minDepth(root);

        System.out.println("Minimum Depth of the tree: " + minDepth);

    }
}
