import java.util.Scanner;

public class AvaliacaoA1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
       
        // entrada de dados
        System.out.println("Informe o nome do profissional: ");
        String nome = sc.nextLine();

        System.out.println("Informe o cargo ocupado (Cientista, Engenheiro, Zelador, Administrativo: ");
        String cargo = sc.nextLine();

        System.out.println("Informe seu nivel de acesso(1 a 10): ");
        int nivelAcesso = sc.nextInt();

        System.out.println("Informe o nivel de sigilo da area que deseja entrar(1 a 10): " );
        int nivelSigilo = sc.nextInt();
        
        
        // saida de dados
        if(nivelAcesso < 1 || nivelAcesso > 10){
            System.out.println("Erro: Nível de acesso inválido !");
        }
        
        else if(nivelAcesso >= nivelSigilo){
            int conta = nivelAcesso - nivelSigilo;
            System.out.println("\nACESSO PERMITIDO !");
            System.out.println("\nNome do profissional: "+nome+"\n\nArea em que trabalha: "+cargo);
            System.out.println("\nSaldo da autoridade: "+conta);

        }
        
        else if(nivelAcesso < 3 && nivelSigilo > 7){
            System.out.println("\n\nNome do profissional: "+nome+"\n\nACESSO NEGADO !");
            System.out.println("\nALERTA: Tentativa de acesso indevida detectada!\n");
        }
        else{
            
            System.out.println("Acesso negado !");
            
        }
        
    }
}
