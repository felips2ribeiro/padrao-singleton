package config;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testando Singleton (Configuração do Sistema) ===\n");

        ConfiguracaoSistema config1 = ConfiguracaoSistema.getInstance();
        config1.setNomeUsuario("Gohan");
        config1.setIdioma("Português");

        System.out.println("Config 1: " + config1.getNomeUsuario() + " - " + config1.getIdioma());

        // Pegando a instância novamente em outra variável
        ConfiguracaoSistema config2 = ConfiguracaoSistema.getInstance();
        System.out.println("Config 2 (antes de mudar): " + config2.getNomeUsuario() + " - " + config2.getIdioma());

        config2.setIdioma("Inglês");

        System.out.println("\nApós mudar na Config 2:");
        System.out.println("Config 1: " + config1.getNomeUsuario() + " - " + config1.getIdioma());
        System.out.println("Config 2: " + config2.getNomeUsuario() + " - " + config2.getIdioma());

        if (config1 == config2) {
            System.out.println("\nSucesso: 'config1' e 'config2' são a mesma instância!");
        }
    }
}
