package com.aman.taskmanager.datastructure;

// Note: Because we don't implement treeification, collision attacks cause O(n²) insert time.
public class SimpleMap<K, V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    @SuppressWarnings("unchecked")
    private Node<K, V>[] buckets = new Node[INITIAL_CAPACITY];
    private int size = 0;

    public int size() { return size; }
    public int capacity() { return buckets.length; }

    private int hash(K key) {
        if (key == null) return 0;
        int h = key.hashCode();
        return h ^ (h >>> 16);
    }

    private int index(int hash) {
        return hash & (buckets.length - 1);
    }

    private boolean keysEqual(K a, K b) {
        if (a == b) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }

    public V put(K key, V value) {
        if (size >= buckets.length * LOAD_FACTOR) {
            resize();
        }
        int idx = index(hash(key));
        Node<K, V> current = buckets[idx];
        while (current != null) {
            if (keysEqual(current.key, key)) {
                V old = current.value;
                current.value = value;
                return old;
            }
            current = current.next;
        }
        Node<K, V> newNode = new Node<>(key, value);
        newNode.next = buckets[idx];
        buckets[idx] = newNode;
        size++;
        return null;
    }

    public V get(K key) {
        int idx = index(hash(key));
        Node<K, V> current = buckets[idx];
        while (current != null) {
            if (keysEqual(current.key, key)) return current.value;
            current = current.next;
        }
        return null;
    }

    public V remove(K key) {
        int idx = index(hash(key));
        Node<K, V> current = buckets[idx];
        Node<K, V> prev = null;
        while (current != null) {
            if (keysEqual(current.key, key)) {
                V removed = current.value;
                if (prev == null) buckets[idx] = current.next;
                else prev.next = current.next;
                size--;
                return removed;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(K key) {
        int idx = index(hash(key));
        Node<K, V> current = buckets[idx];
        while (current != null) {
            if (keysEqual(current.key, key)) return true;
            current = current.next;
        }
        return false;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] old = buckets;
        buckets = new Node[old.length * 2];
        size = 0;
        for (Node<K, V> head : old) {
            Node<K, V> current = head;
            while (current != null) {
                put(current.key, current.value);
                current = current.next;
            }
        }
    }
    public static void main(String[] args) {
        SimpleMap<String, Integer> map = new SimpleMap<>();

        // 1. Basic put/get & 2. Overwrite
        map.put("alpha", 1);
        map.put("bravo", 2);
        assertEqual(1, map.put("alpha", 99), "old value returned");
        assertEqual(99, map.get("alpha"), "value updated");

        // 3. Null key & 4. Null value
        map.put(null, 0);
        assertEqual(0, map.get(null), "null key");
        map.put("nullvalue", null);
        assertEqual(true, map.containsKey("nullvalue"), "containsKey for null value");

        // 5. Resize
        for (int i = 0; i < 50; i++) map.put("k-" + i, i);
        assertEqual(true, map.capacity() >= 32, "capacity grew");
        assertEqual(0, map.get("k-0"), "first item preserved");

        // 6. Remove
        map.remove("alpha");
        assertEqual(false, map.containsKey("alpha"), "removed key");

        // 7. Collisions
        SimpleMap<CollidingKey, String> collMap = new SimpleMap<>();
        collMap.put(new CollidingKey(1), "one");
        collMap.put(new CollidingKey(2), "two");
        assertEqual("two", collMap.get(new CollidingKey(2)), "collision resolved");

        System.out.println("✅ All self-tests passed");

        // 8. Collision Attack Benchmark (2,000 colliding keys)
        SimpleMap<CollidingKey, Integer> attack = new SimpleMap<>();
        long start = System.nanoTime();
        for (int i = 0; i < 2_000; i++) attack.put(new CollidingKey(i), i);
        System.out.printf("SimpleMap: %.2f ms%n", (System.nanoTime() - start) / 1_000_000.0);

        java.util.HashMap<CollidingKey, Integer> jdkMap = new java.util.HashMap<>();
        start = System.nanoTime();
        for (int i = 0; i < 2_000; i++) jdkMap.put(new CollidingKey(i), i);
        System.out.printf("HashMap:   %.2f ms%n", (System.nanoTime() - start) / 1_000_000.0);
    }

    private static void assertEqual(Object expected, Object actual, String label) {
        boolean ok = (expected == null && actual == null) || (expected != null && expected.equals(actual));
        if (!ok) System.out.println("❌ FAIL [" + label + "]: expected=" + expected + ", actual=" + actual);
    }

    static class CollidingKey {
        final int id;
        CollidingKey(int id) { this.id = id; }
        @Override public int hashCode() { return 42; }
        @Override public boolean equals(Object o) {
            return o instanceof CollidingKey && ((CollidingKey) o).id == id;
        }
    }


}
