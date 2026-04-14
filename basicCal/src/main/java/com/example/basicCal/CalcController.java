package com.example.basicCal;
import org.springframework.web.bind.annotation.*;

@RestController // Tells Spring this class handles web requests
@CrossOrigin(origins = "*") // Allows your HTML file to talk to this Java app
public class CalcController {

    @GetMapping("/calculate")
    public String doMath(
            @RequestParam double n1,
            @RequestParam double n2,
            @RequestParam String op
    ) {
        return switch (op) {
            case "add" -> String.valueOf(n1 + n2);
            case "sub" -> String.valueOf(n1 - n2);
            case "mul" -> String.valueOf(n1 * n2);
            case "div" -> (n2 == 0) ? "Error: Div by 0" : String.valueOf(n1 / n2);
            case "rem" -> String.valueOf(n1 % n2);
            default -> "Invalid Operator";
        };
    }
}
