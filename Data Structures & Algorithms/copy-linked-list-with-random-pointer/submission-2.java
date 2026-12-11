/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {

    public HashMap<Node, Node> map = new HashMap<>();

    public Node copyRandomList(Node head) {

        return dfs(head);
    }

    private Node dfs(Node node){
        if(node == null){
            return null;
        }

        if(map.containsKey(node)){
            return map.get(node);
        }
        
        Node newNode = new Node(node.val);
        map.put(node, newNode);

        newNode.next = dfs(node.next);
        newNode.random =map.get(node.random);

        return newNode;
    }

}
