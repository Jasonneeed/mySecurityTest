package com.jason;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/a")
public class MyController {

    @RequestMapping("/hello")
    public String a() {
        System.out.println("hello");
        return "hello";

    }

    @RequestMapping("/user/hello")
    public String helloUser() {
        System.out.println("hello user");
        return "hello user";
    }

    @RequestMapping("/admin/hello")
    public String helloAdmin() {
        System.out.println("hello admin");
        return "hello admin";
    }

    @RequestMapping("/visitor/hello")
    public String helloVisitor() {
        System.out.println("hello visitor");
        return "hello visitor";
    }
}
