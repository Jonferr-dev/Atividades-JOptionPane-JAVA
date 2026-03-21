import javax.swing.JOptionPane;

public class Atividade09 {
    
    public static void main(String[] args) {
        
        Double depositado, rendimento;

        depositado = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor depositado R$: "));
        JOptionPane.showMessageDialog(null, "O valor depositado foi R$"+ depositado);

        rendimento = depositado + 0.70; 

        JOptionPane.showMessageDialog(null, "Com o acredimento de 0.70% por mês, o seu valor se encontra em: "+ rendimento);
    }
    
}
