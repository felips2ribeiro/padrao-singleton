package config;

public class ConfiguracaoSistema {

    private ConfiguracaoSistema() {};
    private static ConfiguracaoSistema instance = new ConfiguracaoSistema();

    public static ConfiguracaoSistema getInstance() {
        return instance;
    }

    private String nomeUsuario;
    private String idioma;

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
}
