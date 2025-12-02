package com.yzpc.library.service;

import com.yzpc.library.entity.Book;
import java.util.List;

public interface BookService {
    List<Book> queryBookList(Book book);
    Book getBookById(Integer bookId);
    void addBook(Book book);
    void updateBook(Book book);
    void updateBookStatus(Integer bookId, Integer status);
    void deleteBook(Integer bookId);
}