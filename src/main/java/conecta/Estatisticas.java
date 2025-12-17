
package conecta;
public class Estatisticas {
    private int danoRecebido, danoCausado, inimigosAbatidos, almasColetadas, mortes, usuarioId;
    private final int curaRealizada;
    public Estatisticas(int danoRecebido, int danoCausado, int curaRealizada, 
                        int inimigosAbatidos, int almasColetadas, int mortes) {
        this.danoRecebido = danoRecebido;
        this.danoCausado = danoCausado;
        this.curaRealizada = curaRealizada;
        this.inimigosAbatidos = inimigosAbatidos;
        this.almasColetadas = almasColetadas;
        this.mortes = mortes;
    }
    
    public int setCuraRealizada() {
        return curaRealizada;
    }
    
    public void setDanoCausado(int danoCausado) {
    this.danoCausado = danoCausado;
}
    public void setDanoRecebido(int danoRecebido) {
    this.danoRecebido = danoRecebido;
}
    
    public void setMortes(int mortes) {
    this.mortes = mortes;
}
    
    public void setAlmasColetadas(int almasColetadas) {
    this.almasColetadas = almasColetadas;
}

    // Getters

    public int getDanoRecebido() {
        System.out.println("DANO RECEBIDO EM ESTATISTICAS: "+danoRecebido);
        return danoRecebido;
    }
    
    public int getDanoCausado() {
        return danoCausado;
    }
    
    public int getCuraRealizada() {
        return curaRealizada;
    }
    
    public int getInimigosAbatidos() {
        return inimigosAbatidos;
    }
    
    public int getAlmasColetadas() {
        return almasColetadas;
    }
    
    public int getMortes() {
        return mortes;
    }
    
    public void incrementarInimigosAbatidos(){
        inimigosAbatidos++;
    }
    
    public void incrementarMortes() {
        mortes++;
    }
    
    public void setUsuarioId(int usuarioId) {
    this.usuarioId = usuarioId;
}
    
    public int getUsuarioId() {
    return usuarioId;
}
}

