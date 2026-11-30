package br.edu.achadosperdidos.view;

import br.edu.achadosperdidos.dao.ObjetoDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.SQLException;

public class TelaPrincipal extends JFrame {

    private final Color AZUL = new Color(25, 45, 85);
    private final Color AZUL_CLARO = new Color(55, 105, 190);
    private final Color FUNDO = new Color(243, 246, 251);
    private final Color TEXTO = new Color(40, 50, 65);
    private final Color CINZA = new Color(115, 125, 140);

    private final JTextField txtDescricao = new JTextField(20);
    private final JTextField txtCategoria = new JTextField(15);
    private final JTextField txtLocal = new JTextField(15);

    private final JComboBox<String> cmbTipo =
            new JComboBox<>(new String[]{"Perdido", "Encontrado"});

    private final JLabel lblContagem = new JLabel("0 registros");

    private final DefaultTableModel modeloTabela =
            new DefaultTableModel(
                    new String[]{"Tipo", "Descrição", "Categoria", "Local", "ID"},
                    0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable tabela = new JTable(modeloTabela);
    private final ObjetoDAO dao = new ObjetoDAO();

    public TelaPrincipal() {
        setTitle("Achados & Perdidos");
        setSize(1120, 700);
        setMinimumSize(new Dimension(950, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        montarTela();
        carregarRegistros();
    }

    private void montarTela() {
        JPanel raiz = new JPanel(new BorderLayout(0, 0));
        raiz.setBackground(FUNDO);
        setContentPane(raiz);

        raiz.add(criarCabecalho(), BorderLayout.NORTH);

        JPanel conteudo = new JPanel(new BorderLayout(20, 0));
        conteudo.setBackground(FUNDO);
        conteudo.setBorder(BorderFactory.createEmptyBorder(24, 26, 20, 26));

        conteudo.add(criarFormulario(), BorderLayout.WEST);
        conteudo.add(criarTabela(), BorderLayout.CENTER);

        raiz.add(conteudo, BorderLayout.CENTER);

        JLabel rodape = new JLabel("  SISTEMA DE CONTROLE DE OBJETOS");
        rodape.setFont(new Font("SansSerif", Font.PLAIN, 11));
        rodape.setForeground(CINZA);
        rodape.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));
        raiz.add(rodape, BorderLayout.SOUTH);
    }

    private JPanel criarCabecalho() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AZUL);
        header.setBorder(BorderFactory.createEmptyBorder(24, 30, 24, 30));

