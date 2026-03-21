import javax.swing.JOptionPane;

public class Atividade12 {

    public static void main(String[] args) {
        
        Double raio, area;

        raio = Double.parseDouble(JOptionPane.showInputDialog("Digite o raio do ciruclo: "));

        area = Math.PI * raio * raio;

        JOptionPane.showMessageDialog(null, "A area é: "+ area);
    }
    
}
