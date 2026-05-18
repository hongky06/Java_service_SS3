package org.example.session04_baitap04.controller;

import org.example.session04_baitap04.model.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/sinhvien")
public class SinhVienController {
    @GetMapping(produces = {"application/json", "application/xml"})
    public List<SinhVien> layDanhSach() {

        List<SinhVien> danhSach = new ArrayList<>();
        danhSach.add(new SinhVien("SV001", "Nguyen Van An", 8.5));
        danhSach.add(new SinhVien("SV002", "Tran Thi Binh", 7.9));
        danhSach.add(new SinhVien("SV003", "Le Chieu Minh", 9.2));

        // Trả danh sách về cho client, Spring Boot sẽ tự lo phần định dạng
        return danhSach;
    }
}
