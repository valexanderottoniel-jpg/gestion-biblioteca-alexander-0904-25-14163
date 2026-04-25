/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alexander_0904_25_14163.gestion.biblioteca.app;
import com.alexander_0904_25_14163.gestion.biblioteca.modelo.Libro;
import com.alexander_0904_25_14163.gestion.biblioteca.servicio.Biblioteca;

public class Main {
    public static void main(String[] args) {
     
        Biblioteca miBiblioteca = new Biblioteca();

       
        miBiblioteca.agregarLibro(new Libro("El Señor de los Anillos", "Tolkien", 1954));
        miBiblioteca.agregarLibro(new Libro("Cien Años de Soledad", "Garcia Marquez", 1967));
        miBiblioteca.agregarLibro(new Libro("Principios de Programacion", "Alexander", 2024));

       
        System.out.println("Intentando agregar un libro con datos incorrectos...");
        try {
           
            Libro libroMalo = new Libro("Libro Fantasma", "Anonimo", 0);
            miBiblioteca.agregarLibro(libroMalo);
        } catch (IllegalArgumentException e) {
            
            System.out.println(">>> Error atrapado: " + e.getMessage());
        }

        
        System.out.println("\n--- LISTADO DE LIBROS EN LA BIBLIOTECA ---");
        for (Libro l : miBiblioteca.obtenerLibros()) {
            System.out.println("Titulo: " + l.getTitulo() + 
                               " | Autor: " + l.getAutor() + 
                               " | ¿Es Antiguo? " + (l.esAntiguo() ? "SI" : "NO"));
        }

        
     
        System.out.println("\nBuscando el libro 'Cien Años de Soledad'...");
        Libro resultado = miBiblioteca.buscarPorTitulo("Cien Años de Soledad");
        
        if (resultado != null) {
            System.out.println("¡Encontrado! Autor: " + resultado.getAutor());
        } else {
            System.out.println("No se encontró el libro.");
        }
    }
}