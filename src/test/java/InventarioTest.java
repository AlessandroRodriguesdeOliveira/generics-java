import org.example.Comida;
import org.example.IItensInventario;
import org.example.Inventario;
import org.example.Remedio;

public class InventarioTest {
    static void main() {
        Remedio dipirona = new Remedio("Dipirona", 5);
        Comida pizza = new Comida("Pizza", 12);
        Inventario<IItensInventario> inve = new Inventario<>();
        inve.add(dipirona);
        inve.add(pizza);

        inve.temIventario();
    }
}
