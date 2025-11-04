import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String a = "";
        Scanner scanner = new Scanner(System.in);
        MyHash myHash = new MyHash();
        while (!Objects.equals(a, "/end")) {
            System.out.println("/get - вывести по указателю\n/getall - вывести все\n/put - Вставить");
            a = scanner.next();
            if (Objects.equals(a, "/get")) {
                System.out.println("Введите ключ без пробелов");
                a = scanner.next();
                System.out.println(myHash.get(a).getItem());
            }
            if (Objects.equals(a, "/getall")) {
                for (Node node : myHash.getNodes()) {
                    if (node != null) {
                        System.out.println("[" + node.getTag() + ", " + node.getItem() + ";");
                        if (node.getNext() != null) {
                            Node nextNode = node.getNext();
                            while (nextNode != null) {
                                System.out.println(" " + nextNode.getTag() + ", " + nextNode.getItem() + ";");
                                nextNode = nextNode.getNext();
                            }
                        }
                        System.out.print("]");
                    }
                }
            }
            if (Objects.equals(a, "/put")) {
                System.out.println("Введите ключ и значение, разделите их пробелом");
                scanner.nextLine();
                a = scanner.nextLine();
                myHash.put(a.split(" ")[0], a.split(" ")[1]);
            }
        }
        scanner.close();
    }
}
