package classes;

public class menuTab {
    public int opcao;

    public void initialMenu(){
    do{
        System.out.println(
        """
        1 - Iniciar Jogo
        0 - Sair
                """ );
        Scan scan = new Scan();
        opcao = scan.nextInt();
        switch(opcao){
            case 1 -> System.out.println("Iniciando Jogo...");
            case 0 -> System.out.println("Saindo...");
            default -> System.out.println("Opção inválida!");
        }    
    }while(opcao != 0);
}
    public void iniciarJogo(){
        
    }
}
