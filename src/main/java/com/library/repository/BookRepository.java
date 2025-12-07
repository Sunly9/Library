package com.library.repository;

import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 图书数据访问层（JPA自动实现CRUD，适配bookName/status字段）
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // 1. 根据图书名称模糊查询（基础版，区分大小写）
    List<Book> findByBookNameContaining(String bookName);

    // 2. 模糊搜索图书名称（忽略大小写，推荐用于前端搜索）
    List<Book> findByBookNameContainingIgnoreCase(String keyword);

    // 3. 按状态查询（0=可借阅/1=已下架/2=维修中）
    List<Book> findByStatus(Integer status);

    // 4. 根据图书编号精准查询（唯一）
    Book findByBookNo(String bookNo);

    // 5. 根据分类查询（如小说/科技/历史）
    List<Book> findByCategory(String category);

    // 6. 高级查询：可借阅且库存>0的图书（自定义JPQL）
    @Query("SELECT b FROM Book b WHERE b.status = 0 AND b.stock > 0")
    List<Book> findAvailableBooks();
}