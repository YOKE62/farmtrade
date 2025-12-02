package com.yzpc.library.entity;

import lombok.Data;

import java.math.BigDecimal;

//图书信息实体类
@Data
public class Book {
    private Integer bookId;
    private String bookName;
    private String bookIsbn;
    private String bookPress;
    private String bookAuthor;
    private String bookPagination;
    private BigDecimal bookPrice;
    private String bookUploadtuime;
    private String bookStatus;


}
