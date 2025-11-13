import java.util.LinkedList;

class MyQueue<T> {

    private LinkedList<T> list;

    public MyQueue() {
        list = new LinkedList<>();
    }

    public void enqueue(T item) {
        list.addLast(item);
    }

    public T dequeue() {
        if (list.isEmpty()) return null;
        return list.removeFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }
}

public class QueueExample {
    public static void main(String[] args) {

        MyQueue<Integer> intQueue = new MyQueue<>();
        intQueue.enqueue(10);
        intQueue.enqueue(20);
        intQueue.enqueue(30);

        System.out.println(intQueue.dequeue()); // 10
        System.out.println(intQueue.dequeue()); // 20

        MyQueue<Person> personQueue = new MyQueue<>();
        personQueue.enqueue(new Person("Alice", 20));
        personQueue.enqueue(new Person("Bob", 25));

        System.out.println(personQueue.dequeue());
    }
}

//------------------------------------------------------
// 以下內容不能修改！！
//------------------------------------------------------
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
//------------------------------------------------------
