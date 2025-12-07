package com.library.entity;

import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.util.Date;

/**
 * 借阅记录实体类（对应数据库borrow_record表）
 */
@Data
@Entity
@Table(name = "borrow_record")
@DynamicInsert
@DynamicUpdate
public class BorrowRecord {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 图书ID
    @Column(name = "book_id", nullable = false)
    private Long bookId;

    // 读者ID
    @Column(name = "reader_id", nullable = false)
    private Long readerId;

    // 借阅日期
    @Column(name = "borrow_date", nullable = false)
    private Date borrowDate = new Date();

    // 应还日期
    @Column(name = "return_date", nullable = false)
    private Date returnDate;

    // 实际归还日期
    @Column(name = "actual_return_date")
    private Date actualReturnDate;

    // 借阅状态：0-未归还 1-已归还 2-逾期
    @Column(name = "status")
    private Integer status = 0;

    // 操作员（中文）
    @Column(name = "operator", length = 50)
    private String operator;
}