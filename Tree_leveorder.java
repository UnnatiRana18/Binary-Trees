import java.util.*;
import java.util.concurrent.CountDownLatch;
public class Tree_leveorder{
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;

        }

    }

    static class BinaryTree{
        static int idx=-1;
        public static Node BuildTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
           
            Node newnode=new Node(nodes[idx]);
            newnode.left=BuildTree(nodes);
            newnode.right=BuildTree(nodes);

            return newnode;

        }

    }

    public static void levelorder(Node root){
        if(root==null){
            return;
        }
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node currNode = q.remove();
            if(currNode==null){
                System.out.println();

                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null);
                }
            }
            else{
                System.out.print(currNode.data);
                if(currNode.left!=null){
                    q.add(currNode.left);
                }
                if(currNode.right!=null){
                    q.add(currNode.right);
                }

            }
        }
    }
    public static int CountOfNodes(Node root){
            if(root==null){
                return 0;
            }

            int LST=CountOfNodes(root.left);
            int RST=CountOfNodes(root.right);

            return LST+RST+1;
        }

         public static int SumOfNodes(Node root){
            if(root==null){
                return 0;
            }

            int LSum=SumOfNodes(root.left);
            int RSum=SumOfNodes(root.right);

            return LSum+RSum+root.data;
        }

        public static int Height(Node root){
             if(root==null){
                return 0;
             }

             int LST_height=Height(root.left);
             int RST_height=Height(root.right);

             int MaxHeight=Math.max(LST_height,RST_height)+1;

             return MaxHeight;


        }


    public static void main(String args[]){
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};

        BinaryTree tree = new BinaryTree();
        Node root = tree.BuildTree(nodes);

        //System.out.println(root.data);
        // System.out.print(CountOfNodes(root));
        //System.err.println(SumOfNodes(root));

       
        System.out.print( Height(root));

    }
}