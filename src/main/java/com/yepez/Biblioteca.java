package com.yepez;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Recurso> inventario = new ArrayList<>();

    public void registrarRecurso(Recurso r) {
        inventario.add(r);
    }

    public List<Recurso> filtrarPorTipo(Recurso tipo) {
        List <Recurso> filtrados=new ArrayList<>();
        for(int i=0;i<inventario.size();i++){
            Recurso r=inventario.get(i);
            if(r==tipo){
                filtrados.add(r);
            }

        }
        return filtrados;
    }

    public Recurso buscarPorId(String id) {
        for (int i = 0; i < inventario.size(); i++) {
            Recurso r = inventario.get(i);
            if (r.getId().equals(id)) {
                return r;
            }
        }
        return null;
    }

    public void mostrarInventario() {
        for (int i = 0; i < inventario.size(); i++) {
            inventario.get(i).mostrarFichaTecnica();
        }
    }
}
