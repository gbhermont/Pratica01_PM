void main() {
    Scanner input = new Scanner(System.in);

    String nome;
    String sobrenome;
    int idade;
    double altura;
    double peso;
    double imc;
    String faixaCorporal;

    System.out.println("Informe seu nome: ");
    nome = input.nextLine();
    System.out.println("Informe seu sobrenome: ");
    sobrenome = input.nextLine();
    System.out.println("Informe sua idade: ");
    idade = input.nextInt();
    System.out.println("Informe sua altura: ");
    altura = input.nextDouble();
    System.out.println("Informe seu peso: ");
    peso = input.nextDouble();


    Pessoa obj1 = new Pessoa(nome, sobrenome, idade, altura, peso);

    obj1.CalculaIMC();
    imc = obj1.getIMC();
    faixaCorporal = obj1.InformaObesidade();

    System.out.println("Olá " + nome + " " + sobrenome + ", seu IMC é de " + imc);
    System.out.println("Sua faixa corporal é de: "+ faixaCorporal);
}
