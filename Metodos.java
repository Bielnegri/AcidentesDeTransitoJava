import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Metodos {
    public Estatisticas[] CadastrarEstatistica(Estatisticas[] stats, int cidades) throws IOException{
        Scanner sc = new Scanner(System.in);
        String file = "Estatísticas.txt";
        BufferedWriter gravador = new BufferedWriter(new FileWriter(file));

        for(int i=0; i<cidades; i++){
            stats[i] = new Estatisticas();
        }
        
        for(int i=0; i<cidades; i++){
            System.out.println("Insira o código da cidade:");
            stats[i].CodigoCidade = sc.nextInt();
            gravador.write(Integer.toString(stats[i].CodigoCidade));
            gravador.newLine();
            System.out.println("Insira o nome da cidade:");
            stats[i].NomeCidade = sc.next();
            gravador.write(stats[i].NomeCidade);
            gravador.newLine();
            System.out.println("Insira a quantidade de acidentes da cidade:");
            stats[i].QtdAcidentes = sc.nextInt();
            gravador.write(Integer.toString(stats[i].QtdAcidentes));
            gravador.newLine();
        }
        System.out.println("Registro gravado com sucesso!");
        gravador.close();
        return stats;
    }

    public void LerEstatisticas(Estatisticas[] stats) throws IOException{
        String file = "Estatísticas.txt";
        BufferedReader leitor = new BufferedReader(new FileReader(file));

       for (int i=0; i<stats.length; i++) {
            stats[i].CodigoCidade = Integer.parseInt(leitor.readLine());
            stats[i].NomeCidade = leitor.readLine();
            stats[i].QtdAcidentes = Integer.parseInt(leitor.readLine());
            i++;
        }
        leitor.close();
    }

    public void QuantidadeAcidentes(Estatisticas[] stats) throws IOException{
        LerEstatisticas(stats);

        for (int i=0; i<stats.length; i++) {
            if(stats[i].QtdAcidentes > 100 && stats[i].QtdAcidentes < 500){
                System.out.println("Cidades com nº de acidentes maiores que 100 e menores que 500");
                System.out.println(stats[i].CodigoCidade + " " + stats[i].NomeCidade + " acidentes: " + stats[i].QtdAcidentes);  
            }
        }
    }

    public void MaiorMenorAcidentes(Estatisticas[] stats) throws IOException{
        Estatisticas maior = new Estatisticas();
        Estatisticas menor = new Estatisticas();

        LerEstatisticas(stats);

        for (int i=0; i<stats.length; i++) {
            if(i == 0){
                maior = stats[i];
                menor = stats[i];
            }
            if(stats[i].QtdAcidentes > maior.QtdAcidentes){
                maior = stats[i];
            }
            if(stats[i].QtdAcidentes < maior.QtdAcidentes){
                menor = stats[i];
            }
        }
        System.out.println("Cidade com maior nº de acidentes:");
        System.out.println(maior.CodigoCidade + " " + maior.NomeCidade + " acidentes: " + maior.QtdAcidentes); 
        System.out.println("Cidade com menor nº de acidentes:");
        System.out.println(menor.CodigoCidade + " " + menor.NomeCidade + " acidentes: " + menor.QtdAcidentes);  
    }

    public void AcidentesAcimaMedia(Estatisticas[] stats) throws IOException{
        double mediaAc = 0;

        LerEstatisticas(stats);

        for (int i=0; i<stats.length; i++) {
            mediaAc = mediaAc + stats[i].QtdAcidentes;
        }

        mediaAc = mediaAc / stats.length;
        for (int i=0; i<stats.length; i++) {
            if(stats[i].QtdAcidentes >= mediaAc){
                System.out.println("Cidades com nº de acidentes acima da média (" + mediaAc + "):");
                System.out.println(stats[i].CodigoCidade + " " + stats[i].NomeCidade + " acidentes: " + stats[i].QtdAcidentes);  
            }
        }
    }
}

