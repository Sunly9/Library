package com.library.service;

import com.library.entity.Reader;
import com.library.repository.ReaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 读者业务逻辑层
 */
@Service
public class ReaderService {

    @Autowired
    private ReaderRepository readerRepository;

    /**
     * 获取所有读者
     */
    public List<Reader> getAllReaders() {
        return readerRepository.findAll();
    }

    /**
     * 根据ID查询读者
     */
    public Optional<Reader> getReaderById(Long id) {
        return readerRepository.findById(id);
    }

    /**
     * 保存/新增读者
     */
    @Transactional
    public Reader saveReader(Reader reader) {
        return readerRepository.save(reader);
    }

    /**
     * 删除读者
     */
    @Transactional
    public void deleteReader(Long id) {
        readerRepository.deleteById(id);
    }

    /**
     * 模糊搜索读者（中文姓名）
     */
    public List<Reader> searchReaders(String keyword) {
        return readerRepository.findByReaderNameContaining(keyword);
    }
}