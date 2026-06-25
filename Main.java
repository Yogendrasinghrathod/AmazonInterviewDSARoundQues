import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

class Solution {

    private int diameter=-1;
    private List<Integer> pathList=new ArrayList<>();
    class Pair{
      int height;
      List<Integer> path;
      Pair(int height,List<Integer> path){
        this.height=height;
        this.path=path;
      }


    }
    private Pair dfs(TreeNode root) {
        if(root==null){
          return new Pair(0,new ArrayList<>());
        } 

        Pair left=dfs(root.left);
        Pair right=dfs(root.right);

        int currDiam=left.height+right.height;

        if(currDiam>diameter){
          List<Integer> ls=new ArrayList<>();
          List<Integer> temp = new ArrayList<>(left.path);
Collections.reverse(temp);
      
          ls.addAll(temp);
          ls.add(root.val);
          
          ls.addAll(right.path);
          pathList=ls;
          diameter=currDiam;
        }

        List<Integer> deepest=new ArrayList<>();
        deepest.add(root.val);
        if(left.height>=right.height){
          deepest.addAll(left.path);
          return new Pair(left.height+1,deepest);
        }
        else{
          deepest.addAll(right.path);
          return new Pair(right.height+1,deepest);
        }

    }

    public List<Integer> getDiameterPath(TreeNode root) {
        dfs(root);
        return pathList;
    }
}

public class Main {
    public static void main(String[] args) {

        /*
                1
               /
              2
             / \
            3   4
           /     \
          5       6
        */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.left.left.left = new TreeNode(5);
        root.left.right.right = new TreeNode(6);

        Solution sol = new Solution();

        List<Integer> diameter = sol.getDiameterPath(root);

        System.out.println("Diameter Path: " + diameter);
    }
}