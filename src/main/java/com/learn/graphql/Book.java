package com.learn.graphql;

import java.util.Arrays;
import java.util.List;

public record Book(Integer id,
                   String name,
                   Integer price) {

    public static List<Book> books = Arrays.asList(
            new Book(1, "Cracking the coding interview", 600),
            new Book(2, "Corporate Chanakya" , 400),
            new Book(3, "Deep Work", 200)
    );
}
