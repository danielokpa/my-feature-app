package com.example.todo.common.util;

import java.util.List;
import java.util.stream.Collectors;

public final class MapperUtil {

    // Prevent instantiation of this utility class
    private MapperUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * Reusable generic method to transform lists of objects.
     * Useful for mapping List<Entity> to List<DTO>.
     */
    public static <S, T> List<T> mapList(List<S> sourceList, java.util.function.Function<S, T> mapperFunction) {
        if (sourceList == null) {
            return List.of();
        }
        return sourceList.stream()
                .map(mapperFunction)
                .collect(Collectors.toList());
    }
}
