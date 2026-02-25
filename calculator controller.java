package com.example.aicalculator.controller;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow frontend access
public class CalculatorController {

    @GetMapping("/")
    public String home() {
        return "AI Calculator Backend is Running 🚀";
    }

    @PostMapping("/calculate")
    public Map<String, Object> calculate(@RequestBody Map<String, String> request) {

        Map<String, Object> response = new HashMap<>();

        try {
            String expressionStr = request.get("expression");

            if (expressionStr == null || expressionStr.isEmpty()) {
                response.put("success", false);
                response.put("message", "Expression is required");
                return response;
            }

            Expression expression = new ExpressionBuilder(expressionStr).build();
            double result = expression.evaluate();

            response.put("success", true);
            response.put("result", result);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Invalid mathematical expression");
        }

        return response;
    }
}
