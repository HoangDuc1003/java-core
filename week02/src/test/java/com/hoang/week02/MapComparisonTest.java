package com.hoang.week02;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import static org.junit.jupiter.api.Assertions.*;

class MapComparisonTest {
    @Test
    void hashMap_structuralModificationWhileIterating_throwsCME() {
        Map<String, Float> rates = new HashMap<>();
        rates.put("USD", 26000f);
        rates.put("EUR", 32000f);

        Iterator<String> it = rates.keySet().iterator();
        assertTrue(it.hasNext());
        it.next();

        rates.put("JPY", 165.0f);

        assertThrows(ConcurrentModificationException.class, it::next);
    }

    @Test 
    void concurrentHashMap_updateWhileIterating_doesNotThrowsCME(){
        Map<String,Double> rates = new ConcurrentHashMap<>();
        rates.put("USD", 26000.0);
        rates.put("EUR", 32000.0);

        Iterator<String> it = rates.keySet().iterator();
        assertDoesNotThrow(()-> {
            while(it.hasNext()){
                String current = it.next();
                if ("USD".equals(current)){
                    rates.put("JPY",165.0);
                }
            }

            });
            assertEquals(3,rates.size());
    }

    @Test
    void linkedHashMap_accessOrder_evictsLeastRecentlyUsed() {
        int maxEntries = 2;
        Map<String, Double> lruCache = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, Double> eldest) {
                return size() > maxEntries;
            }
        };

        lruCache.put("USD", 25400.0);
        lruCache.put("EUR", 27100.0);

        // Truy cập USD -> USD trở thành "mới dùng nhất", EUR thành "cũ nhất" (LRU)
        lruCache.get("USD");

        // Thêm JPY -> vượt quá 2 phần tử -> EUR bị đẩy ra, USD được giữ lại
        lruCache.put("JPY", 165.0);

        assertFalse(lruCache.containsKey("EUR"));
        assertTrue(lruCache.containsKey("USD"));
        assertTrue(lruCache.containsKey("JPY"));
    }
}