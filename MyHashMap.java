/**
 * Nayan Patel
 * Course: Java II
 * Date: 4/09/2026
 *
 * Creating a HashMap which implements the put, get, containsKey, 
 * and remove to make the HashMap functional and using chaining with LinkedLists. 
 */

import java.util.Iterator;
import java.util.LinkedList;


/**
 * Represents a hash map data structure.
 *
 * @param <K> the type of keys maintained by this map
 * @param <V> the type of mapped values
 */
public class MyHashMap<K, V> {
    /**
     * Class to hold key value pairs.
     *
     * @param <K> the type of the key
     * @param <V> the type of the value
     */
    static class Entry<K, V> {
        K key;
        V value;

        /**
         * Creates a new entry with the given key value pair.
         *
         * @param key the key being stored
         * @param value the value paired with the key
         */
        Entry(K key, V value) {
            this.key   = key;
            this.value = value;
        }
    }

    private LinkedList<Entry<K, V>>[] table;
    private int size;
    private static final int DEFAULT_CAPACITY = 11;


    /**
     * Initializes an empty HashMap.
     */
    @SuppressWarnings("unchecked")
    public MyHashMap() {
        table = new LinkedList[DEFAULT_CAPACITY];
        size  = 0;
    }

    /**
     * Equation used to calculate the index for a given key.
     *
     * @param key the key to hash
     * @return the index in the table array
     */
    private int hash(K key) {
        // Keys must not be null
        return Math.abs(key.hashCode()) % table.length;
    }


    // The put method compares keys using .equals() instead of == because == 
    // compares memory locations. If we tried to compare two different objects, 
    // it would return false because they are in different memory locations and 
    // .equals() compares the objects themselves, which is what we need. 

    // Remove uses an iterator because you can not remove while in a for-each 
    // loop (you would get a concurrent modification exception), so an 
    // iterator is necessary to safely remove things from a LinkedList.
    
    /**
     * Relates the value and the key in the map
     * If the map contains a map for the key before, the old value is replaced.
     * 
     * @param key key with the specified value that should be with it
     * @param value value associated with the specified key
     * @return the previous value associated with key, or it's null if there was none
     */
    public V put(K key, V value) {
        if (key == null) {
            return null;
        }
        int index = hash(key);

        if (table[index] == null) {
            table[index] = new LinkedList<Entry<K, V>>();
        }

        for (Entry<K, V> entry : table[index]) {
            if (entry.key.equals(key)) {
                V oldValue = entry.value;
                entry.value = value;
                return oldValue;
            }
        }


        table[index].addFirst(new Entry<>(key, value));
        size++;
        return null; 
    }

    /**
     * Returns the value to which the specified key is mapped.
     *
     * @param key the key whose value is to be returned
     * @return the value to which the specified key is mapped, or is null
     */
    public V get(K key) {
        if (key == null) {
            return null;
        }
        int index = hash(key);

        if (table[index] == null) {
            return null;
        }

        for (Entry<K, V> entry : table[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null; 
    }

    /**
     * Returns true if this map contains the mapping for the specified key inputted.
     *
     * @param key the key in this map that is to be tested
     * @return true if this map contains a mapping for the specified key
     */
    public boolean containsKey(K key) {
        if (key == null) {
            return false;
        }
        int index = hash(key);

        for (Entry<K, V> entry : table[index]) {
            if (entry.key.equals(key)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Removes the mapping for the specified key from this map if present.
     *
     * @param key key whose mapping is to be removed from the map
     * @return the previous value associated with key, or null if there was none
     */
    public V remove(K key) {
        if (key == null) {
            return null;
        }
        int index = hash(key);

        if (table[index] == null) {
            return null;
        }

        Iterator<Entry<K,V>> it = table[index].iterator();
        while (it.hasNext()) {
            Entry<K, V> entry = it.next();
            if (entry.key.equals(key)) {
                V oldValue = entry.value;
                it.remove();
                size--;
                return oldValue;
            }
        }

        return null; 
    }
    /**
     * Returns the number of key value mappings in this map.
     *
     * @return the number of key value mappings in this map
     */
    public int size() {
        return size;
    }

    /**
     * Returns true if this map contains no key-value mappings.
     *
     * @return true if this map contains no key-value mappings
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Entry point for the program. Tests the MyHashMap functionality.
     *
     * @param args commandline args
     */    
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        // put -- basic insertions
        map.put("cat", 1);
        map.put("dog", 2);
        map.put("rat", 3);
        map.put("bat", 4);
        map.put("ant", 5);
        System.out.println("Size after 5 insertions: " + map.size());   // 5

        // get -- existing keys
        System.out.println("get(cat): " + map.get("cat"));              // 1
        System.out.println("get(bat): " + map.get("bat"));              // 4

        // get -- missing key
        System.out.println("get(owl): " + map.get("owl"));              // null

        // put -- duplicate key (update)
        map.put("cat", 99);
        System.out.println("get(cat) after update: " + map.get("cat")); // 99
        System.out.println("Size after update: " + map.size());         // 5

        // containsKey
        System.out.println("containsKey(dog): " + map.containsKey("dog")); // true
        System.out.println("containsKey(elk): " + map.containsKey("elk")); // false

        // remove -- existing key
        map.remove("dog");
        System.out.println("get(dog) after remove: " + map.get("dog")); // null
        System.out.println("Size after remove: " + map.size());         // 4

        // remove -- missing key
        map.remove("owl");
        System.out.println("Size after removing missing key: " + map.size()); // 4

        // null value -- a key can legitimately map to null
        map.put("fox", null);
        System.out.println("get(fox): " + map.get("fox"));              // null
        System.out.println("containsKey(fox): " + map.containsKey("fox")); // true
        System.out.println("Size with null value: " + map.size());      // 5

        // forced collision -- "AaAaAa" and "BBBaaa" have the same hashCode in Java
        MyHashMap<String, Integer> collisionMap = new MyHashMap<>();
        collisionMap.put("AaAaAa", 1);
        collisionMap.put("BBBaaa", 2);
        System.out.println("Collision get(AaAaAa): " + collisionMap.get("AaAaAa")); // 1
        System.out.println("Collision get(BBBaaa): " + collisionMap.get("BBBaaa")); // 2
        collisionMap.remove("AaAaAa");
        System.out.println("After remove, get(BBBaaa): " + collisionMap.get("BBBaaa")); // 2
        System.out.println("After remove, size: " + collisionMap.size()); // 1
    }
}
