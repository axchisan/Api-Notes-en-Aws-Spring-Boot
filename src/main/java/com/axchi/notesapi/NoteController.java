package com.axchi.notesapi;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController

public class NoteController {

    @GetMapping("/hello")
    public String getNotes() {
        return "Hola desde la api de notas!";
    }
}