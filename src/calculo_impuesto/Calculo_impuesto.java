package calculo_impuesto;
import javax.swing.JOptionPane;
/**
 *
 * @author edwin
 */
public class Calculo_impuesto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        double salario, impuesto = 0, total;
        String dato;
        dato= JOptionPane.showInputDialog("Ingresa tu salario mensual:");
        
        if(dato==null){
        JOptionPane.showMessageDialog(null, "le has dado a cancelar");
        System.exit(0);
        }
        salario= Double.parseDouble(dato);

        if (salario <= 0) {

            JOptionPane.showMessageDialog(null,"Salario inválido. Debe ser mayor a 0.");

        } else {

            if (salario < 10000) {
                impuesto = 0;
            } else if (salario <= 20000) {
                impuesto = salario * 0.10;
            } else if (salario <= 35000) {
                impuesto = salario * 0.20;
            } else {
                impuesto = salario * 0.30;
            }

            total = salario - impuesto;

            JOptionPane.showMessageDialog(null,
                    "SALARIO: $" + salario +
                    "\nIMPUESTO: $" + impuesto +
                    "\nSALARIO FINAL: $" + total);
        }
    }
   }
    
    

