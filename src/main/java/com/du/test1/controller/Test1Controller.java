package com.du.test1.controller;

import com.du.test1.domain.Test1;
import com.du.test1.service.Test1Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class Test1Controller {
    private final Test1Service test1Service;

    @GetMapping("/test1a")
    public String Test1(Model model) {
        List<Test1> test1a = test1Service.selectAllTest1();
        model.addAttribute("test1a", test1a);
        return "list";
    }
    @GetMapping("/test1a/new")
    public String create() {
        return "form";
    }
    // 글 작성 처리
    @PostMapping("/test1a")
    public String create(@RequestParam String title,
                         @RequestParam String writer,
                         @RequestParam String watchedDate,
                         @RequestParam int rating,
                         @RequestParam String reviewText) {
        Test1 test1a = new Test1();
        test1a.setTitle(title);
        test1a.setWriter(writer);
        LocalDateTime watchedDateTime = LocalDateTime.parse(watchedDate);
        test1a.setWatchedDate(watchedDateTime);
        test1a.setRating(rating);
        test1a.setReviewText(reviewText);
        test1Service.insertTest1(test1a);
        return "redirect:/test1a";
    }

    @GetMapping("/test1a/{id}")
    public String detail(@PathVariable Long id, Model model) {
        test1Service.incrementViewCount(id);
        Test1 test1 = test1Service.findTest1ById(id);
        model.addAttribute("test1", test1);
        return "detail";
    }

    // 글 삭제 처리
    @PostMapping("/test1a/{id}/delete")
    public String delete(@PathVariable Long id) {
        test1Service.deleteTest1(id);
        return "redirect:/test1a";
    }

    // 리뷰 수정 폼
    @GetMapping("/test1a/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Test1 test1 = test1Service.findTest1ById(id);
        model.addAttribute("test1", test1);  // 수정할 리뷰 정보를 폼에 전달
        return "formup";  // 수정 폼을 다시 리턴
    }

    // 글 수정 처리
    @PostMapping("/test1a/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute Test1 test1) {
        Test1 existing = test1Service.findTest1ById(id);
        if (existing == null) {
            return "redirect:/test1a";
        }

        // 날짜 변환 처리
        if (test1.getWatchedDate() == null) {
            test1.setWatchedDate(existing.getWatchedDate());
        }

        // 수정된 값으로 리뷰 업데이트
        existing.setTitle(test1.getTitle());
        existing.setWriter(test1.getWriter());
        existing.setWatchedDate(test1.getWatchedDate());
        existing.setRating(test1.getRating());
        existing.setReviewText(test1.getReviewText());

        test1Service.updateTest1(existing);
        return "redirect:/test1a/" + id;
    }

}
