public class DoubleLinkedList {
    private class Node {
        String data;
        Node next;
        Node prev;
        public Node(String data) {
            this.data = data;
        }
    }
    private Node head;
    private Node tail;

    private void validateValue(String value) {
        String pattern = "^-?\\d+$";
        if(!value.matches(pattern)) {
            throw new NumberFormatException();
        }
    }
    public void add(String data) {
        validateValue(data);
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        }
        else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    public void addFirst(String data) {
        validateValue(data);
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        }
        else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }
    public void addByIndex(int index, String data) {
        validateValue(data);
        Node newNode = new Node(data);
        if (index == 0) {
            addFirst(data);
            return;
        }
        Node currentNode = head;
        for (int i = 0; i < index - 1; i++) {
            currentNode = currentNode.next;
        }
        if (currentNode.next == null) {
            add(data);
            return;
        }
        newNode.next = currentNode.next;
        newNode.prev = currentNode;
        currentNode.next = newNode;
        newNode.next.prev = newNode;
    }
    public String remove(int index) {
        Node currentNode = head;
        if (index == 0) {
            String result = head.data;
            head = head.next;
            return result;
        }
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.next;
        }
        String result = currentNode.data;
        if (currentNode.next == null) {
            tail.prev.next = null;
            tail = tail.prev;
            return result;
        }
        currentNode.prev.next = currentNode.next;
        currentNode.next.prev = currentNode.prev;
        return result;
    }
    public void  print(){
        Node currentNode = head;
        while (currentNode != null) {
            System.out.println(currentNode.data);
            currentNode = currentNode.next;
        }
    }
}
