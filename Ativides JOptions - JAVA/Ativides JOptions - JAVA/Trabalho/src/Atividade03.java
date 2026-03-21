import javax.swing.JOptionPane;

public class Atividade03 {
    public static void main(String[] args) {

        int distancia, combustivel, media;

        distancia = Integer.parseInt(JOptionPane.showInputDialog("Digite a distancia total percorria em KM: "));
        JOptionPane.showMessageDialog(null, "A distancia em KM foi de " + distancia);

        combustivel = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor total gasto em combustível: "));
        JOptionPane.showMessageDialog(null, "O gasto em combustível foi: R$ " + combustivel);

        media = distancia / combustivel;

        JOptionPane.showMessageDialog(null, "O consumo médio do veículo é de R$ " + media + " reais" );



        
    }
}
