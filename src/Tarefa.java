public class Tarefa {
    private int id;
    private String titulo;
    private String descricao;
    private String status;
    private String dataCriacao;
    private String dataConclusao;
    private int prioridade;
    
    // Construtor padrão
    public Tarefa() {
    }
    
    // Construtor com parâmetros
    public Tarefa(int id, String titulo, String descricao, String status, String dataCriacao, int prioridade) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = status;
        this.dataCriacao = dataCriacao;
        this.prioridade = prioridade;
        this.dataConclusao = "";
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(String dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public String getDataConclusao() { return dataConclusao; }
    public void setDataConclusao(String dataConclusao) { this.dataConclusao = dataConclusao; }
    
    public int getPrioridade() { return prioridade; }
    public void setPrioridade(int prioridade) { this.prioridade = prioridade; }
    
    @Override
    public String toString() {
        return "ID: " + id + " | Título: " + titulo + " | Status: " + status + " | Prioridade: " + prioridade;
    }
}