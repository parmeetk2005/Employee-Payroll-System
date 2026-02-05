package com.example.pay;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class amt {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculatePayroll(Model model) {
   
        int salary = 10000;
        int hra = 3000;
        int allowances = 4000;

        int food = 1000;
        int other = 500;

        int earning = salary + hra + allowances;
        int deduction = food + other ;
        int netsalary = earning - deduction;

        model.addAttribute("salary", salary);
        model.addAttribute("hra", hra);
        model.addAttribute("allowances", allowances);
        model.addAttribute("food", food);
        model.addAttribute("other", other);
        model.addAttribute("earning", earning);
        model.addAttribute("deduction", deduction);
        model.addAttribute("netsalary", netsalary);

        return "result"; 
    }
}
