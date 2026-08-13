package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
public class SxhController {

    @GetMapping("/sxh")
    public List<Integer> getSxh() {
        List<Integer> list = new ArrayList<>();
        for (int i = 100; i < 1000; i++) {
            int a = i / 100;
            int b = (i / 10) % 10;
            int c = i % 10;
            if (a*a*a + b*b*b + c*c*c == i) {
                list.add(i);
            }
        }
        return list;
    }
}