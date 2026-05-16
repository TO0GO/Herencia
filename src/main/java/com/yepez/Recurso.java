package com.yepez;

import java.util.HashMap;
import java.util.Map;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class Recurso {

    @Getter   @Setter
    private String id;
    @Getter   @Setter
    private String titulo;
    @Getter   @Setter
    protected boolean disponible;

   private Map<String,String>detalles=new HashMap<>();

  /*  protected Recurso(String id,String titulo,boolean disponible){
       this.id=id;
       this.titulo=titulo;
       this.disponible=disponible;
   }
   */
   public void agregarDetalle(String llave, String valor){
      detalles.put(llave, valor);
   }
   
   public void mostrarFichaTecnica() {
     System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║ " + this.getClass().getSimpleName() + "         ║ ID: " + id + "                                          ║");
        System.out.println("║ TITULO:       ║ " + titulo + "                              ║");
        System.out.println("║ ESTADO:       ║ " + (disponible ? "Disponible" : "Prestado") + "                                        ║");
        for (String llave : detalles.keySet()) {
            String valor = detalles.get(llave);
            System.out.println("║ " + llave + "       ║ " + valor + "                               ║");
        }
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");
    }

}
