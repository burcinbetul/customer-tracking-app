public class Node {
    int id;
    String name;
    int phoneNo;
    String product;
    Node prev;
    Node next;

    public Node(int id,int phoneNo,String name,String product){
        this.id = id;
        this.phoneNo = phoneNo;
        this.name = name;
        this.product = product;
        next = null;
        prev = null;
    }

}
