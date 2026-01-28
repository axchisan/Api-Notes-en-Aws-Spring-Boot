package com.axchi.notesapi;

import org.springframework.web.bind.anotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class NoteController {

    @GetMapping("/hello")
    public String getNotes() {
        return "Hola desde la api de notas!";
    }
}


