import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

class Node {
    String name;
    String course;
    int credit;
    double grade;
    double cgpa;
    Node next;

    Node(String name, String course, int credit, double grade, double cgpa) {
        this.name = name;
        this.course = course;
        this.credit = credit;
        this.grade = grade;
        this.cgpa = cgpa;
        this.next = null;
    }
}

public class LinkedList {
    private Node head;
    private int size;

    public void addFirst(String name, String course, int credit, double grade, double cgpa) {
        Node n = new Node(name, course, credit, grade, cgpa);
        n.next = head;
        head = n;
        size++;
    }

    public void addLast(String name, String course, int credit, double grade, double cgpa) {
        Node n = new Node(name, course, credit, grade, cgpa);
        if (head == null) {
            head = n;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = n;
        }
        size++;
    }

    public void insertAt(int index, String name, String course, int credit, double grade, double cgpa) {
        if (index < 0 || index > size) {
            System.out.println("Invalid index " + index + ". Valid range is 0 to " + size);
            return;
        }
        if (index == 0) {
            addFirst(name, course, credit, grade, cgpa);
            return;
        }
        Node previous = head;
        for (int i = 0; i < index - 1; i++) {
            previous = previous.next;
        }
        Node n = new Node(name, course, credit, grade, cgpa);
        n.next = previous.next;
        previous.next = n;
        size++;
    }

