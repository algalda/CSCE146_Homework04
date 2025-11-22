public class MyQueue <String> {
private String[] queue;
private int headIndex; //first element
private int tailIndex; //first null element
public static final int DEF_SIZE = 100;
public MyQueue() {
    headIndex = tailIndex = 0;
    queue = (String[])(new Object[DEF_SIZE]);
}
public MyQueue(int size) {
    headIndex = tailIndex = 0;
    if (size >= 1) {
        queue = (String[])(new Object[size]);

    }
}
public void enqueue(String data) {
    if (queue[headIndex] != null && headIndex == tailIndex) {
        return;
    }
    queue[tailIndex] = data;
    tailIndex = (tailIndex + 1)%queue.length;
}
public String dequeue() {
    String ret = queue[headIndex];
    if (headIndex == tailIndex) {
        
    }
    headIndex = (headIndex+1)%queue.length;
    return ret;
}
public String peek() {
    if (queue[headIndex] == null) {
        return null;
    }
    return queue[headIndex];
}
public void print() {
    System.out.println(queue[headIndex]);
    for(int i = (headIndex+1)%queue.length; i != tailIndex; i = (i+1)%queue.length) {
        System.out.println(queue[i]);
    }
}
public boolean isEmpty() {
    return headIndex == tailIndex && queue[headIndex] == null;
}
}