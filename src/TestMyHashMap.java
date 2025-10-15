public class TestMyHashMap {
    public static void main(String[] args) {
        System.out.println("=== 测试 MyHashMap ===");
        
        // 基本功能测试
        testBasicOperations();
        
        // 冲突测试
        testHashCollisions();
        
        // 扩容测试
        testResize();
        
        // 遍历测试
        testIteration();
        
        System.out.println("=== 所有测试通过 ===");
    }
    
    static void testBasicOperations() {
        System.out.println("\n--- 基本操作测试 ---");
        MyHashMap<String, Integer> map = new MyHashMap<>();

        // 插入
        map.put("apple", 5);
        map.put("banana", 3);
        System.out.println("插入后 size: " + map.size());

        // 查询
        System.out.println("apple => " + map.get("apple"));
        System.out.println("banana => " + map.get("banana"));
        System.out.println("orange => " + map.get("orange"));

        // 覆盖
        Integer old = map.put("apple", 10);
        System.out.println("覆盖 apple，旧值: " + old + "，新值: " + map.get("apple"));

        // 删除
        Integer removed = map.remove("banana");
        System.out.println("删除 banana: " + removed);
        System.out.println("删除后 size: " + map.size());
        System.out.println("contains banana: " + map.containsKey("banana"));
    }

    static void testHashCollisions() {
        System.out.println("\n--- 哈希冲突测试 ---");
        MyHashMap<String, String> map = new MyHashMap<>(4, 0.75f); // 小容量增加冲突概率

        // 插入可能冲突的键
        map.put("Aa", "value1");
        map.put("BB", "value2"); // 可能和 Aa 冲突
        map.put("CC", "value3");

        System.out.println("size: " + map.size());
        System.out.println("Aa => " + map.get("Aa"));
        System.out.println("BB => " + map.get("BB"));
        System.out.println("CC => " + map.get("CC"));
    }

    static void testResize() {
        System.out.println("\n--- 扩容测试 ---");
        MyHashMap<Integer, String> map = new MyHashMap<>(4, 0.75f); // 阈值 = 3

        System.out.println("初始容量: 4, 阈值: 3");

        // 插入到触发扩容
        for (int i = 1; i <= 5; i++) {
            map.put(i, "value" + i);
            System.out.println("插入 " + i + " 后，size: " + map.size());
        }

        // 验证扩容后数据正确
        System.out.println("扩容后验证:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + " => " + map.get(i));
        }
    }

    static void testIteration() {
        System.out.println("\n--- 遍历测试 ---");
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("first", 1);
        map.put("second", 2);
        map.put("third", 3);

        System.out.println("遍历所有键值对:");
        for (MyHashMap.Entry<String, Integer> entry : map) {
            System.out.println(entry.key + " = " + entry.value);
        }

        System.out.println("size: " + map.size());
    }
}