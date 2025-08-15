/**
 * Chris Peña 03/31/23
 * Project #5 MyHashMap
 * This Java file involves the implementation of a generic map using a hashtable! This hashtable
 * will support constant time "puts" and "gets" along with other methods which will be required in
 * this project! This hash map will use chaining to handle collision along with only having 8 slots!
 */
import java.util.*;
import java.util.LinkedList;

public class MyHashMap<K,V> extends java.lang.Object {
    private HashTable<K,V> hashTable;

    /**
     * This function will construct an empty HashMap with a default initial capacity of
     * 8!
     */
    public MyHashMap()
    {
        hashTable = new HashTable<>();
    }

    /**
     * This function will return true if this map contains a mapping for the specified key!
     * @param key -- the key in which will be checked to see if in the map!
     * @return -- will return true if in the map and false otherwise!
     */
    public boolean containsKey(K key)
    {
        return hashTable.containsKey(key);
    }


    /**
     * This function will return true if this map contains a mapping for the specified value!
     * @param val -- the value in which will be checked to see if in the map!
     * @return -- will return true if in the map and false otherwise!
     */
    public boolean containsValue(V val)
    {
        return hashTable.containsValue(val);
    }


    /**
     * This function will remove all the mappings from the map!
     */
    public void clear()
    {
        hashTable.clear();
    }


    /**
     * This function will return the value to which the specified key is mapped or null if
     * the map contains no mapping for that key!
     * @param key -- key which will check for a value to be returned.
     * @return -- will return a value to which the specific key is mapped.
     */
    public V get(K key)
    {
        return hashTable.get(key);
    }


    /**
     * Will return true if map contains no key-value mappings and false otherwise.
     * @return will return true if map empty and false otherwise.
     */
    public boolean isEmpty()
    {
        return hashTable.isEmpty();
    }


    /**
     * Will associate the specified value with the specified key in this map!
     * @param key -- key with the specified value is to be associated.
     * @param val -- value to be associated with the specifide key.
     * @return -- will return the previous value associated with the key or null if there was no mapping.
     */
    public V put(K key, V val)
    {
        return hashTable.put(key, val);
    }


    /**
     * Will remove the mapping for the specified key from this map if present.
     * @param key -- mapping of key which will be removed.
     * @return -- will return the previous value associated with this key or null if there is no mapping
     * for the key.
     */
    public V remove(K key)
    {
        return hashTable.remove(key);
    }


    /**
     * Will return a set view of the keys in the map!
     * @return -- a set view of the keys.
     */
    public java.util.Set<K> keySet(){
        return hashTable.keySet();
    }


    /**
     * Will return the number of key-value mappings in this map.
     * @return -- the number of key-value mappings in the map!
     */
    public int size(){
        return hashTable.size();
    }


    /**
     * Outputs how many conflicts occur at each bucket and list the keys in that bucket.
     */
    public void printTable(){
        hashTable.printTable();
    }

}

class HashTable<K,V> {
    final static int numSlots = 8; // required size for map
    private int numofentries = 0; // this will increment the amount of key-value pairs in the map
    ArrayList<LinkedList<Node<K, V>>> hashTable = new ArrayList<>(numSlots);


    /**
     * The node which will be used in the Hashtable
     * @param <K> -- The key object
     * @param <V> -- The value object
     */
    private class Node<K,V> {
        K key;
        V value;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    /**
     * The HashTable method which creates a new section of the map!
     */
    public HashTable() {
        for (int i = 0; i < numSlots; i++) // loops 8 times
            hashTable.add(new LinkedList<Node<K, V>>());
    }

    /**
     * Hash function which will be used throughout the hashtable!
     * @param key -- key which will be hashed
     * @return -- will return the hash of any key!
     */
    private int hash(K key) {
        int hashCode = key.hashCode();
        int index = hashCode % numSlots;
        return Math.abs(index);
    }


    /**
     * This function will remove all the mappings from the map!
     */
    public void clear() {
        numofentries = 0;
        for (LinkedList<Node<K, V>> LL : hashTable){
            LL.clear();
        }
    }


    /**
     * This function will return true if this map contains a mapping for the specified key!
     * @param key -- the key in which will be checked to see if in the map!
     * @return -- will return true if in the map and false otherwise!
     */
    public boolean containsKey(K key) {
        int hashCodeIndex = hash(key); // creates index for key
        LinkedList<Node<K, V>> LL = hashTable.get(hashCodeIndex);
        for (Node<K, V> coolnode : LL) {
            if (coolnode.key.equals(key))
                return true;
        }
        return false;
    }


