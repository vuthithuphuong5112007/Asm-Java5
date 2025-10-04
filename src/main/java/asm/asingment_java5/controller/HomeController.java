package asm.asingment_java5.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// http://localhost:8080/home
@Controller
public class HomeController {
    @GetMapping("/home")
    public String home() {
        return "home/index"; // Thymeleaf sẽ tìm file menu.html
    }

    @GetMapping("/about")
    public String about() {
        return "home/about"; // ví dụ thêm trang khác
    }
}
