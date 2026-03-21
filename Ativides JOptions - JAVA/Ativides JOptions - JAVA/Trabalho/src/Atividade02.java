import javax.swing.JOptionPane;

public class Atividade02 {

    public static void main(String[] args) {
        
        int  a, b, soma, subtração, multiplicação, divisão;

        a = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        JOptionPane.showMessageDialog(null, "Você digitou "+ a);

        b = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        JOptionPane.showMessageDialog(null, ("Você digitou "+ b));

        soma = a + b;
        subtração = a - b;
        multiplicação = a * b;
        divisão = a / b;

        JOptionPane.showMessageDialog(null, "A soma deles é " + soma);
        JOptionPane.showMessageDialog(null, "A subtração deles é " + subtração);
        JOptionPane.showMessageDialog(null, "A multiplicação deles é " + multiplicação);
        JOptionPane.showMessageDialog(null, "A divisão deles é "+ divisão);
    }
    
}
