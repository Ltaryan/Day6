
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.ArrayDeque;
import java.util.HashMap;

class Employee {

    String name;

    int id;

    Employee(String name, int id) {

        this.name = name;

        this.id = id;

    }

    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof Employee)) return false;

        Employee e = (Employee) o;

        return id == e.id && name.equals(e.name);

    }

    public int hashCode() {

        return id * 31 + name.hashCode();

    }

}

public class Main {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Aryan");

        students.add("Adviya");

        students.add("Akshat");


        LinkedList<String> tasks = new LinkedList<>();

        tasks.add("Write report");

        tasks.add("Email client");

        tasks.addFirst("Attend meeting");

        System.out.println(tasks);


        HashSet<String> countries = new HashSet<>();

        countries.add("India");

        countries.add("Japan");

        countries.add("India"); // duplicate ignored

        System.out.println(countries);


        HashSet<Employee> employees = new HashSet<>();

        employees.add(new Employee("Aryan", 101));

        employees.add(new Employee("Aryan", 101));


        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(30);

        pq.add(10);

        pq.add(20);

        while(!pq.isEmpty()) {

            System.out.println(pq.poll());

            ArrayDeque<String> dq = new ArrayDeque<>();

            dq.add("First");

            dq.addLast("Second");

            dq.addFirst("Zero");

            System.out.println(dq);

        }

        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Aryan");

        map.put(102, "Adviya");

        map.put(103, "Akshat");

        System.out.println(map.get(102));

        System.out.println(employees.size());


        System.out.println(students);

        System.out.println(students.get(1));

    }

}
