import java.util.*;

public class Collection{
    // ARRAYLIST
    // static void ArrayListExamples(){
    //     ArrayList<Integer> l = new ArrayList<>();
        // l.add(1);
        // l.add(2);
        // l.add(3);
        // System.out.println(l);
        // System.out.println(l.get(1));
        // l.set(1,10);
        // System.out.println(l);
        // System.out.println(l.contains(10));
    // }
    // static void LinkedListExamples(){
    //     LinkedList<Integer> l = new LinkedList<>();
    //     l.add(1);
    //     l.add(2);
    //     l.add(3);
    //     System.out.println(l);
    //     System.out.println(l.get(1));
    //     l.set(1,10);
    //     System.out.println(l);
    //     System.out.println(l.contains(10));
    // }
// STACK 
    // static void StackExamples(){
    //     Stack<Integer> s = new Stack<>();
    //     s.push(1);
    //     s.push(2);
    //     System.out.println(s.peek());
    //     System.out.println(s.pop());
    //     System.out.println(s.peek());
    //     System.out.println(s.search(1));
    //     System.out.println(s.size());
    //     System.out.println(s.empty());
    // }
    // Priorityqueue
    // static void PriorityQueueExamples(){
    //     PriorityQueue<Integer> pq = new PriorityQueue<>();
    //     pq.add(10);
    //     pq.add(5);
    //     pq.add(8);
    //     System.out.println(pq.peek());
    //     System.out.println(pq);
    //     System.out.println(pq.poll()); // delete an element
    //     System.out.println(pq);
    //     System.out.println(pq.peek());
    // }
    // DEQUEUE
    // static void DequeueExamples(){
    //     Deque<Integer> dq = new ArrayDeque<>();
    //     dq.addFirst(1);
    //     dq.addLast(2);
    //     dq.addFirst(3);
    //     dq.addLast(4);
    //     System.out.println(dq);
    //     System.out.println(dq.getFirst());
    //     System.out.println(dq.getLast());
    //     dq.removeFirst();
    //     dq.removeLast();
    //     System.out.println(dq);
    // }
    // SET
    // 
    // HASHMAP
    static void HashMapExamples(){
        Map<Integer, String> mp = new HashMap<>();
        mp.put(1,"java");
        mp.put(2,"python");
        mp.put(3,"cpp");
        System.out.println(mp);
        System.out.println(mp.get(1));
        mp.remove(1);
        System.out.println(mp);
        System.out.println(mp.containsValue("java"));
        mp.size();
        System.out.println(mp);
        for(int key: mp.keySet()){
            System.out.println(key);
        }
        for(String values:mp.values()){
            System.out.println(values);
        }
        
    }
    public static void main(String[] args){
        // ArrayListExamples();
        // StackExamples();
        // PriorityQueueExamples();
        // DequeueExamples();
        // SetExamples();
        HashMapExamples();
    }
}   