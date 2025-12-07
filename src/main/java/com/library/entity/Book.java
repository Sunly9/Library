package com.library.entity;

import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.util.Date;

/**
 * 图书实体类（对应数据库book表）
 */
@Data  // Lombok自动生成get/set/toString等方法
@Entity
@Table(name = "book")
@DynamicInsert  // 插入时只赋值非空字段
@DynamicUpdate  // 更新时只更新修改的字段
public class Book {
    private static final long serialVersionUID = 1L;

    // 图书ID（主键自增）
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 图书编号（唯一）
    @Column(name = "book_no", unique = true, nullable = false, length = 50)
    private String bookNo;

    // 图书名称（中文）
    @Column(name = "book_name", nullable = false, length = 200)
    private String bookName;

    // 作者（中文）
    @Column(name = "author", nullable = false, length = 100)
    private String author;

    // 出版社（中文）
    @Column(name = "publisher", nullable = false, length = 100)
    private String publisher;

    // 出版日期
    @Column(name = "publish_date")
    private Date publishDate;

    // 图书分类（中文：小说/科技/历史等）
    @Column(name = "category", length = 50)
    private String category;

    // 库存数量
    @Column(name = "stock", nullable = false)
    private Integer stock = 0;

    // 借阅次数
    @Column(name = "borrow_count")
    private Integer borrowCount = 0;

    // 状态：0-可借阅 1-已下架 2-维修中
    @Column(name = "status")
    private Integer status = 0;

    // 创建时间
    @Column(name = "create_time")
    private Date createTime = new Date();

    // 更新时间
    @Column(name = "update_time")
    private Date updateTime = new Date();
}