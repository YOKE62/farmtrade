package com.yzpc.library.service.impl;

import com.yzpc.library.entity.Book;
import com.yzpc.library.mapper.BookMapper;
import com.yzpc.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookMapper bookMapper;

    @Override
    public List<Book> queryBookList(Book book) {
        return bookMapper.queryBookList(book);
    }

    @Override
    public Book getBookById(Integer bookId) {
        return bookMapper.queryBookById(bookId);
    }

    @Override
    public void addBook(Book book) {
        try {
            System.out.println("添加图书: " + book);
            bookMapper.addBook(book);
            System.out.println("图书添加成功，图书ID: " + book.getBookId());
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("添加图书失败", e);
        }
    }

    @Override
    public void updateBook(Book book) {
        try {
            System.out.println("准备更新图书: " + book);

            // 检查必要字段
            if (book.getBookId() == null) {
                throw new RuntimeException("图书ID不能为空");
            }

            // 先查询图书是否存在
            Book existingBook = bookMapper.queryBookById(book.getBookId());
            if (existingBook == null) {
                throw new RuntimeException("图书不存在，ID: " + book.getBookId());
            }

            bookMapper.updateBook(book);
            System.out.println("图书更新成功，图书ID: " + book.getBookId());

        } catch (Exception e) {
            System.err.println("更新图书失败: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("更新图书失败: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateBookStatus(Integer bookId, Integer status) {
        try {
            System.out.println("准备更新图书状态，图书ID: " + bookId + ", 状态: " + status);

            // 检查图书是否存在
            Book existingBook = bookMapper.queryBookById(bookId);
            if (existingBook == null) {
                throw new RuntimeException("图书不存在，ID: " + bookId);
            }

            bookMapper.updateBookStatus(bookId, status);
            System.out.println("图书状态更新成功，图书ID: " + bookId);

        } catch (Exception e) {
            System.err.println("更新图书状态失败: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("更新图书状态失败: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteBook(Integer bookId) {
        try {
            System.out.println("准备删除图书，图书ID: " + bookId);

            // 检查图书是否存在
            Book existingBook = bookMapper.queryBookById(bookId);
            if (existingBook == null) {
                throw new RuntimeException("图书不存在，ID: " + bookId);
            }

            System.out.println("要删除的图书信息: " + existingBook);

            // 执行删除
            bookMapper.deleteBook(bookId);
            System.out.println("图书删除成功，图书ID: " + bookId);

        } catch (Exception e) {
            System.err.println("删除图书失败: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("删除图书失败: " + e.getMessage(), e);
        }
    }
}