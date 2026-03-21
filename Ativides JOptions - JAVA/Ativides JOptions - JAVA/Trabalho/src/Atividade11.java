import javax.swing.JOptionPane;

public class Atividade11 {

    public static void main(String[] args) {
        
        Double preçoDEcusto, porcentual, calculo; 

        preçoDEcusto = Double.parseDouble(JOptionPane.showInputDialog("Digite o preço de custo do produto: "));

        porcentual = Double.parseDouble(JOptionPane.showInputDialog("Digite o porcentual de acrescimo : "));

        calculo = preçoDEcusto +(preçoDEcusto * porcentual/100);

        JOptionPane.showMessageDialog(null, "O valor de venda do produto fica em R$ "+ calculo);
    }
    
}
