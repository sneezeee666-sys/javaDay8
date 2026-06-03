package com.nuist.test2;

import java.util.Map;

public interface FakeMap<K,V> {
    V put(K key,V value);
    V get(K key);
}
