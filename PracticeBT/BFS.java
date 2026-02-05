package PracticeBT;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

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

 class Solution {
    public List<List<Integer>> levelOrder(TreeNodess root){
        List<List<Integer>> result = new ArrayList<>();

        if (root == null){
            return result;
        }
        Queue<TreeNodess> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()){
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();

            for (int i=0; i<levelSize; i++){
                TreeNodess currentNode =queue.poll();
                currentLevel.add(currentNode.val);


                if (currentNode.left != null){
                    queue.offer(currentNode.left);
                }
                if (currentNode.right != null){
                    queue.offer(currentNode.right);
                }
            }
            result.add(currentLevel);
        }
        return  result;
    }
}

public class BFS {
    public static void main(String[] args) {
        TreeNodess node15 = new TreeNodess(15);
        TreeNodess node7 = new TreeNodess(7);
        TreeNodess node20 = new TreeNodess(20, node15, node7); // 20 connects to 15 and 7
        TreeNodess node9 = new TreeNodess(9);
        TreeNodess root = new TreeNodess(3, node9, node20);// Root 3 connects to 9 and 20
        // --- Step 2: Run the Algorithm ---
        Solution solution = new Solution();
        List<List<Integer>> output = solution.levelOrder(root);

        // --- Step 3: Print the Result ---
        System.out.println("Level Order Traversal Output:");
        System.out.println(output);


    }


}


