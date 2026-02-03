package com.Ercilla;

import java.time.LocalDate;

public class Terror {

    private int nivelMiedo;
    private LocalDate fechaPrestamo;
    private LocalDate getFechaPrestamo;

    public Terror(String autor, String título, int nivelMiedo) {
        super(autor, titulo, Genero.Terror);
        this.nivelMiedo = nivelMiedo;
    }
}

