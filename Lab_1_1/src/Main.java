
public class Main {
    public static void main(String[] args) {


//        IntArrayList intArrayList= new IntArrayList(10);
//
//        intArrayList.add(1);
//        intArrayList.add(2);
//        intArrayList.add(3);
//        intArrayList.add(4);
//        intArrayList.add(5);
//        intArrayList.add(6);
//        System.out.println("After adding:");
//        intArrayList.print();
//        intArrayList.remove(2);
//        System.out.println("\nAfter removing:");
//        intArrayList.print();

        DoubleLinkedList list = new DoubleLinkedList();
        list.add("0");
        list.add("2");
        list.add("3");
        list.add("4");
        System.out.println("After adding:");
        list.print();
        list.remove(3);
        System.out.println("\nAfter removing:");
        list.print();
    }
}