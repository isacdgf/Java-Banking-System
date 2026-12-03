import java.util.ArrayList;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.JOptionPane;

public abstract class Conta {
    private int numero;
    private double saldo = 0;
    private int ChavePix;
    private String senha;
    private Agencia agencia;
    private Cliente Titular;
    private static int codigo = 1000;

    Conta(int ChavePix, String senha, Agencia agencia, Cliente titular){
        this.numero = codigo;
        this.ChavePix = ChavePix;
        this.senha =senha;
        this.agencia = agencia;
        this.Titular = titular;

        codigo++;
    }
    //------------------------------------------------//
    public int getnumero(){
        return this.numero;
    }
    public synchronized double getsaldo(){
        return this.saldo;
    }

    public String formatarSaldo(){
        NumberFormat formato = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
        return formato.format(getsaldo());
    }

    public abstract void tipo();
    public int getChavePix(){
        return this.ChavePix;
    }
    public String getsenha(){
        return this.senha;
    }
    public Agencia getagencia(){
        return this.agencia;
    }
    public Cliente getCliente(){
        return this.Titular;
    }
    public int getcodigo(){
        return this.codigo;
    }


    synchronized void setsacar(double valordesaque){
        this.saldo = this.saldo - valordesaque;
    }
    void getconsultar_saldo(){
<<<<<<< HEAD
        System.out.println("--------------------------");
        System.out.printf("Saldo: R$ %.2f%n", this.saldo);
=======
        JOptionPane.showMessageDialog(null, "Saldo atual: " + formatarSaldo(),
                "Consulta de saldo", JOptionPane.INFORMATION_MESSAGE);
>>>>>>> 941c794 (Add JOptionPane dialogs to banking application)
    }
    synchronized void setrecarga(double valor){
        this.saldo = this.saldo - valor;
    }
    void getrecarga(){
        this.saldo = this.saldo - 20;
    }
    synchronized void setdepositar(double valordedeposito){
        this.saldo = this.saldo + valordedeposito;
    }

    protected synchronized void aplicarRendimento(double taxa){
        this.saldo += this.saldo * taxa;
    }

    public void transferirPix(ArrayList<Conta> listaDeContas){
        tipo();
        String entradaChave = JOptionPane.showInputDialog(null,
                "Digite a chave Pix de destino:", "Transferência Pix",
                JOptionPane.QUESTION_MESSAGE);
        if (entradaChave == null) {
            return;
        }

        int chavePixDestino;
        try {
            chavePixDestino = Integer.parseInt(entradaChave.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Digite uma chave Pix numérica válida.",
                    "Chave inválida", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Conta contaDestino = null;
        for (Conta conta : listaDeContas) {
            if (conta.getChavePix() == chavePixDestino) {
                contaDestino = conta;
                break;
            }
        }

        if (contaDestino == null) {
            JOptionPane.showMessageDialog(null, "Chave Pix não encontrada.",
                    "Transferência Pix", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (contaDestino == this) {
            JOptionPane.showMessageDialog(null, "Essa chave Pix pertence à sua conta.",
                    "Transferência Pix", JOptionPane.ERROR_MESSAGE);
            return;
        }

        contaDestino.tipo();
        String informacoesDestino = "Confirme os dados do destinatário:\n"
                + "Código: " + contaDestino.getnumero() + "\n"
                + "Nome: " + contaDestino.getCliente().getnome() + "\n"
                + "Chave Pix: " + contaDestino.getChavePix();
        int confirmarDestino = JOptionPane.showConfirmDialog(null, informacoesDestino,
                "Confirmar destinatário", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (confirmarDestino != JOptionPane.YES_OPTION) {
            return;
        }

        String entradaValor = JOptionPane.showInputDialog(null,
                "Digite o valor da transferência:", "Transferência Pix",
                JOptionPane.QUESTION_MESSAGE);
        if (entradaValor == null) {
            return;
        }

        double transferencia;
        try {
            transferencia = Double.parseDouble(entradaValor.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Digite um valor válido.",
                    "Valor inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (transferencia > 0 && transferencia <= this.getsaldo()) {
            this.setsacar(transferencia);
            contaDestino.setdepositar(transferencia);
            JOptionPane.showMessageDialog(null,
                    "Transferência realizada.\nSaldo atual: " + formatarSaldo(),
                    "Transferência Pix", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Valor inválido ou saldo insuficiente.",
                    "Transferência não realizada", JOptionPane.ERROR_MESSAGE);
        }
    }

}
