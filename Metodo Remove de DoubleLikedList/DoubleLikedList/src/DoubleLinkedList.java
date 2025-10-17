public class DoubleLinkedList {
    Node head;   
    
    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node current = head;
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode;
        newNode.prew = current;
    }
    public void printForward(){
        if(head == null){
            System.out.println("La lista esta vacia");
            return;
        }
        Node current = head;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("null");
    }
    public void printBackward(){
        if(head == null){
            System.out.println("La lista esta vacia");
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        while (current != null) {
            System.out.println(current.data);
            current = current.prew;
        }
    }
    public void remove(int value) {
        if (head == null) {
            System.out.println("La lista esta vacia");
            return;
        }
        Node current = head;
        while (current != null && current.data != value) {
            current = current.next;
        }
        if (current == null) {
            System.out.println("El valor no se encontro ningun valor en la lista");
            return;
        }
        if (current == head) {
            head = current.next;
            if (head != null) {
                head.prew = null;
            }
            return;
        }
        if (current.prew != null) {
            current.prew.next = current.next;
        }
        if (current.next != null) {
            current.next.prew = current.prew;
        }
    }
}