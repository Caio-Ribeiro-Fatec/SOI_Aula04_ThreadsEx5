package controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class PingThreads extends Thread {
    private String servidor;
    private String nome;

    public PingThreads(String servidor, String nome) {
        this.servidor = servidor;
        this.nome = nome;
    }
    
    private String os() {
        return System.getProperty("os.name");
    }

	public void run() {
        try {
        	String os = os();
            if (!os.contains("Linux")) {
                System.out.println("Sistema operacional não é Linux.");
                return;
            }

            String cmd = "ping -4 -c 10 " + servidor;
            Process proc = Runtime.getRuntime().exec(cmd);
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(proc.getInputStream()));

            String linha;
            List<Double> tempos = new ArrayList<>();

            while ((linha = reader.readLine()) != null) {
                if (linha.contains("time=")) {
                    int idx = linha.indexOf("time=");
                    String parte = linha.substring(idx + 5);
                    String tempoStr = parte.split(" ")[0];
                    double tempo = Double.parseDouble(tempoStr);
                    tempos.add(tempo);

                    System.out.println(nome + " -> tempo: " + tempo + " ms");
                }
            }

            double soma = 0;
            for (double t : tempos) {
                soma += t;
            }
            double media = tempos.isEmpty() ? 0 : soma / tempos.size();

            System.out.println(nome + " -> Tempo médio: " + media + " ms");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
