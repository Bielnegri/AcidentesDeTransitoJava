import java.io.IOException;
import java.util.Scanner;

public class ClassePrincipal {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        Estatisticas[] stats = null;
        Metodos m = new Metodos();
        
        int opc = 0;
        
        while(opc!=9){
            System.out.println("Escolha uma opção: \n1-Cadastro Estatística \n2-Consulta por Quantidade de Acidentes \n3-Consulta por Estatística de Acidentes \n4-Cidade com acidentes acima da média \n9-Finaliza");
            opc = sc.nextInt();
            switch (opc) {
                case 1:
                    System.out.println("Quantas cidades serão cadastradas?");
                    int cidades = sc.nextInt();
                    stats = new Estatisticas[cidades];
                    stats = m.CadastrarEstatistica(stats, cidades);
                    break;
                case 2:
                    m.QuantidadeAcidentes(stats);
                break;
                case 3:
                    m.MaiorMenorAcidentes(stats);
                break;
                case 4:
                    m.AcidentesAcimaMedia(stats);
                break;
                case 9:
                    System.out.println("Fim!");
                break;
                default:
                    System.out.println("Valor Inválido");
                break;
            }
        }
        sc.close();
    }
}
