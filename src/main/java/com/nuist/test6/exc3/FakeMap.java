package com.nuist.test6.exc3;

import java.util.List;
import java.util.Set;

public interface FakeMap<K,V> {
    V put(K key,V value);
    V get(K key);
    boolean isEmpty();
    int size();
    Set<Entry<K,V>> entrySet();
    Set<K> keySet();
    List<V> values();
}
