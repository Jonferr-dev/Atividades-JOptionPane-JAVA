import javax.swing.JOptionPane;

public class Atividade14 {

    public static void main(String[] args) {
        
        int a, b;

        a = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero: "));
        JOptionPane.showMessageDialog(null, "Voce digitou "+ a);

        b = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero: "));
        JOptionPane.showMessageDialog(null, "Voce digitou "+ b);

        if(a > b ){
            JOptionPane.showMessageDialog(null, "O menor número é " + b);
        } else{ 
            JOptionPane.showMessageDialog(null, "O menor número é " + a);
        }    
        }
    }
    

