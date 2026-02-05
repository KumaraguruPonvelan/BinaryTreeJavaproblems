
import java.util.*;

class TreeNode{
    int val;
    TreeNodes left;
    TreeNodes right;

    TreeNode(){

    }

    TreeNode (int val){
        this.val=val;
    }

    TreeNode(int val, TreeNodes left, TreeNodes right){
        this.val=val;
        this.left=left;
        this.right=right;
    }
}

class Solution{
    public List<Double> averageOfLevels(TreeNodes root) {
        List<Double> result=new ArrayList<>();
        if (root == null){
            return result;
        }

        Queue <TreeNodes> queue=new LinkedList<>();

        queue.offer(root);


        while (!queue.isEmpty()){
            int levelSize = queue.size();
            double averageLevel=0;
            for (int i=0; i<levelSize;i++){
                TreeNodes currentNode = queue.poll();
                averageLevel+=currentNode.val;
                if (currentNode.left != null){
                    queue.offer(currentNode.left);
                }
                if (currentNode.right!= null){
                    queue.offer(currentNode.right);
                }

            }
            averageLevel=averageLevel/levelSize;
            result.add(averageLevel);
        }


        return result;
    }
}
public class AverageBT {
    public static void main(String[] args) {
        TreeNodes root = new TreeNodes(3);
        root.left = new TreeNodes(9);
        root.right = new TreeNodes(20);
        root.right.left = new TreeNodes(15);
        root.right.right = new TreeNodes(7);

        Solutions solution= new Solutions();
        List<Double> average= solution.averageofLevel(root);

        System.out.println("Average of each level: ");
        System.out.println(average);
    }
}


