package com.coder.launch1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    @GetMapping()
    public String sayHello(){
        return "<h1>Namaste Friends</h1>";
    }

    @GetMapping("bye")
    public String sayBye(){
        return "<h1>Bye Friends</h1>";
    }
}
