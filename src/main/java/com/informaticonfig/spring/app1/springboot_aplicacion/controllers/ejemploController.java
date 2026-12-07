package com.informaticonfig.spring.app1.springboot_aplicacion.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller 

public class ejemploController {

  @GetMapping("/detalles_info")
public String detallesInfo() {
    return "detalles_info";
}

}
