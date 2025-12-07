package com.library.controller;

import com.library.entity.BorrowRecord;
import com.library.service.BookService;
import com.library.service.BorrowRecordService;
import com.library.service.ReaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Date;
import java.util.List;

/**
 * 借阅记录控制器
 */
@Controller
@RequestMapping("/borrow")
public class BorrowRecordController {

    @Autowired
    private BorrowRecordService borrowRecordService;

    @Autowired
    private BookService bookService;

    @Autowired
    private ReaderService readerService;

    /**
     * 借阅记录列表
     */
    @GetMapping("/records")
    public String listRecords(Model model) {
        List<BorrowRecord> records = borrowRecordService.getAllRecords();
        model.addAttribute("records", records);
        return "borrow/record";
    }

    /**
     * 借阅图书页面
     */
    @GetMapping("/add")
    public String borrowBookForm(Model model) {
        model.addAttribute("record", new BorrowRecord());
        model.addAttribute("books", bookService.getAvailableBooks());  // 可借阅图书
        model.addAttribute("readers", readerService.getAllReaders());  // 所有读者
        return "borrow/borrow";
    }

    /**
     * 提交借阅
     */
    @PostMapping("/save")
    public String borrowBook(BorrowRecord record, @RequestParam String operator, RedirectAttributes redirectAttributes) {
        try {
            // 设置应还日期（默认30天后）
            Date returnDate = new Date();
            returnDate.setTime(returnDate.getTime() + 30L * 24 * 60 * 60 * 1000);
            record.setReturnDate(returnDate);
            record.setOperator(operator);
            record.setStatus(0);  // 未归还
            borrowRecordService.borrowBook(record);
            redirectAttributes.addFlashAttribute("message", "图书借阅成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "借阅失败：" + e.getMessage());
        }
        return "redirect:/borrow/records";
    }

    /**
     * 归还图书
     */
    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable Long id, @RequestParam String operator, RedirectAttributes redirectAttributes) {
        try {
            borrowRecordService.returnBook(id, operator);
            redirectAttributes.addFlashAttribute("message", "图书归还成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "归还失败：" + e.getMessage());
        }
        return "redirect:/borrow/records";
    }
}