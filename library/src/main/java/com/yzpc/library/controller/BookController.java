package com.yzpc.library.controller;

import com.yzpc.library.entity.Book;
import com.yzpc.library.service.BookService;
import com.yzpc.library.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/list")
    public R queryBookList(Book book) {
        try {
            List<Book> list = bookService.queryBookList(book);
            return R.success(null, list);
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("获取图书列表失败: " + e.getMessage());
        }
    }

    @GetMapping("/{bookId}")
    public R getBookById(@PathVariable Integer bookId) {
        try {
            Book book = bookService.getBookById(bookId);
            if (book != null) {
                return R.success(null, book);
            } else {
                return R.error("图书不存在");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("获取图书信息失败: " + e.getMessage());
        }
    }

    @PostMapping("/add")
    public R addBook(@RequestBody Book book) {
        try {
            bookService.addBook(book);
            return R.success("图书添加成功");
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("图书添加失败: " + e.getMessage());
        }
    }

    @PutMapping("/update")
    public R updateBook(@RequestBody Book book) {
        try {
            bookService.updateBook(book);
            return R.success("图书更新成功");
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("图书更新失败: " + e.getMessage());
        }
    }

    @PatchMapping("/{bookId}/status")
    public R updateBookStatus(@PathVariable Integer bookId, @RequestBody Map<String, Object> requestBody) {
        try {
            // 从请求体中获取status并转换为Integer
            Object statusObj = requestBody.get("status");
            Integer status;

            if (statusObj instanceof Integer) {
                status = (Integer) statusObj;
            } else if (statusObj instanceof String) {
                status = Integer.valueOf((String) statusObj);
            } else {
                return R.error("状态参数格式错误");
            }

            bookService.updateBookStatus(bookId, status);
            return R.success("图书状态更新成功");
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("图书状态更新失败: " + e.getMessage());
        }
    }
    @DeleteMapping("/{bookId}")
    public R deleteBook(@PathVariable Integer bookId) {
        try {
            bookService.deleteBook(bookId);
            return R.success("图书删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            return R.error("图书删除失败: " + e.getMessage());
        }
    }
}