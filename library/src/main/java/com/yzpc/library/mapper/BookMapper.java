package com.yzpc.library.mapper;

import com.yzpc.library.entity.Book;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BookMapper {

    List<Book> queryBookList(Book book);

    @Select("select * from book where book_id = #{bookId}")
    Book queryBookById(Integer bookId);

    @Select("select * from book where book_isbn = #{bookIsbn}")
    Book queryBookByIsbn(String bookIsbn);

    @Insert("insert into book(book_name, book_isbn, book_press, book_author, book_pagination, book_price, book_uploadtime, book_status) " +
            "values(#{bookName}, #{bookIsbn}, #{bookPress}, #{bookAuthor}, #{bookPagination}, #{bookPrice}, #{bookUploadtime}, #{bookStatus})")
    @Options(useGeneratedKeys = true, keyProperty = "bookId")
    void addBook(Book book);

    void updateBook(Book book);

    @Update("update book set book_status = #{status} where book_id = #{bookId}")
    void updateBookStatus(@Param("bookId") Integer bookId, @Param("status") Integer status);

    @Delete("delete from book where book_id = #{bookId}")
    void deleteBook(Integer bookId);
}