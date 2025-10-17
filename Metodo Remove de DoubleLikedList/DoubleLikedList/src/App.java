public class App {
    public static void main(String[] args) throws Exception {

        DoubleLinkedList doubleList = new DoubleLinkedList();
        
        doubleList.printForward();
        doubleList.add(1);
        doubleList.add(2);
        doubleList.add(3);
        doubleList.add(5);
        doubleList.add(6);
        doubleList.printForward();

        System.out.println("-------------------------------");
        doubleList.printBackward();

        System.out.println("-------------------------------");
        doubleList.remove(7);
        doubleList.printForward();

        System.out.println("-------------------------------");
        doubleList.printBackward();
    }
}
