import javax.swing.JOptionPane;

public class Atividade07 {

    public static void main(String[] args) {
        
        Float celsius, conversão;

        celsius = Float.parseFloat(JOptionPane.showInputDialog("Digite a temperatura em ºCelsius"));
        JOptionPane.showMessageDialog(null, "A temperatura digitada foi °" + celsius);

        conversão = (9 * celsius + 160) / 5;
        
        JOptionPane.showMessageDialog(null, "Convertando para Fahrenheit fica °" + conversão);
    }
    
}
