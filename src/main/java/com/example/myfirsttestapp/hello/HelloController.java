package com.example.myfirsttestapp.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Простейший контроллер: возвращает строку приветствия.
 * Запрос /hello возвращает приветствие с именем по умолчанию "World",
 * параметр name переопределяет его.
 */
@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }
}
