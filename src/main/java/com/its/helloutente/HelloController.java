package com.its.helloutente;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("api/demo")
public class HelloController {
    @GetMapping("/hello")

    public String hello(){
        return "Hello World";
    }

    @GetMapping("/{nome}")
    public String helloNome (@PathVariable String nome){
        return "hello " + nome;
    }

    @GetMapping("/params")
    public String helloParams (@RequestParam String nome){
        return "hello " + nome;
    }
}
