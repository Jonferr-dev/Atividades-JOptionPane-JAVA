import javax.swing.JOptionPane;

public class Atividade01 {
    public static void main(String[] args) {

        int a, b, resultado;

        a = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        
        JOptionPane.showMessageDialog(null,"Você digitou " + a);

        b = Integer.parseInt(JOptionPane.showInputDialog("Digite novamente um número: "));

        JOptionPane.showMessageDialog(null, "Você digitou " + b);

        resultado = a + b;

        JOptionPane.showMessageDialog(null, "A soma deles é " + resultado);


    }
}
