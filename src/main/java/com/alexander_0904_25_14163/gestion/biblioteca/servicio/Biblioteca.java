/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alexander.gestion.biblioteca.servicio;

// Importamos la clase Libro que hiciste antes y la herramienta List
import com.alexander.gestion.biblioteca.modelo.Libro;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    // Atributo: Una lista para guardar muchos libros
    private List<Libro> libros;

    // Constructor: Aquí inicializamos la lista para que no esté nula
    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

    // Método para guardar un libro en nuestra lista
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    // Método para ver todos los libros (pide que devuelva una copia)
    public List<Libro> obtenerLibros() {
        return new ArrayList<>(libros);
    }

    // Método para buscar un libro por su nombre
    public Libro buscarPorTitulo(String titulo) {
        // Recorremos la lista libro por libro
        for (Libro l : libros) {
            // Si el título coincide (sin importar mayúsculas/minúsculas)
            if (l.getTitulo().equalsIgnoreCase(titulo)) {
                return l; // Lo encontramos y lo devolvemos
            }
        }
        return null; // Si termina el ciclo y no lo halló, devuelve nada
    }
}