    /**
     * This function will return true if this map contains a mapping for the specified value!
     * @param val -- the value in which will be checked to see if in the map!
     * @return -- will return true if in the map and false otherwise!
     */
    public boolean containsValue(V val) {
        for (LinkedList<Node<K, V>> LL : hashTable) {
            for (Node<K, V> epicnode : LL) {
                if (epicnode.value.equals(val))
                    return true;
            }
        }
        return false;
    }


    /**
     * This function will return the value to which the specified key is mapped or null if
     * the map contains no mapping for that key!
     * @param key -- key which will check for a value to be returned.
     * @return -- will return a value to which the specific key is mapped.
     */
    public V get(K key) {
        int hashCodeIndex = hash(key);
        if (hashTable.get(hashCodeIndex) != null) {
            LinkedList<Node<K, V>> LL = hashTable.get(hashCodeIndex);
            for (Node<K, V> epicnode : LL)
                if (epicnode.key.equals(key))
                    return epicnode.value; // have to return value associated with key!
        }
        return null;
    }


    /**
     * Will return true if map contains no key-value mappings and false otherwise.
     * @return will return true if map empty and false otherwise.
     */
    public boolean isEmpty() {
        return numofentries == 0;
    }


    /**
     * Will associate the specified value with the specified key in this map!
     * @param key -- key with the specified value is to be associated.
     * @param val -- value to be associated with the specifide key.
     * @return -- will return the previous value associated with the key or null if there was no mapping.
     */
    public V put(K key, V val){
        if (get(key) != null) {
            int hashCodeIndex = hash(key);
            LinkedList<Node<K, V>> node = hashTable.get(hashCodeIndex);
            for (Node<K, V> entry: node)
                if (entry.key.equals(key)) {
                    V oldValue = entry.value;
                    entry.value = val;
                    return oldValue; // have to return previous value if key was used
                }
        }

        int hashCodeIndex = hash(key);
        hashTable.get(hashCodeIndex).addFirst(new Node<>(key, val));
        numofentries++; // increments amount of entries for "size" method

        return val;
    }


    /**
     * Will remove the mapping for the specified key from this map if present.
     * @param key -- mapping of key which will be removed.
     * @return -- will return the previous value associated with this key or null if there is no mapping
     * for the key.
     */
    public V remove(K key){
        int hashcodeIndex = hash(key);
        if (hashTable.get(hashcodeIndex) != null){
            LinkedList<Node<K, V>> LL = hashTable.get(hashcodeIndex);
            for (Node<K, V> coolnode: LL)
                if (coolnode.key.equals(key)){
                    LL.remove(coolnode);
                    V topvalue = coolnode.value; // has to keep previous value of key to return later
                    numofentries--; // decrements amount of entries for "size" method
                    return topvalue; // returns previous value
                }
        }
        return null; // returns null otherwise
    }


    /**
     * Will return the number of key-value mappings in this map.
     * @return -- the number of key-value mappings in the map!
     */
    public int size(){
        return numofentries;

    }


    /**
     * Will return a set view of the keys in the map!
     * @return -- a set view of the keys.
     */
    public java.util.Set<K> keySet(){
        java.util.Set<K> set = new java.util.HashSet<>();
        for (int i = 0; i < numSlots; i++){
            if (hashTable.get(i) != null){
                LinkedList<Node<K, V>> LL = hashTable.get(i);
                for (Node<K, V> coolnode: LL)
                    set.add(coolnode.key);
            }
        }
        return set;
        // returns set of all keys after adding them in the loops
    }


    /**
     * Outputs how many conflicts occur at each bucket and list the keys in that bucket.
     */
    public void printTable(){
        int totalconflicts = 0; // counts conflicts in specific buckets
        String conflicts = " conflicts"; // string which will be printed to save me from typing :)
        for (int i = 0; i < numSlots; i++){
            int conflictcount = hashTable.get(i).size();
            System.out.print("Index " + i + ": ");
            if (conflictcount != 0) {
                totalconflicts += conflictcount - 1; // subtracts one in order to keep track correctly
                System.out.print("(" + (conflictcount - 1) + conflicts + "), ");
            }
            else {
                System.out.print("(" + (conflictcount) + conflicts + "), ");
            }
            System.out.print("[");
            for (Node<K, V> LL : hashTable.get(i)){
                System.out.print(LL.key + ","); // acquires keys
            }
            System.out.print("]");
            System.out.println();
        }
        System.out.println("Total # of conflicts: " + totalconflicts);
    }
}
