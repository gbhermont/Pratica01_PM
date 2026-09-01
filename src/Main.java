void main() {
    Scanner input = new Scanner(System.in);

    String nome;
    int idade;
    double coragem;
    double inteligencia;
    double ambicao;
    double lealdade;
    String casa;
    int i = 1;
    while (i!=0) {
        System.out.println("Informe seu nome: ");
        nome = input.nextLine();
        System.out.println("Informe sua idade: ");
        idade = input.nextInt();
        System.out.println("Informe sua coragem: ");
        coragem = input.nextDouble();
        System.out.println("Informe sua inteligência: ");
        inteligencia = input.nextDouble();
        System.out.println("Informe sua ambicao: ");
        ambicao = input.nextDouble();
        System.out.println("Informe sua lealdade: ");
        lealdade = input.nextDouble();

        Aluno obj1 = new Aluno(nome, idade, coragem, inteligencia, ambicao, lealdade);
        casa = obj1.calcularCasa();
        System.out.println("Você pertence a casa: " + casa);

        System.out.println("Deseja continuar? Digite 0 para sair e qualquer outro número para continuar: ");
        i = input.nextInt();
        input.nextLine(); //perguntar prof sobre
    }
}
