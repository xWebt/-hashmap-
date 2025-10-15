public class Demo {
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        // 插入
        map.put("apple", 3);
        map.put("banana", 5);
        map.put("orange", 2);
        map.put("banana", 6); // 覆盖旧值

        // 查询
        System.out.println("banana => " + map.get("banana"));
        System.out.println("size => " + map.size());

        // 遍历
        for (MyHashMap.Entry<String, Integer> e : map) {
            System.out.println(e.key + "=" + e.value);
        }

        // 删除
        System.out.println("remove apple => " + map.remove("apple"));
        System.out.println("contains apple => " + map.containsKey("apple"));
        System.out.println("size => " + map.size());
    }
}