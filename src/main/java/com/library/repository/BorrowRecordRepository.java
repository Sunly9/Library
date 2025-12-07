package com.library.repository;

import com.library.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 借阅记录数据访问层
 */
@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    // 根据读者ID查询借阅记录
    List<BorrowRecord> findByReaderId(Long readerId);

    // 根据图书ID查询借阅记录
    List<BorrowRecord> findByBookId(Long bookId);

    // 查询未归还的记录
    List<BorrowRecord> findByStatus(Integer status);
}