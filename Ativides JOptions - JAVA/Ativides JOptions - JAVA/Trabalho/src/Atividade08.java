import javax.swing.JOptionPane;

public class Atividade08 {

    public static void main(String[] args) {

        Float cotação, conversão, carteira;

        cotação = Float.parseFloat(JOptionPane.showInputDialog("Digite a cotação do dollar: $ "));
        
        carteira = Float.parseFloat(JOptionPane.showInputDialog("Digite o seu valor total em Dollar: $ "));

        conversão = (cotação * carteira);

        JOptionPane.showMessageDialog(null, "O valor convertido fica em R$" + conversão);        

    }
    
}
