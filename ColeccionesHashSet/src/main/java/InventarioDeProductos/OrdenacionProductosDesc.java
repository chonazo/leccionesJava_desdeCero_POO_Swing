
package InventarioDeProductos;

import java.util.Comparator;

public class OrdenacionProductosDesc implements Comparator<String>{

    @Override
    public int compare(String primerObjeto, String segundoObjeto) {
        return segundoObjeto.compareTo(primerObjeto);
    }
    
}
