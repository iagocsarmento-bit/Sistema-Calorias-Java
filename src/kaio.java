import java.sql.Connection; // É possivel a comunuicação entre o java  e o BD
import java.sql.DriverManager; /* pois é o gerenciador de serviços, responsável por localizar o drive(arquivo .jar), além de autenticar as credencias de acesso 
                                e estabelecer a conexão logica entre a  aplicação java e o servidor de banco de dados.*/ 

import java.sql.PreparedStatement; //É uma interface q executa consultas SQL
import java.sql.SQLException;// Permite que o programa identifique erros, exatamente oq deu errado.
import java.util.ArrayList;
import java.util.Scanner;

public class kaio {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        String Adicionar = "N"; 
        double carboidratos;
        double proteinas;
        double gorduras;
        double calorias;

        // Configurações do Banco de Dados/acesso ao banco de dados
        String url = "jdbc:mysql://localhost:3306/alimetacao"; /*url de conexão com o banco de dados,
                                                                jdbc:mysql://: Protocolo de comunicação, mostra que estamos usando o driver JDBC para MySQL, idioma que o programa vai falar
                                                                localhost:3306: Significa que o banco está no seu próprio computador
                                                                3306: Porta logica, serve para identificar qual serviço/programa deve receber os dados que chegam no computador

/alimetacao: nome exato do banco de dados criado;
 */
        String usuario = "root"; // 	IDENTIFICADOR DE USUARIO:
        String senha = "!142328"; // 	CHAVE DE AUTENTIÇÃO

        ArrayList<String> pratos = new ArrayList<>(); // lista para guardar pratos

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha)) { //connection, faz a conexão com o banco de dados
            System.out.println(" Conexão com o banco realizada com sucesso!");      // DriverManager.getConnection, abre a conexão com o banco de dados.

            do {
                System.out.println("Informe o nome do prato:");
                String nomePrato = leitor.nextLine();

                System.out.println("Informe quantas gramas de carboidratos: ");
                double gramas1 = leitor.nextDouble();
                leitor.nextLine(); 

                System.out.println("Informe quantas gramas de proteinas: ");
                double gramas2 = leitor.nextDouble();
                leitor.nextLine(); 

                System.out.println("Informe quantas gramas de gorduras: ");
                double gramas3 = leitor.nextDouble();
                leitor.nextLine(); 

                // Cálculos
                carboidratos = gramas1 * 4;
                proteinas = gramas2 * 4;
                gorduras = gramas3 * 9;
                calorias = carboidratos + proteinas + gorduras;

                // Salvar no Banco
                String sql = "INSERT INTO pratos (nome, calorias) VALUES (?, ?)"; // SQL para inserir dados na tabela 'pratos'
                try (PreparedStatement stmt = conexao.prepareStatement(sql)) { // PreparedStatement, serve para executar comandos SQL de forma segura.
                    stmt.setString(1, nomePrato);
                    stmt.setDouble(2, calorias);
                    stmt.executeUpdate(); // java salva no sql
                    System.out.println("Prato salvo no banco!");
                } catch (SQLException e) { // trata erros do banco.
                    System.out.println(" Erro ao salvar prato: " + e.getMessage());
                }

                // Adiciona na lista
                pratos.add(nomePrato + " | Calorias: " + calorias);

                System.out.println("Deseja informar outro prato? (S/N)");
                Adicionar = leitor.nextLine();

            } while (Adicionar.equalsIgnoreCase("S"));

        } catch (SQLException e) {
            System.out.println(" Erro de conexão: " + e.getMessage());
        }

        System.out.println("\n--- Lista de pratos cadastrados ---");
        for (String p : pratos) { // usa o for para mostrar os pratos cadastrados, o for vai na  lista de pratos e mostra cada prato com suas calorias.
            System.out.println(p);
        }

        leitor.close();
    } 
} 