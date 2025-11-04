public class Node {
    //Если отредактированный hashcode одинаковый, то в массив идет вариант с
    //наименьшим значением hashcode, а остальные привязываются по возрастанию
    private Node next = null;
    private final String tag;
    private String item;
    public Node(String tag, String item, Node next) {
        this.tag = tag;
        this.item = item;
        this.next = next;
    }

    public String getTag() {
        return tag;
    }

    public String getItem() {
        return item;
    }

    public Node getNext() {
        return next;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}
