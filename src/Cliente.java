public class Cliente {

    private String nome;
    private String email;
    private String telefone; 
    private String motivoContato;
    private String dataConsulta;

    // Construtor para inicializar os dados do cliente
    public Cliente(String nome, String email, String telefone) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        // Inicialização padrão para motivoContato e dataConsulta
        this.motivoContato = "não definido";
        this.dataConsulta = "sem agendamento";
    }

    // Getters and Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getMotivoContato() {
        return motivoContato;
    }

    public void setMotivoContato(String motivoContato) {
        this.motivoContato = motivoContato;
    }

    public String getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(String dataConsulta) {
        this.dataConsulta = dataConsulta;
    }


}
