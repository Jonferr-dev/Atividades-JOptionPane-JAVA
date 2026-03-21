import javax.swing.JOptionPane;

public class Atividade04 {
    public static void main(String[] args) {

        String nome;
        double vendas, calculo, salario, acrescimo;
        double porcentagem = 0.15;

        nome = JOptionPane.showInputDialog("Digite seu nome: ");
        JOptionPane.showMessageDialog(null, "Seu nome é "+ nome);

        salario = Double.parseDouble(JOptionPane.showInputDialog("Digite o seu salário: "));
        JOptionPane.showMessageDialog(null, "Seu salario é de R$: "+ salario );

        vendas = Integer.parseInt(JOptionPane.showInputDialog("Digite o total de suas vendas: "));
        JOptionPane.showMessageDialog(null, "Você vendeu: " + vendas);

        calculo = vendas * porcentagem;
        acrescimo = calculo + salario;

        JOptionPane.showMessageDialog(null,"Seu salario com 15% sobre suas vendas fica, R$ "+ acrescimo);


    }
    
}
