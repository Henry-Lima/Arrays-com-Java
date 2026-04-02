import java.util.Scanner;

public class programa {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nome = new String[5];
        double[] nota = new double[5];
        
    
        for(int i = 0; i < 5; i++) {
            
            System.out.println("Digite o nome do aluno: ");
            nome[i] = sc.nextLine();
            
            System.out.println("Digite a nota do aluno: ");
            nota[i] = sc.nextDouble();
            sc.nextLine();
        }
        
        
        
        maiorNota(nome, nota);
        menorNota(nome, nota);
        aprovado(nome, nota);
        media(nota);
    
        
        sc.close();
    }
    
    public static void maiorNota(String[] nome, double[] nota) {
        double maior = nota[0];
        int indice = 0;
        
        for(int i = 1; i< nota.length; i++) {
            if(nota[i] > maior) {
                maior = nota[i];
                indice = i;
            }
        }
        
        System.out.println("Maior nota: " + maior + " - Aluno: " + nome[indice]);
    }
    
    public static void menorNota(String[] nome, double[] nota) {
        double menor = nota[0];
        int indice = 0;
        
        for(int i = 1; i < nota.length; i++ ) {
            if(nota[i] < menor) {
                menor = nota[i];
                indice = i;
            }
        }
        
        System.out.println("Menor nota: " + menor + " - Aluno: " + nome[indice]);
    }
    
    public static void aprovado(String[] nome, double[] nota) {
        for(int i = 0; i < nota.length; i++ ) {
            if(nota[i] >= 7) {
                System.out.println("O aluno " + nome[i] + " foi aprovado com a nota " + nota[i]);
            } else {
                System.out.println("O aluno " + nome[i] + " foi reprovado com a nota " + nota[i]);
        }        
    
        }
    
    }
    
    public static void media(double[] nota) {
        double smt = 0;
        double media; 
        for(int i = 0; i < 5; i++) {
            smt = smt + nota[i];
        } 
        
        media = (smt / nota.length);
        
        System.out.println("A media de nota dos alunos é: " + media);
    }
    
    
}