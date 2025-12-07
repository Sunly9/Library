package com.library.controller;

import com.library.entity.Reader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.library.service.ReaderService;
import java.util.List;
import java.util.Optional;

/**
 * 读者管理控制器
 */
@Controller
@RequestMapping("/readers")
public class ReaderController {

    @Autowired
    private ReaderService readerService;

    /**
     * 读者列表页
     */
    @GetMapping
    public String listReaders(Model model, @RequestParam(required = false) String keyword) {
        List<Reader> readers;
        if (keyword != null && !keyword.isEmpty()) {
            readers = readerService.searchReaders(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            readers = readerService.getAllReaders();
        }
        model.addAttribute("readers", readers);
        return "readers/list";
    }

    /**
     * 新增读者页面
     */
    @GetMapping("/add")
    public String addReaderForm(Model model) {
        model.addAttribute("reader", new Reader());
        model.addAttribute("title", "新增读者");
        return "readers/form";
    }

    /**
     * 编辑读者页面
     */
    @GetMapping("/edit/{id}")
    public String editReaderForm(@PathVariable Long id, Model model) {
        Optional<Reader> reader = readerService.getReaderById(id);
        if (reader.isPresent()) {
            model.addAttribute("reader", reader.get());
            model.addAttribute("title", "编辑读者");
            return "readers/form";
        } else {
            return "redirect:/readers";
        }
    }

    /**
     * 保存读者
     */
    @PostMapping("/save")
    public String saveReader(Reader reader, RedirectAttributes redirectAttributes) {
        try {
            readerService.saveReader(reader);
            redirectAttributes.addFlashAttribute("message", "读者保存成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "读者保存失败：" + e.getMessage());
        }
        return "redirect:/readers";
    }

    /**
     * 删除读者
     */
    @GetMapping("/delete/{id}")
    public String deleteReader(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            readerService.deleteReader(id);
            redirectAttributes.addFlashAttribute("message", "读者删除成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "读者删除失败：" + e.getMessage());
        }
        return "redirect:/readers";
    }
}