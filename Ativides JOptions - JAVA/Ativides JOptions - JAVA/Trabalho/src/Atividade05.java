import javax.swing.JOptionPane;

public class Atividade05 {
    public static void main(String[] args) {
        
        float a, b, c, media;

        a = Float.parseFloat(JOptionPane.showInputDialog("Digite a primeira nota: "));
        JOptionPane.showMessageDialog(null, "Sua primeira nota é: "+ a);

        b = Float.parseFloat(JOptionPane.showInputDialog("Digite a sua segunda nota: "));
        JOptionPane.showMessageDialog(null, "Sua segunda nota é: "+ b );

        c = Float.parseFloat(JOptionPane.showInputDialog("Digite a sua terceira nota: " ));
        JOptionPane.showMessageDialog(null, "Sua terceira nota é: "+ c);

        media = (a + b + c) / 3;

        JOptionPane.showMessageDialog(null, "A sua média é: "+ media);  


    }
    
}
