package asm.asingment_java5.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// http://localhost:8080/giohang
@Controller
public class GiohangController {
    @GetMapping("/giohang")
    public String viewGioHang(Model model) {
        // TODO: thêm logic lấy danh sách sim trong giỏ hàng
        // model.addAttribute("giohang", danhSachSimTrongGioHang);
        return "home/giohang"; // trỏ tới templates/home/giohang.html
    }
}
