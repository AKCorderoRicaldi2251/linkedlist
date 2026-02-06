public class LinkedList {
    private Node head;
    private Node tail;
    private int size;

    public LinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public boolean isEmpty() {
        return head == null; // true is list is empty
    }

    /**
     * Adds a new node to the lined list
     *
     * @param data - the String we are adding
     */
    public void add(String data) {
        Node node = new Node(data);// Make a new node object
        if (isEmpty()) { // if the list is empty this is the first item
            head = node;
            tail = node;
        } else { // otherwise add it to the tail
            tail.setNext(node); // What was the tail is now pointing to the new item
            tail = node; // the new item is now the tail
        }
    }

    public void print() {
        Node next = head;
        while (next != null) {
            System.out.println(next.getData());
            next = next.getNext();
        }
    }

    public String search(String item) {
        Node next = head;
        String itemFound = "";
        while (next != null) {
            if (next.getData().equals(item)) {
                itemFound = item;
            }
            next = next.getNext();
        }
        return itemFound;
    }
    public void remove(String item) {
        if (head == null) return;

        if (head.getData().equals(item)) {
            head = head.getNext();
            size--;
            if (head == null) {
                tail = null;
            }
            return;
        }

        Node current = head;
        Node previous = null;

        while (current != null && !current.getData().equals(item)) {
            previous = current;
            current = current.getNext();
        }

        if (current == null) return; // Not found

        previous.setNext(current.getNext());

        if (current == tail) {
            tail = previous;
        }

        size--;
    }

    public boolean replace(String oldItem, String newItem) {
        Node current = head;

        while (current != null) {
            if (current.getData().equals(oldItem)) {
                current.setData(newItem);
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    public void delete(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Error: Index out of bounds");
            return;
        }

        if (index == 0) {
            head = head.getNext();
            size--;
            if (head == null) {
                tail = null;
            }
            return;
        }

        Node previous = head;
        for (int i = 0; i < index - 1; i++) {
            previous = previous.getNext();
        }

        Node toRemove = previous.getNext();


        previous.setNext(toRemove.getNext());

        if (toRemove == tail) {
            tail = previous;
        }

        size--;
    }

    public void addAtHead(String data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head = newNode;
        }
        size++;
    }
}


