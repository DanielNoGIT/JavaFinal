package controller;

import model.Cliente;
import model.Loja;
import model.Pedido;
import model.Produto;
import exception.EstoqueInsuficienteException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

public class LojaController {

    private Loja loja;

    // --- Componentes da Aba PRODUTOS ---
    @FXML private TextField txtNomeProduto;
    @FXML private TextField txtPrecoProduto;
    @FXML private TextField txtEstoqueProduto;
    
    @FXML private TableView<Produto> tabelaProdutos;
    @FXML private TableColumn<Produto, Integer> colId;
    @FXML private TableColumn<Produto, String> colNome;
    @FXML private TableColumn<Produto, Double> colPreco;
    @FXML private TableColumn<Produto, Integer> colEstoque;

    // --- Componentes da Aba LOGS ---
    @FXML private TextArea logTextArea;

    // --- Inicialização ---
    @FXML
    public void initialize() {
        this.loja = new Loja("TechStore GUI");
        carregarDadosIniciais();

        // Configurar as colunas da tabela para lerem os atributos da classe Produto
        // O nome dentro das aspas deve ser IGUAL ao nome do atributo em Produto.java
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));
        colEstoque.setCellValueFactory(new PropertyValueFactory<>("estoque"));

        // Carrega a tabela assim que abre
        atualizarTabela();
        
        logTextArea.appendText("Sistema iniciado. Acesse a aba 'Produtos' para cadastrar.\n");
    }

    // --- MÉTODOS DE AÇÃO (Eventos) ---

    /**
     * Método que demonstra VALIDAÇÃO DE DADOS e TRATAMENTO DE EXCEÇÃO
     * Requisito para o Relatório 3
     */
    @FXML
    private void handleCadastrarProduto() {
        try {
            // 1. Captura os dados crus da interface
            String nome = txtNomeProduto.getText();
            String precoTexto = txtPrecoProduto.getText();
            String estoqueTexto = txtEstoqueProduto.getText();

            // 2. VALIDAÇÃO 1: Campos vazios
            if (nome.isEmpty() || precoTexto.isEmpty() || estoqueTexto.isEmpty()) {
                mostrarAlerta(AlertType.WARNING, "Campos Vazios", "Por favor, preencha todos os campos do produto.");
                return; // Para a execução aqui
            }

            // 3. TRATAMENTO DE EXCEÇÃO DE FORMATO (NumberFormatException)
            // Se o usuário digitar "abc" no preço, o Double.parseDouble vai falhar.
            double preco = Double.parseDouble(precoTexto.replace(",", ".")); // Aceita virgula ou ponto
            int estoque = Integer.parseInt(estoqueTexto);

            // 4. VALIDAÇÃO 2: Regra de Negócio (Valores negativos)
            if (preco < 0 || estoque < 0) {
                mostrarAlerta(AlertType.ERROR, "Dados Inválidos", "Preço e Estoque não podem ser negativos.");
                return;
            }

            // 5. Se chegou aqui, tudo está válido! Salva na Loja.
            int novoId = loja.listarProdutos().size() + 1;
            Produto novoProduto = new Produto(novoId, nome, preco, estoque);
            loja.adicionarProduto(novoProduto);

            // Feedback visual
            atualizarTabela();
            limparCampos();
            mostrarAlerta(AlertType.INFORMATION, "Sucesso", "Produto cadastrado com sucesso!");

        } catch (NumberFormatException e) {
            // Captura erro se digitar letras em campos numéricos
            mostrarAlerta(AlertType.ERROR, "Erro de Formato", "Os campos Preço e Estoque devem conter apenas números.\nErro técnico: " + e.getMessage());
        } catch (Exception e) {
            mostrarAlerta(AlertType.ERROR, "Erro Inesperado", e.getMessage());
        }
    }

    // --- Métodos Antigos (Mantidos para compatibilidade) ---

    @FXML
    private void handleListarEstoque() {
        logTextArea.appendText("\n📦 ESTOQUE ATUAL (Via Log):\n");
        for (Produto p : loja.listarProdutos()) {
            logTextArea.appendText(p.toString() + "\n");
        }
    }

    @FXML
    private void handleProcessarPedido() {
        // Lógica antiga de simulação...
        try {
            Cliente c1 = loja.buscarCliente(1);
            if(c1 == null) { logTextArea.appendText("Erro: Cliente teste não encontrado.\n"); return; }
            
            Pedido pedido = loja.criarPedido(c1);
            if (!loja.listarProdutos().isEmpty()) {
                pedido.adicionarItem(loja.listarProdutos().get(0), 1); // Pega o primeiro produto
                loja.processarPedido(pedido);
                logTextArea.appendText("✅ Pedido simulado processado.\n");
                atualizarTabela(); // Atualiza tabela pois o estoque mudou!
            } else {
                logTextArea.appendText("⚠️ Nenhum produto para pedir.\n");
            }
        } catch (EstoqueInsuficienteException e) {
            mostrarAlerta(AlertType.ERROR, "Estoque Insuficiente", e.getMessage());
            logTextArea.appendText("❌ " + e.getMessage() + "\n");
        }
    }

    // --- MÉTODOS AUXILIARES ---

    private void atualizarTabela() {
        // Converte a lista da Loja para uma lista que o JavaFX entende (ObservableList)
        ObservableList<Produto> dadosTabela = FXCollections.observableArrayList(loja.listarProdutos());
        tabelaProdutos.setItems(dadosTabela);
        tabelaProdutos.refresh();
    }

    private void limparCampos() {
        txtNomeProduto.clear();
        txtPrecoProduto.clear();
        txtEstoqueProduto.clear();
        txtNomeProduto.requestFocus();
    }

    private void mostrarAlerta(AlertType tipo, String titulo, String mensagem) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    private void carregarDadosIniciais() {
        loja.adicionarProduto(new Produto(1, "Notebook Dell", 3500.00, 5));
        loja.adicionarProduto(new Produto(2, "Mouse Gamer", 120.00, 10));
        loja.cadastrarCliente(new Cliente(1, "Cliente Teste", "teste@email.com", "Rua X"));
    }
}