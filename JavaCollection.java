import java.util.*;
public class JavaCollections
{
public static void main(String args[])
{
List<String> list = new ArrayList<>();
list.add("Apple");
list.add("Banana");
list.add("Cherry");
list.add("Fig");
System.out.println("List:"+list);

Map<String,Integer> map = new HashMap<>();
map.put("Apple",10);
map.put("Banana",20);
map.put("Berry",30);
System.out.println("Map:"+map);

Set<String> set = new HashSet<>();
set.add("Apple");
set.add("Banana");
set.add("Cherry");
System.out.println("Set:"+set);

Queue <String> queue = new LinkedList<>();
queue.add("Apple");
queue.add("Banana");
queue.add("Cherry");
System.out.println("Dequeued:"+queue.poll());

Iterator<String> iterator = list.iterator();
while(iterator.hasNext())
{
System.out.println("Iterator:"+iterator.next());
		}
	}
}