import java.util.ArrayList;
import javax.swing.JOptionPane;

public class main {
    private static final ArrayList<Conta> ListaDeContas = new ArrayList<>();
    private static final ArrayList<Cliente> ListaDeClientes = new ArrayList<>();
    private static boolean sistemaAtivo = true;

    private static String pedirTexto(String mensagem) {
        return JOptionPane.showInputDialog(null, mensagem, "Banco da Praça",
                JOptionPane.QUESTION_MESSAGE);
    }

    private static Integer pedirInteiro(String mensagem) {
        while (true) {
            String entrada = pedirTexto(mensagem);
            if (entrada == null) {
                return null;
            }

            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Digite um número inteiro válido.",
                        "Entrada inválida", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static Double pedirValor(String mensagem) {
        while (true) {
            String entrada = pedirTexto(mensagem);
            if (entrada == null) {
                return null;
            }

            try {
                return Double.parseDouble(entrada.trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Digite um valor válido.",
                        "Entrada inválida", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void mostrarMenuPrincipal() {
        Object[] opcoes = {"Cadastrar", "Entrar", "Sair"};
        int escolha = JOptionPane.showOptionDialog(null,
                "Bem-vindo ao Banco da Praça. O que deseja fazer?",
                "Banco da Praça", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);

        switch (escolha) {
            case 0:
                criarConta();
                break;
            case 1:
                entrarNaConta();
                break;
            default:
                sistemaAtivo = false;
                JOptionPane.showMessageDialog(null, "Aplicação encerrada.",
                        "Banco da Praça", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private static void criarConta() {
        String nome;
        while (true) {
            nome = pedirTexto("Digite o nome do cliente:");
            if (nome == null) {
                return;
            }
            nome = nome.trim();
            if (!nome.isEmpty()) {
                break;
            }
            JOptionPane.showMessageDialog(null, "O nome não pode ficar vazio.",
                    "Entrada inválida", JOptionPane.ERROR_MESSAGE);
        }

        int chavePix;
        while (true) {
            Integer entrada = pedirInteiro("Digite uma chave Pix única com 5 dígitos:");
            if (entrada == null) {
                return;
            }
            chavePix = entrada;

            boolean chaveJaExiste = false;
            for (Conta conta : ListaDeContas) {
                if (conta.getChavePix() == chavePix) {
                    chaveJaExiste = true;
                    break;
                }
            }

            if (chavePix < 10000 || chavePix > 99999) {
                JOptionPane.showMessageDialog(null, "A chave Pix deve ter exatamente 5 dígitos.",
                        "Chave inválida", JOptionPane.ERROR_MESSAGE);
            } else if (chaveJaExiste) {
                JOptionPane.showMessageDialog(null, "Essa chave Pix já está cadastrada.",
                        "Chave existente", JOptionPane.ERROR_MESSAGE);
            } else {
                break;
            }
        }

        String senha = pedirTexto("Crie uma senha:");
        if (senha == null || senha.isEmpty()) {
            return;
        }

        String confirmacaoSenha = pedirTexto("Confirme a senha:");
        if (confirmacaoSenha == null) {
            return;
        }
        if (!senha.equals(confirmacaoSenha)) {
            JOptionPane.showMessageDialog(null, "As senhas não coincidem. Tente cadastrar novamente.",
                    "Senhas diferentes", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Object[] tiposConta = {"Conta corrente", "Conta poupança"};
        int tipoEscolhido = JOptionPane.showOptionDialog(null,
                "Escolha o tipo da conta:", "Tipo de conta",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, tiposConta, tiposConta[0]);
        if (tipoEscolhido < 0) {
            return;
        }

        Cliente novoCliente = new Cliente(nome);
        Agencia agenciaDoBanco = new Agencia(1234);
        Conta novaConta;
        if (tipoEscolhido == 1) {
            novaConta = new ContaPoupanca(chavePix, senha, agenciaDoBanco, novoCliente);
        } else {
            novaConta = new ContaCorrente(chavePix, senha, agenciaDoBanco, novoCliente);
        }

        novoCliente.setConta(novaConta);
        ListaDeClientes.add(novoCliente);
        ListaDeContas.add(novaConta);

        JOptionPane.showMessageDialog(null,
                "Conta cadastrada com sucesso!\nNúmero da conta: " + novaConta.getnumero()
                        + "\nChave Pix: " + novaConta.getChavePix(),
                "Cadastro concluído", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void entrarNaConta() {
        if (ListaDeContas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ainda não há contas cadastradas.",
                    "Nenhuma conta", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Integer numeroConta = pedirInteiro("Digite o número da conta:");
        if (numeroConta == null) {
            return;
        }

        Conta contaAtual = null;
        for (Conta conta : ListaDeContas) {
            if (conta.getnumero() == numeroConta) {
                contaAtual = conta;
                break;
            }
        }

        if (contaAtual == null) {
            JOptionPane.showMessageDialog(null, "Conta não encontrada.",
                    "Falha no login", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String senhaDigitada = pedirTexto("Digite a senha:");
        if (senhaDigitada == null) {
            return;
        }
        if (!contaAtual.getsenha().equals(senhaDigitada)) {
            JOptionPane.showMessageDialog(null, "Senha incorreta.",
                    "Falha no login", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(null, "Login realizado com sucesso.",
                "Bem-vindo", JOptionPane.INFORMATION_MESSAGE);
        menuDaConta(contaAtual);
    }

    private static void menuDaConta(Conta contaAtual) {
        Object[] opcoes = {
            "Consultar saldo", "Sacar", "Recarga de celular", "Depositar",
            "Transferir por Pix", "Trocar de conta", "Sair do aplicativo"
        };

        while (sistemaAtivo) {
            int escolha = JOptionPane.showOptionDialog(null,
                    "Selecione uma operação para a conta " + contaAtual.getnumero() + ":",
                    "Menu da conta", JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);

            switch (escolha) {
                case 0:
                    contaAtual.tipo();
                    contaAtual.getconsultar_saldo();
                    break;
                case 1:
                    contaAtual.tipo();
                    realizarSaque(contaAtual);
                    break;
                case 2:
                    contaAtual.tipo();
                    realizarRecarga(contaAtual);
                    break;
                case 3:
                    contaAtual.tipo();
                    realizarDeposito(contaAtual);
                    break;
                case 4:
                    contaAtual.transferirPix(ListaDeContas);
                    break;
                case 5:
                    return;
                default:
                    sistemaAtivo = false;
                    JOptionPane.showMessageDialog(null, "Aplicação encerrada.",
                            "Banco da Praça", JOptionPane.INFORMATION_MESSAGE);
                    return;
            }
        }
    }

    private static void realizarSaque(Conta conta) {
        Double valor = pedirValor("Quanto deseja sacar?");
        if (valor == null) {
            return;
        }
        if (valor > 0 && valor <= conta.getsaldo()) {
            conta.setsacar(valor);
            JOptionPane.showMessageDialog(null, "Saque realizado.\nSaldo atual: " + conta.formatarSaldo(),
                    "Saque", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Valor inválido ou saldo insuficiente.",
                    "Saque não realizado", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void realizarRecarga(Conta conta) {
        Double valor = pedirValor("Digite o valor da recarga de celular:");
        if (valor == null) {
            return;
        }
        if (valor > 0 && valor <= conta.getsaldo()) {
            conta.setrecarga(valor);
            JOptionPane.showMessageDialog(null, "Recarga realizada.\nSaldo atual: " + conta.formatarSaldo(),
                    "Recarga", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Valor inválido ou saldo insuficiente.",
                    "Recarga não realizada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void realizarDeposito(Conta conta) {
        Double valor = pedirValor("Quanto deseja depositar?");
        if (valor == null) {
            return;
        }
        if (valor > 0) {
            conta.setdepositar(valor);
            JOptionPane.showMessageDialog(null, "Depósito realizado.\nSaldo atual: " + conta.formatarSaldo(),
                    "Depósito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Digite um valor maior que zero.",
                    "Depósito não realizado", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        while (sistemaAtivo) {
            mostrarMenuPrincipal();
        }
    }
}
