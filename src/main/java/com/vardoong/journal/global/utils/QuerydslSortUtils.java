package com.vardoong.journal.global.utils;

import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.PathBuilder;
import org.springframework.data.domain.Sort;

public class QuerydslSortUtils {

    private QuerydslSortUtils() {}

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static OrderSpecifier[] toOrderSpecifiers(Sort sort, PathBuilder<?> entityPath) {
        return sort.stream()
                .map(order -> {
                    Order direction = order.isAscending() ? Order.ASC : Order.DESC;
                    return new OrderSpecifier(
                            direction,
                            Expressions.path(Comparable.class, entityPath, order.getProperty())
                    );
                })
                .toArray(OrderSpecifier[]::new);
    }
}