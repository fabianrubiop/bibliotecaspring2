package com.example.bibliotecaduoc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Libro {

    private int id, fechaPublicacion;
    private String isbn, titulo, editorial, autor;



}
