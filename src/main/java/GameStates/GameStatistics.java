
package GameStates;

import conecta.Estatisticas;

public class GameStatistics {
    private int danoRecebido;
    private int danoCausado;
    private int curaRealizada;
    private int inimigosAbatidos;
    private int almasColetadas;
    private int mortes;
    private int totalDeaths;
    
    private Estatisticas estatisticas;
    public GameStatistics() {
        estatisticas = new Estatisticas(danoRecebido,danoCausado,curaRealizada,inimigosAbatidos,almasColetadas,mortes); // Inicializa o objeto Estatisticas
    }
    
    // Getters e Setters
    public void registrarDanoRecebido(int valor) { danoRecebido += valor; }
    public void registrarDanoCausado(int valor) { danoCausado += valor; }
    public void registrarCura(int valor) { curaRealizada += valor; }
    public void registrarInimigoAbatido() { inimigosAbatidos++; }
    public void registrarAlmaColetada() { almasColetadas++; }
    public void registrarMorte() { mortes++; }

    public int getDanoRecebido() { return danoRecebido; }
    public int getDanoCausado() { return danoCausado; }
    public int getCuraRealizada() { return curaRealizada; }
    public int getInimigosAbatidos() { return inimigosAbatidos; }
    public int getAlmasColetadas() { return almasColetadas; }
    public int getMortes() { return mortes; }
    
    public void addDeath() {
        estatisticas.incrementarMortes(); // Atualiza as mortes
        mortes++;
    }
    
    public Estatisticas getEstatisticas() {
        return estatisticas;
    }

}
