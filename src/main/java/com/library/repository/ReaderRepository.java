package com.library.repository;

import com.library.entity.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 读者数据访问层
 */
@Repository
public interface ReaderRepository extends JpaRepository<Reader, Long> {
    // 根据读者姓名模糊查询
    List<Reader> findByReaderNameContaining(String readerName);

    // 根据读者编号查询
    Reader findByReaderNo(String readerNo);
}