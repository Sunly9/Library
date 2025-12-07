package com.library.controller;

import com.library.entity.Book;
import com.library.service.BookService;  // 新增：导入BookService
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * 图书管理控制器（页面跳转+接口）
 */
@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    /**
     * 图书列表页（支持搜索）
     */
    @GetMapping
    public String listBooks(Model model, @RequestParam(required = false) String keyword) {
        List<Book> books;
        if (keyword != null && !keyword.isEmpty()) {
            books = bookService.searchReaders(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            books = bookService.getAllBooks();
        }
        model.addAttribute("books", books);
        return "books/list";  // 对应templates/books/list.html
    }

    /**
     * 新增图书页面
     */
    @GetMapping("/add")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("title", "新增图书");
        return "books/form";  // 对应templates/books/form.html
    }

    /**
     * 编辑图书页面
     */
    @GetMapping("/edit/{id}")
    public String editBookForm(@PathVariable Long id, Model model) {
        Optional<Book> book = bookService.getBookById(id);
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            model.addAttribute("title", "编辑图书");
            return "books/form";
        } else {
            return "redirect:/books";
        }
    }

    /**
     * 保存图书（新增/编辑）
     */
    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        try {
            bookService.saveBook(book);
            redirectAttributes.addFlashAttribute("message", "图书保存成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "图书保存失败：" + e.getMessage());
        }
        return "redirect:/books";
    }

    /**
     * 删除图书
     */
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            bookService.deleteBook(id);
            redirectAttributes.addFlashAttribute("message", "图书删除成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "图书删除失败：" + e.getMessage());
        }
        return "redirect:/books";
    }
}