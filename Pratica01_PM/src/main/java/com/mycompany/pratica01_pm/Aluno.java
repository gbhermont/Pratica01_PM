public class Aluno {
    private String nome;
    private int idade;
    private double coragem;
    private double inteligencia;
    private double ambicao;
    private double lealdade;
    private String casa;
    
    public Aluno(String nome, int idade, double coragem, double inteligencia, double ambicao, double lealdade){
        this.nome = nome;
        this.idade = idade;
        this.coragem = coragem;
        this.inteligencia = inteligencia;
        this.ambicao = ambicao;
        this.lealdade = lealdade;
    }
    
    public Aluno(){
        this.nome = "";
        this.idade = 0;
        this.coragem = 0.0;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

  
    public int getIdade() {
        return idade;
    }


    public void setIdade(int idade) {
        this.idade = idade;
    }


    public double getCoragem() {
        return coragem;
    }

 
    public void setCoragem(double coragem) {
        this.coragem = coragem;
    }


    public double getInteligencia() {
        return inteligencia;
    }


    public void setInteligencia(double inteligencia) {
        this.inteligencia = inteligencia;
    }


    public double getAmbicao() {
        return ambicao;
    }


    public void setAmbicao(double ambicao) {
        this.ambicao = ambicao;
    }


    public double getLealdade() {
        return lealdade;
    }

    public void setLealdade(double lealdade) {
        this.lealdade = lealdade;
    }

    public String getCasa() {
        return casa;
    }
       
    public void exibirInformacoes(){
        if(!this.casa.equals("")){
            System.out.println("Nome: "+ this.nome + " Idade: " + this.idade + " Coragem: " + this.coragem + " Inteligência: " + this.inteligencia + " Ambição: " + this.ambicao + " Lealdade: " + this.lealdade + " Casa: " + this.casa);
        }
        else{
            System.out.println("Nome: "+ this.nome + " Idade: " + this.idade + " Coragem: " + this.coragem + " Inteligência: " + this.inteligencia + " Ambição: " + this.ambicao + " Lealdade: " + this.lealdade + " Casa: ainda não definida");
        }
        
    }
}
    