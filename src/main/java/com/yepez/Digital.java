package com.yepez;

import java.util.HashMap;
import java.util.Map;

public class Digital extends Recurso {

    protected Digital(String id, String titulo, boolean disponible) {
        super(id, titulo, disponible, new HashMap<>());
        
    }
    
}
