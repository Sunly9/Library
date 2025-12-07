package com.library.service;

import com.library.entity.Book;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 图书业务逻辑层（适配实际Book实体类：bookName/status字段）
 */
@Service
public class BookService {

    // 构造器注入（更规范）
    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * 获取所有图书
     */
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    /**
     * 根据ID查询图书
     */
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    /**
     * 保存/新增图书（自动更新修改时间）
     */
    @Transactional
    public Book saveBook(Book book) {
        book.setUpdateTime(new Date()); // 自动更新时间字段
        return bookRepository.save(book);
    }

    /**
     * 删除图书
     */
    @Transactional
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    /**
     * 模糊搜索图书（适配Book实体的bookName字段）
     */
    public List<Book> searchReaders(String keyword) {
        // 匹配BookRepository的findByBookNameContainingIgnoreCase方法
        return bookRepository.findByBookNameContainingIgnoreCase(keyword);
    }

    /**
     * 获取可借阅图书（适配Book实体的status字段：0=可借阅）
     */
    public List<Book> getAvailableBooks() {
        // 替换原findByAvailableTrue → 匹配status字段
        return bookRepository.findByStatus(0);
    }
}