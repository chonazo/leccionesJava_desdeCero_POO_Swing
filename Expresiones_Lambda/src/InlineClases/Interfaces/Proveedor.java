package InlineClases.Interfaces;

import java.util.List;

@FunctionalInterface
public interface Proveedor<T> {
    T obtener();
}
