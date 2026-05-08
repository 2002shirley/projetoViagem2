package projetoviagem;

import java.text.DecimalFormat;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import javax.swing.JOptionPane;

public class ProjetoViagem {

    public static void main(String[] args) {

        int dias = 0;
        double valorDias = 0;
        long diasFaltam = 0;

        Object[] opcoes = {"Planejar viagem", "Sair"};

        Object opcaoEscolhida = JOptionPane.showInputDialog(null, "O que deseja fazer ? ", "", JOptionPane.INFORMATION_MESSAGE, null, opcoes, opcoes[0]);

        if (opcaoEscolhida.equals("Planejar viagem")) {

            String nome = JOptionPane.showInputDialog("Nome do viajante :");
            String datatexto = JOptionPane.showInputDialog("digite a data da viagem (dd/MM/yyyy):");
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataViagem = LocalDate.parse(datatexto, formato);
            LocalDate hoje = LocalDate.now();
            String diasTexto = JOptionPane.showInputDialog("Quantidade de dias desejado:");
            dias = Integer.parseInt(diasTexto);
            String valorTexto = JOptionPane.showInputDialog("Valor desejado de gasto por dia :");
            valorDias = Double.parseDouble(valorTexto);

            {
                double total = dias * valorDias;
                
                
                if (dias < 0 || valorDias < 0) {
                    JOptionPane.showMessageDialog(null, "Valores invalidos");
                    return;
                }
                if (dataViagem.isBefore(hoje)) {
                    JOptionPane.showMessageDialog(null,
                            "Sua viagem já passou. Total: R$" + total);

                } else if (dataViagem.isEqual(hoje)) {
                    JOptionPane.showMessageDialog(null, "Sua viagem é hoje. Total: R$" + total);

                } else {
                    diasFaltam = ChronoUnit.DAYS.between(hoje, dataViagem);
                    JOptionPane.showMessageDialog(null, "Sua viagem será em " + diasFaltam + "dia." + "total: R$" + total);
                }
                JOptionPane.showMessageDialog(null, nome + " sua viagem será em " + datatexto
                        + "\nDias de viagem: " + dias
                        + "\nFaltam " + diasFaltam + " dias."
                        + "\nTotal estimado: R$ " + total);

            }
        }else{
                    JOptionPane.showMessageDialog(null, "Sistema finalizado!");
                    }
        }
    }




