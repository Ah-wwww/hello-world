package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
public class SxhController {

    // 接口现在支持参数了！访问 /sxh?n=4 能算四位数
    @GetMapping("/sxh")
    public List<Integer> getSxh(@RequestParam(defaultValue = "3") int n) {
        List<Integer> list = new ArrayList<>();

        // 1. 根据 n 计算范围：n=3 就是 100~999，n=4 就是 1000~9999
        int start = (int) Math.pow(10, n - 1);
        int end = (int) Math.pow(10, n) - 1;

        // 2. 循环检查范围内的每一个数字
        for (int i = start; i <= end; i++) {
            int sum = 0;
            int temp = i;
            // 3. 拆解每一位数字，计算 n 次方之和
            while (temp > 0) {
                int digit = temp % 10;
                sum += Math.pow(digit, n);
                temp /= 10;
            }
            // 4. 如果和等于原数字，说明是水仙花数，加入列表
            if (sum == i) {
                list.add(i);
            }
        }
        return list;
    }
}