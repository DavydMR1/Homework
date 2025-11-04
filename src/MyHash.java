import java.util.Arrays;
import java.util.Objects;

public class MyHash {
    private int size = 4;
    private Node[] nodes = new Node[(int) Math.pow(2, size)];

    public Node[] getNodes() {
        return nodes;
    }

    public Node get(String tag) {
        Node link = nodes[(int) (tag.hashCode() / Math.pow(2, 31 - size))];
        if (link != null) {
            if (Objects.equals(link.getTag(), tag)) {
                return link;
            } else {
                return lookForNode(link.getNext(), tag);
            }
        }
        else return null;
    }

    private Node lookForNode(Node node, String tag) {
        if (Objects.equals(node.getTag(), tag)) {
            return node;
        }
        else if (node.getNext() != null){
            lookForNode(node.getNext(), tag);
        }
        return null;
    }

    public void put(String tag, String item) {
        if (Arrays.stream(nodes).filter(Objects::isNull).count() < Math.pow(2, size) * 0.75) {
            if (resize()) {
                putItem(tag, item);
            }
        }
        else {
            putItem(tag, item);
        }
    }

    private void putItem(String tag, String item) {
        Node link = nodes[(int) (tag.hashCode() / Math.pow(2, 31 - size))];
        if (link == null) {
            nodes[(int) (tag.hashCode() / Math.pow(2, 31 - size))] = new Node(tag, item, null);
        }
        else {
            if (link.getTag().hashCode() > tag.hashCode()) {
                nodes[(int) (tag.hashCode() / Math.pow(2, 31 - size))] = new Node(tag, item, link);
            }
            else {
                setOrder(link, new Node(tag, item, null));
            }
        }
    }

    private void setOrder(Node node, Node newNode) {
        if (node.getNext() == null) {
            node.setNext(newNode);
        }
        else {
            if (node.getNext().getTag().hashCode() > newNode.getTag().hashCode()) {
                newNode.setNext(node.getNext());
                node.setNext(newNode);
            }
            else {
                setOrder(node.getNext(), newNode);
            }
        }
    }

    public int getSize() {
        return nodes.length;
    }

    private boolean resize() {
        if (size != 31) {
            size++;
            Node[] temp = nodes;
            nodes = new Node[(int) Math.pow(2, size)];
            for (Node node : temp) {
                put(node.getTag(), node.getItem());
                if (node.getNext() != null) {
                    Node nextNode = node.getNext();
                    while (nextNode.getNext() != null) {
                        put(nextNode.getTag(), nextNode.getItem());
                        nextNode = nextNode.getNext();
                    }
                }
            }
            return true;
        }
        else {
            System.out.println("Массив слишком жирный");
            return false;
        }
    }
}
