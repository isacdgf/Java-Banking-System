import javax.swing.JOptionPane;

public class ContaCorrente extends Conta {
    public ContaCorrente(int chavePix, String senha, Agencia agencia, Cliente titular) {
        super(chavePix, senha, agencia, titular);
    }

    @Override
    public void tipo() {
        JOptionPane.showMessageDialog(null, "Tipo da conta: corrente",
                "Tipo de conta", JOptionPane.INFORMATION_MESSAGE);
    }
}
