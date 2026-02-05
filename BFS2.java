import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class TreeNodes {
    int val;
    TreeNodes left;
    TreeNodes right;

    TreeNodes(){}

    TreeNodes(int val){
        this.val = val;
    }
    TreeNodes(int val, TreeNodes left, TreeNodes right){
        this.val=val;
        this.left=left;
        this.right=right;
    }
}
class Solutions {
    public List<List<Integer>> levelOrderBottom (TreeNodes root){
        List<List<Integer>> result=new ArrayList<>();
        if (root == null){
            return result;
        }
        Queue<TreeNodes> queue=new LinkedList<>();

        queue.offer(root);

        while ( !queue.isEmpty()){
            int levelSize = queue.size();
            List<Integer> currentlevel = new ArrayList<>();

            for (int i=0;i<levelSize;i++){
                TreeNodes currentNode=queue.poll();
                currentlevel.add(currentNode.val);

                if (currentNode.left != null){
                    queue.offer(currentNode.left);
                }

                if (currentNode.right != null){
                    queue.offer(currentNode.right);
                }
            }

            result.add(0,currentlevel);
        }
        return result;
    }
}

public class BFS2 {
    public static void main(String[] args) {
        TreeNodes root = new TreeNodes(3);
        root.left=new TreeNodes(9);
        root.right=new TreeNodes(7);

        root.right.left=new TreeNodes(5);
        root.right.right=new TreeNodes(7);

        Solutions solution=new Solutions();
        List<List<Integer>> result=solution.levelOrderBottom(root);

        System.out.println("Bottom-up Level Order Traversal:");
        System.out.println(result);
    }
}
