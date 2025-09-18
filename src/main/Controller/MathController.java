package com.example.matematica;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
@RequestMapping(path = "math")
public class MathController {

    private final SimpleMath math = new SimpleMath();

    //SWAGGER
    //http://localhost:8080/swagger-ui/index.html

    @PostMapping(path = "/add")
    public @ResponseBody String add(@RequestParam float num1, @RequestParam float num2){
        return String.valueOf(math.add(num1, num2));
    }

    @PostMapping(path = "/somma/{num1}/{num2}")
    public @ResponseBody String somma(@PathVariable float num1, @PathVariable float num2){
        return String.valueOf(math.add(num1, num2));
    }

    @PostMapping(path = "/subtract")
    public @ResponseBody String  subtract(@RequestParam float num1, @RequestParam float num2){
        return String.valueOf(math.subtract(num1, num2));
    }

    @PostMapping(path = "/mult")
    public @ResponseBody String mult(@RequestParam float num1, @RequestParam float num2){
        return String.valueOf(math.multiply(num1, num2));
    }

    @PostMapping(path = "/div")
    public @ResponseBody String div(@RequestParam float num1, @RequestParam float num2){
        return String.valueOf(math.divide(num1, num2));
    }

    // Combined endpoint: returns all operations in one JSON payload
    @GetMapping(path = "/calc")
    public @ResponseBody Map<String, Object> calc(@RequestParam float num1, @RequestParam float num2){
        Map<String, Object> results = new LinkedHashMap<>();
        results.put("somma", math.add(num1, num2));
        results.put("sottrazione", math.subtract(num1, num2));
        results.put("moltiplicazione", math.multiply(num1, num2));
        results.put("divisione", math.divide(num1, num2));
        return results;
    }

    @DeleteMapping(path = "/delete")
    public @ResponseBody String delete(@RequestParam int id){
        // Repository support is not implemented yet; respond with a message.
        return "Delete not supported in this demo. Requested id=" + id;
    }
}
