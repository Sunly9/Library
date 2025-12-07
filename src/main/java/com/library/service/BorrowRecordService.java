package com.library.service;

import com.library.entity.BorrowRecord;
import com.library.repository.BorrowRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 借阅记录业务逻辑层
 */
@Service
public class BorrowRecordService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private BookService bookService;

    /**
     * 获取所有借阅记录
     */
    public List<BorrowRecord> getAllRecords() {
        return borrowRecordRepository.findAll();
    }

    /**
     * 根据ID查询记录
     */
    public Optional<BorrowRecord> getRecordById(Long id) {
        return borrowRecordRepository.findById(id);
    }

    /**
     * 保存借阅记录
     */
    @Transactional
    public BorrowRecord saveRecord(BorrowRecord record) {
        return borrowRecordRepository.save(record);
    }

    /**
     * 归还图书（更新记录+恢复库存）
     */
    @Transactional
    public void returnBook(Long recordId, String operator) {
        Optional<BorrowRecord> recordOpt = borrowRecordRepository.findById(recordId);
        if (recordOpt.isPresent()) {
            BorrowRecord record = recordOpt.get();
            // 更新归还状态
            record.setActualReturnDate(new Date());
            record.setStatus(1);  // 已归还
            record.setOperator(operator);
            borrowRecordRepository.save(record);

            // 恢复图书库存
            bookService.getBookById(record.getBookId()).ifPresent(book -> {
                book.setStock(book.getStock() + 1);
                bookService.saveBook(book);
            });
        }
    }

    /**
     * 借阅图书（创建记录+扣减库存）
     */
    @Transactional
    public BorrowRecord borrowBook(BorrowRecord record) {
        // 扣减图书库存
        bookService.getBookById(record.getBookId()).ifPresent(book -> {
            if (book.getStock() > 0) {
                book.setStock(book.getStock() - 1);
                book.setBorrowCount(book.getBorrowCount() + 1);
                bookService.saveBook(book);
            } else {
                throw new RuntimeException("图书库存不足，无法借阅");
            }
        });
        // 保存借阅记录
        return borrowRecordRepository.save(record);
    }
}