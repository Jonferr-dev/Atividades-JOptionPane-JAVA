import javax.swing.JOptionPane;

public class Atividade13 {

    public static void main(String[] args) {
        
        int numero;

        numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero "));

        if(numero >= 20) {
        JOptionPane.showMessageDialog(null,"Muito bem! Você digitou o numero " + numero );
        } else {
        JOptionPane.showMessageDialog(null, "Desculpe! o número informado não é maior que 20.");

        }
    }    
}

