public class Pessoa {
    private String nome;
    private String sobrenome;
    private int idade;
    private double altura;
    private double peso;
    private double imc;

    public Pessoa(){
        this.nome = "";
        this.sobrenome = "";
        this.idade = 0;
        this.altura = 0.00;
        this.peso = 0.00;
    }
    public Pessoa(String nome, String sobrenome, int idade, double altura, double peso){
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getSobrenome(){
        return this.sobrenome;
    }
    public void setSobrenome(String sobrenome){
        this.sobrenome = sobrenome;
    }
    public int getIdade(){
        return this.idade;
    }
    public void setIdade(int idade){
        this.idade = idade;
    }
    public double getAltura(){
        return this.altura;
    }
    public void setAltura(double altura){
        this.altura = altura;
    }
    public double getPeso(){
        return this.peso;
    }
    public void setPeso(double peso){
        this.peso = peso;
    }
    public double getIMC(){
        return this.imc;
    }


    public void CalculaIMC(){
        double calc = 0;
        calc = this.peso/(this.altura*this.altura);
        this.imc = calc;
    }

    public String InformaObesidade(){
        if(this.imc<18.5){
            return "Abaixo do peso";
        }
        else if(this.imc>=18.5 && this.imc<=24.9){
            return "Peso normal";
        }
        else if(this.imc>=25 && this.imc<=29.9){
            return "Sobrepeso";
        }
        else if(this.imc>=30 && this.imc<=34.9){
            return "Obesidade grau 1";
        }
        else if(this.imc>=35 && this.imc<=39.9){
            return "Obesidade grau 2";
        }
        else if(this.imc>=40){
            return "Obesidade grau 3";
        }
        return "erro";
    }
}


