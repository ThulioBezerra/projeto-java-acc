package classes;

public class menuTab {
    public int opcao;
    public int[][] tab = new int[8][8];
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
    public void montarTabuleiro(){
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                if(i % 2 == 0){
                    if(j % 2 == 0){
                        tab[i][j] = 1;
                    }else{
                        tab[i][j] = 0; 
                    }
            }
        }
    }

}
}
