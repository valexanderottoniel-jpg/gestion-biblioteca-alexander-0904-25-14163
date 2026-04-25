/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alexander_0904_25_14163.gestion.biblioteca.servicio;


import com.alexander_0904_25_14163.gestion.biblioteca.modelo.Libro;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    
    private List<Libro> libros;
    
    
 
    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

 
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    
    public List<Libro> obtenerLibros() {
        return new ArrayList<>(libros);
    }

    
    public Libro buscarPorTitulo(String titulo) {
   
        for (Libro l : libros) {
         
            if (l.getTitulo().equalsIgnoreCase(titulo)) {
                return l;
            }
        }
        return null; 
    }
}