import javax.swing.JOptionPane;

public class Atividade10 {
    
    public static void main(String[] args) {
        
        String produto;
        Double valor, parcelas;

        produto = JOptionPane.showInputDialog("Digite o nome do produto: ");
        valor = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor do produto: "));

        parcelas = valor / 5;

        JOptionPane.showMessageDialog(null, "O " + produto + " Sairá com 5x parcelas de R$ "
                                                                + parcelas + " Reais");

    }
}
