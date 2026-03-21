import javax.swing.JOptionPane;

public class Atividade06 {

    public static void main(String[] args) {
        
        int a, b, converter;
        
        a = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para A: "));
        JOptionPane.showMessageDialog(null, "O número digitado foi: "+ a);

        b = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para B: "));
        JOptionPane.showMessageDialog(null, "O número digitado para : "+ b);


        converter = a;
        a = b;
        b = converter;

        JOptionPane.showMessageDialog(null, "Agora o valor de A é "+ +a);
        JOptionPane.showMessageDialog(null, "Agora o valor de B é "+ +b);

    }
    
}
