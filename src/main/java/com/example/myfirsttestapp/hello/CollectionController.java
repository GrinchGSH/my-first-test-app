package com.example.myfirsttestapp.hello;

import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Дополнительный функционал (задание 2 лабораторной работы № 1):
 * хранение строк в ArrayList и HashMap и выдача их через GET-методы.
 */
@RestController
public class CollectionController {

    /** Список строк. Создаётся один раз при старте приложения (первый вызов). */
    private final ArrayList<String> stringList = new ArrayList<>();

    /** Словарь Integer -> String. Создаётся один раз при старте приложения. */
    private final HashMap<Integer, String> stringMap = new HashMap<>();

    /** Записывает переданный аргумент в ArrayList. */
    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam("s") String s) {
        stringList.add(s);
        return "Добавлено в ArrayList: " + s + " (всего элементов: " + stringList.size() + ")";
    }

    /** Возвращает все элементы ArrayList. */
    @GetMapping("/show-array")
    public String showArrayList() {
        return "ArrayList: " + stringList.toString();
    }

    /** Записывает переданный аргумент в HashMap (ключ — порядковый номер). */
    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam("s") String s) {
        int key = stringMap.size() + 1;
        stringMap.put(key, s);
        return "Добавлено в HashMap: " + s + " под ключом " + key;
    }

    /** Возвращает все элементы HashMap. */
    @GetMapping("/show-map")
    public String showHashMap() {
        return "HashMap: " + stringMap.toString();
    }

    /** Возвращает количество элементов в ArrayList и HashMap. */
    @GetMapping("/show-all-lenght")
    public String showAllLength() {
        return "Количество элементов: ArrayList = " + stringList.size()
                + ", HashMap = " + stringMap.size();
    }
}
