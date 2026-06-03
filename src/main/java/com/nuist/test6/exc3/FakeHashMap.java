package com.nuist.test6.exc3;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;


//手撕青春版hashMap
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FakeHashMap<K,V> implements FakeMap<K,V> {
    private LinkedList<Entry<K,V>>[] table = new LinkedList[2000];
    private int size = 0;

    @Override
    public V put(K key, V value) {
        size++;
        int hashCode = key.hashCode() % table.length;
        if(table[hashCode] == null){
            table[hashCode] = new LinkedList<>();
            table[hashCode].add(new Entry<>(key,value));
            return null;
        }else {
            if(!table[hashCode].isEmpty()){
                for (Entry<K,V> entry : table[hashCode]) {
                    if(entry.getKey().equals(key)){
                        V oldValue = entry.getValue();
                        entry.setValue(value);
                        return oldValue;
                    }
                }
                table[hashCode].add(new Entry<>(key,value));
                return null;
            }else{
                table[hashCode].add(new Entry<>(key,value));
                return null;
            }
        }
    }

    @Override
    public V get(K key) {
        if(table == null){
            return null;
        }
        int hashCode = key.hashCode() % table.length;
        if(table[hashCode] == null){
            return null;
        }else {
            for (Entry<K,V> entry : table[hashCode]) {
                if(entry.getKey().equals(key)){
                    return entry.getValue();
                }
            }
            return null;
        }
    }

//====================================isEmpty() size() entrySet() keySet() values()方法部分====================================
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Set<Entry<K, V>> entrySet() {
        HashSet<Entry<K,V>> set = new HashSet<>();
        for(LinkedList<Entry<K,V>> list : table){
            if(list != null){
                set.addAll(list);
            }
        }
        return set;
    }

    @Override
    public Set<K> keySet() {
        HashSet<K> set = new HashSet<>();
        for(LinkedList<Entry<K,V>> list : table){
            if(list != null){
                for(Entry<K,V> entry : list){
                    set.add(entry.getKey());
                }
            }
        }
        return set;
    }

    @Override
    public List<V> values() {
        LinkedList<V> list = new LinkedList<>();
        for(LinkedList<Entry<K,V>> linkedList : table){
            if(linkedList != null){
                for(Entry<K,V> entry : linkedList){
                    list.add(entry.getValue());
                }
            }
        }
        return list;
    }
}
