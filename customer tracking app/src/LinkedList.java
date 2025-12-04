public class LinkedList {
    Node head;
    Node tail;

    public LinkedList(){
        head = null;
        tail = null;
    }
    public void add(int id,int phoneNo,String name,String product){
        Node customer = new Node(id,phoneNo,name,product);
        customer.next = null;
        customer.prev = null;
        if(head == null){
            head = customer;
            tail = customer;
        }
        else{
            tail.next = customer;
            customer.prev = tail;
            tail = customer;
        }
    }
    public void remove(int id){
        if(head == null){
            System.out.println("NO customer to delete on the list");
        }
        Node temp = head;
        while (temp != null && temp.id != id){
            temp = temp.next;
        }
        if(temp == null){
            System.out.println("Customer with id " + id + " not found");
        }
        if(temp == head){
            head = head.next;
            if(head != null){
                head.prev = null;
            }
            else{
                tail = null;
            }
        }
        else if(temp == tail){
            tail = tail.prev;
            tail.next = null;
        }
        else{
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
    }
    public void update(int id,String product){
        if(head == null){
            System.out.println("NO customer on the list");
        }
        Node temp = head;
        while (temp != null && temp.id != id){
            temp = temp.next;
        }
        if(temp == null){
            System.out.println("Customer with id " + id + " not found");
        }
        temp.product = product;
        System.out.println("Customer with id " + id + " updated. New product: " + product);
    }




    public void print(){
        Node temp = head;
        while (temp != null){
            System.out.println(temp.id +" "+ temp.name +" "+ temp.phoneNo +" "+ temp.product);
            temp = temp.next;
        }
    }



}
