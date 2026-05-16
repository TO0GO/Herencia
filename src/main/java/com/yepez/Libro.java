package com.yepez;

import java.util.HashMap;
import java.util.Map;

public class Libro extends Recurso {

    protected Libro(String id, String titulo, boolean disponible) {
        super(id, titulo, disponible, new HashMap<>());
      
    }
    
}
