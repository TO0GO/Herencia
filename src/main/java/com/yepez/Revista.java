package com.yepez;

import java.util.HashMap;
import java.util.Map;

public class Revista extends Recurso{

    protected Revista(String id, String titulo, boolean disponible) {
        super(id, titulo, disponible, new HashMap<>());
        
    }
    
}