        JPanel identidade = new JPanel();
        identidade.setOpaque(false);
        identidade.setLayout(new BoxLayout(identidade, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Achados & Perdidos");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 27));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("Gestão inteligente de objetos e ocorrências");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(195, 210, 235));

        identidade.add(titulo);
        identidade.add(Box.createVerticalStrut(6));
        identidade.add(subtitulo);

        JPanel status = new JPanel();
        status.setOpaque(false);
        status.setLayout(new BoxLayout(status, BoxLayout.Y_AXIS));

        JLabel labelTotal = new JLabel("TOTAL REGISTRADO");
        labelTotal.setForeground(new Color(190, 205, 230));
        labelTotal.setFont(new Font("SansSerif", Font.BOLD, 10));
        labelTotal.setAlignmentX(Component.RIGHT_ALIGNMENT);

        lblContagem.setForeground(Color.WHITE);
        lblContagem.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblContagem.setAlignmentX(Component.RIGHT_ALIGNMENT);

        status.add(labelTotal);
        status.add(Box.createVerticalStrut(5));
        status.add(lblContagem);

        header.add(identidade, BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        return header;
    }

    private JPanel criarFormulario() {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(300, 0));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 231, 239)),
                BorderFactory.createEmptyBorder(22, 20, 20, 20)
        ));

        JLabel titulo = new JLabel("Novo registro");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setForeground(TEXTO);

        JLabel descricaoCard = new JLabel("Preencha os dados do objeto");
        descricaoCard.setFont(new Font("SansSerif", Font.PLAIN, 12));
        descricaoCard.setForeground(CINZA);

        card.add(titulo);
        card.add(Box.createVerticalStrut(5));
        card.add(descricaoCard);
        card.add(Box.createVerticalStrut(24));

        card.add(criarLabel("Tipo de ocorrência"));
        estilizarCombo(cmbTipo);
        card.add(cmbTipo);
        card.add(Box.createVerticalStrut(16));

        card.add(criarLabel("Descrição do objeto"));
        estilizarCampo(txtDescricao, "Ex.: Mochila preta");
        card.add(txtDescricao);
        card.add(Box.createVerticalStrut(16));

        card.add(criarLabel("Categoria"));
        estilizarCampo(txtCategoria, "Ex.: Acessórios");
        card.add(txtCategoria);
        card.add(Box.createVerticalStrut(16));

        card.add(criarLabel("Local"));
        estilizarCampo(txtLocal, "Ex.: Bloco A - Sala 12");
        card.add(txtLocal);
        card.add(Box.createVerticalStrut(24));

        JButton btnCadastrar = criarBotao("Cadastrar objeto", AZUL_CLARO, Color.WHITE);
        JButton btnLimpar = criarBotao("Limpar campos", new Color(239, 243, 248), TEXTO);
        JButton btnExcluir = criarBotao("Excluir selecionado", new Color(255, 240, 240), new Color(185, 55, 55));

        btnCadastrar.addActionListener(e -> cadastrar());
        btnLimpar.addActionListener(e -> limpar());
        btnExcluir.addActionListener(e -> excluir());

        card.add(btnCadastrar);
        card.add(Box.createVerticalStrut(10));
        card.add(btnLimpar);
        card.add(Box.createVerticalStrut(10));
        card.add(btnExcluir);
        card.add(Box.createVerticalGlue());

        return card;
    }

    private JPanel criarTabela() {
        JPanel painel = new JPanel(new BorderLayout(0, 14));
        painel.setBackground(FUNDO);

        JPanel topo = new JPanel(new BorderLayout());
        topo.setOpaque(false);

        JLabel titulo = new JLabel("Objetos registrados");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setForeground(TEXTO);

        JLabel descricao = new JLabel("Consulte os itens cadastrados no sistema");
        descricao.setFont(new Font("SansSerif", Font.PLAIN, 12));
        descricao.setForeground(CINZA);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(5));
        textos.add(descricao);

        topo.add(textos, BorderLayout.WEST);
        painel.add(topo, BorderLayout.NORTH);

        tabela.setRowHeight(38);
        tabela.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setAutoCreateRowSorter(true);
        tabela.setShowVerticalLines(false);
        tabela.setShowHorizontalLines(true);
        tabela.setGridColor(new Color(235, 239, 244));
        tabela.setIntercellSpacing(new Dimension(0, 1));
        tabela.setSelectionBackground(new Color(220, 233, 250));
        tabela.setSelectionForeground(TEXTO);

        tabela.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        tabela.getTableHeader().setBackground(new Color(239, 243, 248));
        tabela.getTableHeader().setForeground(new Color(65, 78, 98));
        tabela.getTableHeader().setPreferredSize(new Dimension(0, 40));
        tabela.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean selected,
                    boolean focus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, selected, focus, row, column);

                if (!selected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                    c.setForeground(TEXTO);
                }

                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        };

        for (int i = 0; i < tabela.getColumnCount(); i++) {
            tabela.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        // O ID é mantido para operações, mas não exibido ao usuário.
        tabela.removeColumn(tabela.getColumnModel().getColumn(4));

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(225, 231, 239)));
        scroll.getViewport().setBackground(Color.WHITE);

        painel.add(scroll, BorderLayout.CENTER);
        return painel;
    }

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(new Color(65, 78, 98));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 7, 0));
        return label;
    }

    private void estilizarCampo(JTextField campo, String dica) {
        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campo.setForeground(TEXTO);
        campo.setPreferredSize(new Dimension(250, 40));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 223, 233)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        campo.setToolTipText(dica);
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void estilizarCombo(JComboBox<String> combo) {
        combo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setForeground(TEXTO);
        combo.setPreferredSize(new Dimension(250, 40));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        combo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private JButton criarBotao(String texto, Color fundo, Color corTexto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("SansSerif", Font.BOLD, 12));
        botao.setForeground(corTexto);
        botao.setBackground(fundo);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setPreferredSize(new Dimension(250, 42));
        botao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        botao.setAlignmentX(Component.LEFT_ALIGNMENT);
        return botao;
    }

    private void carregarRegistros() {
        modeloTabela.setRowCount(0);

        try {
            for (Object[] registro : dao.listar()) {
                modeloTabela.addRow(registro);
            }
            lblContagem.setText(modeloTabela.getRowCount() + " registros");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar registros do banco:\n" + e.getMessage(),
                    "Erro de conexão",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cadastrar() {
        String descricao = txtDescricao.getText().trim();
        String categoria = txtCategoria.getText().trim();
        String local = txtLocal.getText().trim();
        String tipo = cmbTipo.getSelectedItem().toString();

        if (descricao.length() < 3 || categoria.isEmpty() || local.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos. A descrição deve ter pelo menos 3 caracteres.",
                    "Validação",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            dao.inserir(tipo, descricao, categoria, local);
            carregarRegistros();

            JOptionPane.showMessageDialog(
                    this,
                    "Objeto cadastrado e salvo no banco de dados com sucesso!",
                    "Cadastro realizado",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limpar();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível salvar no banco:\n" + e.getMessage(),
                    "Erro ao cadastrar",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void excluir() {
        int linhaSelecionada = tabela.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um objeto na tabela para excluir.",
                    "Nenhuma seleção",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int linhaModelo = tabela.convertRowIndexToModel(linhaSelecionada);
        long id = Long.parseLong(
                modeloTabela.getValueAt(linhaModelo, 4).toString()
        );

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir este registro?",
                "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            dao.excluir(id);
            carregarRegistros();

            JOptionPane.showMessageDialog(
                    this,
                    "Registro excluído do banco de dados.",
                    "Exclusão realizada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpar() {
        txtDescricao.setText("");
        txtCategoria.setText("");
        txtLocal.setText("");
        cmbTipo.setSelectedIndex(0);
        txtDescricao.requestFocus();
    }
}