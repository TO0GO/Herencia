package com.yepez;

public class Main {
    public static void main(String[] args) {

       Biblioteca mBiblioteca=new Biblioteca();

       //Crear un libro
       Recurso libro1=new Libro("L001", "Cien años de soledad", true); 
       libro1.agregarDetalle("Autor", "Gabriel Garcia Marquez");
       libro1.agregarDetalle("Paginas", "471");

       //Crear una Revista
       Recurso revista1=new Revista("R001", "Nacional Geographic", false);
       revista1.agregarDetalle("Mes", "Mayo");
       revista1.agregarDetalle("Edicion", "245");

       //Registrar en el sistema
       mBiblioteca.registrarRecurso(libro1);
       mBiblioteca.registrarRecurso(revista1);

       //Mostrar todos los recursos y sus atributos
       mBiblioteca.mostrarInventario();

       //Mostrar todo por tipo
       mBiblioteca.filtrarPorTipo(revista1);

       //Prueba de busqueda
       System.err.println("\nBuscando recurso L001");
       Recurso encontrado=mBiblioteca.buscarPorId("L001");
       if(encontrado != null){
        System.out.println("Resultado de busqueda: "+encontrado.getTitulo());

       libro1.mostrarFichaTecnica();
       
    }
    }
}
