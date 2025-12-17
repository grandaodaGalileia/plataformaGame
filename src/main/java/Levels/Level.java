
package Levels;

import Entidades.DarkShooter;
import Entidades.CagedShocker;
import Entidades.DarkWarden;
import Entidades.Enemy;
import Environment.environmentManager;
import Environment.environmentObjects;
import GameStates.Playing;
import GameStates.SoulCounter;
import com.mycompany.plataformagame.Game;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import objects.GameObject;
import objects.Portal;
import objects.Spike;
import objects.SpikeEjector;
import objects.Torch;
import utilz.HelpMetodo;
import static utilz.HelpMetodo.GetCagedShocker;
import static utilz.HelpMetodo.GetLevelData;
import static utilz.HelpMetodo.GetDarkShooter;
import static utilz.HelpMetodo.GetDarkWarden;
import static utilz.HelpMetodo.GetPlayerSpawn;

public class Level {
    
    private Playing playing;
    private int finalPointX;
    private int finalPointY;
    private BufferedImage img;
    private int[][] lvlData;
    private ArrayList<DarkShooter> DarkShooters;
    private ArrayList<CagedShocker> CagedShockers;
    private ArrayList<DarkWarden> DarkWardens;
    private ArrayList<Spike> spikes;
    private ArrayList<SpikeEjector> spike_ejector;
    private ArrayList<Torch> torches;
    private ArrayList<Portal> portals;
    private ArrayList<environmentObjects> objects;
    private Point playerSpawn;
    
    private int lvlTilesWide; //pegando a quantidade de blocos disponiveis no mapa
    private int maxTilesOffset; //calculo quantidade de blocos não visiveis que serão carregados
    private int maxLvlOffsetX; //transformando a quantidade de blocos em pixels
    
    private int lvlTilesHigh; // Pegando a quantidade de blocos disponíveis em altura
    private int maxTilesOffsetY; 
    private int maxLvlOffsetY; // Garantir que não seja negativo
   
    
    public Level(BufferedImage img, int finalPointX, int finalPointY){
        this.img = img;
        createLevelData();
        createEnemies();
        createSpikes();
        createSpikeEjector();
        createTorches();
        createPortals();
        createObjects();
        calcLvlOffsets();
        calcPlayerSpawn();
        this.finalPointX = finalPointX;
        this.finalPointY = finalPointY;
    }
    
    private void createObjects() {
    objects = HelpMetodo.GetEnvironmentObjects(img);
}

    
    private void createSpikes(){
        spikes = HelpMetodo.GetSpikes(img);
    }
    
    private void createSpikeEjector(){
        spike_ejector = HelpMetodo.GetSpikeEjector(img);
    }
    
    private void createTorches(){
        torches = HelpMetodo.GetTorches(img);
    }
    
    private void createPortals(){
        portals = HelpMetodo.GetPortals(img);
    }
    
    private void calcPlayerSpawn(){
        playerSpawn = GetPlayerSpawn(img);
    }
    
    private void createLevelData(){
        lvlData = GetLevelData(img);
    }
    
    private void createEnemies(){
        DarkShooters = GetDarkShooter(img);
        CagedShockers = GetCagedShocker(img);
        DarkWardens = GetDarkWarden(img);
    }
    
    private void calcLvlOffsets(){
        lvlTilesWide = img.getWidth();
        
        
        maxTilesOffset = lvlTilesWide - Game.TILES_IN_WIDHT;
        maxLvlOffsetX = Game.TILES_SIZE * maxTilesOffset;
        
        lvlTilesHigh = img.getHeight(); // Pegando a quantidade de blocos disponíveis em altura
        maxTilesOffsetY = lvlTilesHigh - Game.TILES_IN_HEIGHT; 
        maxLvlOffsetY = maxTilesOffsetY * Game.TILES_SIZE; // Garantir que não seja negativo
    }
    
    public int getSpriteIndex(int x, int y){ //Array para mapear as sprites
        return lvlData[y][x];
    }
    
    public int[][] getLevelData(){ //metodo para o código saber qual level do jogo ele esta
        return lvlData;
    }
    
    public int getLvlOffsetX(){
    return maxLvlOffsetX;
    }
    
    public int getLvlOffsetY(){
    return maxLvlOffsetY;
    }
    
    public ArrayList<DarkShooter> getDarkShooters(){
        return DarkShooters;
    }
    
    public ArrayList<CagedShocker> getCagedShockers(){
        return CagedShockers;
    }
    
    public ArrayList<DarkWarden> getDarkWardens(){
        return DarkWardens;
    }
    
    public int getFinalPointX() {
        return finalPointX;
    }

    public int getFinalPointY() {
        return finalPointY;
    }
    
    public Point getPlayerSpawn(){
        return playerSpawn;
    }
    
    public ArrayList<Spike> getSpikes(){
        return spikes;
    }
    
    public ArrayList<SpikeEjector> getSpikeEjector(){
        return spike_ejector;
    }
    
    public ArrayList<Torch> getTorches(){
        return torches;
    }
    
    public ArrayList<Portal> getPortals(){
        return portals;
    }
    
    public ArrayList<environmentObjects> getObjects() {
        return objects;
    }
    
    public int getHeight() {
    return lvlData.length * Game.TILES_SIZE; // altura total do nível
}

    
}
