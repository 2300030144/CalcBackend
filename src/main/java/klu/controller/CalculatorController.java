package klu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calc")
public class CalculatorController {

    @GetMapping("/add/{a}/{b}")
    public String add(@PathVariable double a, @PathVariable double b) {
        return "Result: " + (a + b);
    }

    @GetMapping("/sub/{a}/{b}")
    public String subtract(@PathVariable double a, @PathVariable double b) {
        return "Result: " + (a - b);
    }
}