    public void deleteFirst() {
        if (head == null) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }
        head = head.next;
        size--;
    }

    public void deleteLast() {
        if (head == null) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }
        if (head.next == null) {
            head = null;
        } else {
            Node current = head;
            while (current.next.next != null) {
                current = current.next;
            }
            current.next = null;
        }
        size--;
    }

    public void deleteAt(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid index " + index + ". Nothing deleted.");
            return;
        }
        if (index == 0) {
            deleteFirst();
            return;
        }
        Node previous = head;
        for (int i = 0; i < index - 1; i++) {
            previous = previous.next;
        }
        previous.next = previous.next.next;
        size--;
    }

    public int search(String name) {
        Node current = head;
        int index = 0;
        while (current != null) {
            if (current.name.equalsIgnoreCase(name)) {
                return index;
            }
            current = current.next;
            index++;
        }
        System.out.println(name + " was not found.");
        return -1;
    }

    public void display() {
        if (head == null) {
            System.out.println("(empty list)");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.name + " - CGPA: " + current.cgpa);
            current = current.next;
        }
    }

    public int getSize() {
        return size;
    }

    // ---------- File reading ----------

    static ArrayList<String[]> readFile(String fileName) {
        ArrayList<String[]> rows = new ArrayList<String[]>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            reader.readLine(); // skip the header line
            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split(",");
                try {
                    if (parts.length == 5) {
                        Integer.parseInt(parts[2].trim());
                        Double.parseDouble(parts[3].trim());
                        Double.parseDouble(parts[4].trim());
                        rows.add(parts);
                    } else {
                        System.out.println("Skipped bad row: " + line);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skipped bad row: " + line);
                }
                line = reader.readLine();
            }
            reader.close();
            System.out.println("Loaded " + rows.size() + " students from " + fileName);
        } catch (Exception e) {
            System.out.println("Could not read " + fileName + ": " + e.getMessage());
        }
        return rows;
    }

    // ---------- Small helpers: add one CSV row to the list ----------

    static void first(LinkedList list, String[] r) {
        list.addFirst(r[0].trim(), r[1].trim(), Integer.parseInt(r[2].trim()),
                Double.parseDouble(r[3].trim()), Double.parseDouble(r[4].trim()));
    }

    static void last(LinkedList list, String[] r) {
        list.addLast(r[0].trim(), r[1].trim(), Integer.parseInt(r[2].trim()),
                Double.parseDouble(r[3].trim()), Double.parseDouble(r[4].trim()));
    }

    static void at(LinkedList list, int index, String[] r) {
        list.insertAt(index, r[0].trim(), r[1].trim(), Integer.parseInt(r[2].trim()),
                Double.parseDouble(r[3].trim()), Double.parseDouble(r[4].trim()));
    }

    // ---------- Test cases ----------

    static void testCase1(ArrayList<String[]> d) {
        System.out.println("\n=== TEST CASE 1: NORMAL OPERATIONS ===");
        LinkedList list = new LinkedList();

        first(list, d.get(0));
        last(list, d.get(1));
        last(list, d.get(2));
        System.out.println("After addFirst and addLast:");
        list.display();

        at(list, 0, d.get(3));
        at(list, 2, d.get(4));
        at(list, list.getSize(), d.get(5));
        System.out.println("After insertAt (start, middle, end):");
        list.display();

        System.out.println("Search result: " + list.search(d.get(1)[0].trim()));

        list.deleteFirst();
        System.out.println("After deleteFirst:");
        list.display();

        list.deleteLast();
        System.out.println("After deleteLast:");
        list.display();

        list.deleteAt(1);
        System.out.println("After deleteAt(1):");
        list.display();
        System.out.println("Size: " + list.getSize());
    }

    static void testCase2(ArrayList<String[]> d) {
        System.out.println("\n=== TEST CASE 2: EDGE CASES ===");
        LinkedList list = new LinkedList();

        System.out.println("Delete from empty list:");
        list.deleteFirst();
        list.deleteLast();
        list.deleteAt(0);

        System.out.println("Search in empty list:");
        list.search("Nobody");

        System.out.println("Insert at invalid index:");
        at(list, 5, d.get(0));

        System.out.println("Single node list:");
        last(list, d.get(0));
        list.display();
        list.deleteLast();
        list.display();
        System.out.println("Size: " + list.getSize());

        System.out.println("Search for a student that does not exist:");
        last(list, d.get(0));
        list.search("Student Who Does Not Exist");
    }

    static void bobBrown(ArrayList<String[]> d) {
        System.out.println("\n=== BOB BROWN EXAMPLE ===");
        String[] bob = null;
        for (String[] row : d) {
            if (row[0].trim().equalsIgnoreCase("Bob Brown")) {
                bob = row;
            }
        }
        if (bob == null) {
            System.out.println("Bob Brown is not in students.csv.");
            return;
        }

        LinkedList list = new LinkedList();
        last(list, d.get(0));
        last(list, d.get(1));
        last(list, d.get(2));
        System.out.println("Before:");
        list.display();

        at(list, 1, bob);
        System.out.println("After inserting Bob Brown at index 1:");
        list.display();

        list.deleteFirst();
        System.out.println("After deleting the first student:");
        list.display();
    }

    static void testCase3(ArrayList<String[]> d) {
        System.out.println("\n=== TEST CASE 3: PERFORMANCE ===");
        LinkedList list = new LinkedList();
        for (String[] row : d) {
            last(list, row);
        }

        String[] r = d.get(0);
        String name = r[0].trim();
        String course = r[1].trim();
        int credit = Integer.parseInt(r[2].trim());
        double grade = Double.parseDouble(r[3].trim());
        double cgpa = Double.parseDouble(r[4].trim());

        int before = list.getSize();
        long start = System.nanoTime();
        list.addLast(name, course, credit, grade, cgpa);
        long time = System.nanoTime() - start;
        System.out.println("addLast: size before " + before + ", " + time + " ns, size after " + list.getSize());

        before = list.getSize();
        start = System.nanoTime();
        list.insertAt(before / 2, name, course, credit, grade, cgpa);
        time = System.nanoTime() - start;
        System.out.println("insertAt(middle): size before " + before + ", " + time + " ns, size after " + list.getSize());

        before = list.getSize();
        start = System.nanoTime();
        list.deleteFirst();
        time = System.nanoTime() - start;
        System.out.println("deleteFirst: size before " + before + ", " + time + " ns, size after " + list.getSize());

        before = list.getSize();
        start = System.nanoTime();
        list.deleteLast();
        time = System.nanoTime() - start;
        System.out.println("deleteLast: size before " + before + ", " + time + " ns, size after " + list.getSize());

        String lastName = d.get(d.size() - 1)[0].trim();
        before = list.getSize();
        start = System.nanoTime();
        int index = list.search(lastName);
        time = System.nanoTime() - start;
        System.out.println("search(last student): size before " + before + ", " + time + " ns, index " + index);
    }

    public static void main(String[] args) {
        ArrayList<String[]> data = readFile("students.csv");
        if (data.size() < 6) {
            System.out.println("Need at least 6 valid students in students.csv.");
            return;
        }
        testCase1(data);
        testCase2(data);
        bobBrown(data);
        testCase3(data);
    }
}