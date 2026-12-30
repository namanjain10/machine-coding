package org.example.utils;

import java.util.Collections;
import java.util.List;

public class CollectionUtils {
    private CollectionUtils() {}

    public static <T> List<T> nullSafeList(List<T> list) {
        return list == null ? Collections.emptyList() : list;
    }
}
