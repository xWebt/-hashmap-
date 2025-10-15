import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * 一个简单的 HashMap 实现，支持：插入 put、查询 get、删除 remove、遍历 iterator。
 * 说明：
 * - 使用单向链表解决哈希冲突
 * - 简单负载因子扩容
 * - 迭代器遍历所有 key-value 对
 */

public class MyHashMap<K, V> implements Iterable<MyHashMap.Entry<K, V>> {

    public static class Entry<K, V> {
        public final K key;
        public V value;
        Entry<K, V> next;

        public Entry(K key, V value, Entry<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_FACTOR = 0.75f;

    private Entry<K, V>[] bkt;

    private int size;
    private int thr;

    private final float lFact;

    @SuppressWarnings("unchecked")
    public MyHashMap(int intiCapacity, float lFact) {
        if (intiCapacity <= 0) {
            throw new IllegalArgumentException("initialCapacity must be > 0");
        }
        if (lFact <= 0 || Float.isNaN(lFact)) {
            throw new IllegalArgumentException("loadFactor must be > 0");
        }
        int capacity = 1;
        while (intiCapacity > capacity)
            capacity <<= 1;
        this.bkt = (Entry<K, V>[]) new Entry[capacity];
        this.lFact = lFact;
        this.thr = (int) (capacity * lFact);
        this.size = 0;
    }

    public MyHashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_FACTOR);
    }

    public int size() {
        return size;
    }
     
    public boolean isEmpty() {
        return size == 0;
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    
    public V get(K key) {
        int index = indexFor(hash(key));
        Entry<K, V> node = bkt[index];
        while (node != null) {
            if (Objects.equals(key, node.key))
                return node.value;
            node = node.next;
        }
        return null;
    }
    
    public V put(K key, V val) {
        if (size + 1 > thr) {
            resize(bkt.length << 1);
        }
        return putVal(key, val, bkt);
    }

    private V putVal(K key, V val, Entry<K, V>[] table) {
        int index = indexFor(hash(key), table.length);
        Entry<K, V> head = table[index];
        Entry<K, V> node = head;

        while (node != null) {
            if (Objects.equals(key, node.key)) {
                V old = node.value;
                node.value = val;
                return old;
            }
            node = node.next;
        }
        table[index] = new Entry<>(key, val, head);
        size++;
        return null;

    }
    
    public V remove(K key) {
        int index = indexFor(hash(key));
        Entry<K, V> prev = null;
        Entry<K, V> node = bkt[index];

        while (node != null) {
            if (Objects.equals(key, node.key)) {
                if (prev == null) {
                    bkt[index] = node.next;
                } else {
                    prev.next = node.next;
                }
                size--;
                return node.value;
            }
            prev = node;
            node = node.next;
        }
        return null;

    }

    private int hash(Object key) {
        int h = (key == null) ? 0 : key.hashCode();
        // 扰动，降低碰撞
        h ^= (h >>> 16);
        return h;
    }

    private int indexFor(int hash) {
        return indexFor(hash, bkt.length);
    }

    private int indexFor(int hash, int length) {
        return hash & (length - 1);
    }

    @SuppressWarnings("unchecked")
    private void resize(int newCapacity) {
        Entry<K, V>[] oldTable = this.bkt;
        Entry<K, V>[] newTable = (Entry<K, V>[]) new Entry[newCapacity];
        int oldSize = size;
        size = 0; 
        for (Entry<K, V> head : oldTable) {
            Entry<K, V> node = head;
            while (node != null) {
                putVal(node.key, node.value, newTable);
                node = node.next;
            }
        }
        this.bkt = newTable;
        this.thr = (int) (newCapacity * lFact);
        if (size != oldSize) {
            size = oldSize;
        }
    }
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new MapIterator();
    }

    public class MapIterator implements Iterator<Entry<K, V>> {
        private int entryIndex = 0;
        private Entry<K, V> current = null;

        private void moveToNext() {
            while ((current == null) && entryIndex < bkt.length) {
                current = bkt[entryIndex++];
            }
        }

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public Entry<K, V> next() {
            if(current == null)
            {
                throw new NoSuchElementException();
            }
            Entry<K, V> result = current;
            current = current.next;
            if (current == null) {
                moveToNext();
            }
            return result;
        }

    
        
    }
}