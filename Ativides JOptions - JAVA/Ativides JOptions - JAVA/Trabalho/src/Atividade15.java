import javax.swing.JOptionPane;

public class Atividade15 {
    
    public static void main(String[] args) {
        
        int a, b;

        a = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        JOptionPane.showMessageDialog(null, "O numero digitado foi: " + a);

        b = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        JOptionPane.showMessageDialog(null, "O número digitado foi: " + b);

        if( a > b ){
        JOptionPane.showMessageDialog(null, "A ordem dos números é " + a
                                                                                + " , " + b + "...");
            }else {
                JOptionPane.showMessageDialog(null, "A ordem dos números é " + b 
                                                                                    + " , " + a + "...");
            }
    }
}
