
package objects;

import Entidades.Enemy;
import Entidades.Player;
import GameStates.Playing;
import Levels.Level;
import Levels.LevelManager;
import com.mycompany.plataformagame.Game;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import static utilz.Constants.ObjectConstants.*;
import utilz.LoadSave;

public class ObjectManager {
    private Playing playing;
    private LevelManager levelManager;
    private GameObject gameObject;
    private Spike spike;
    private SpikeEjector spikeEjector;
    private Torch torch;
    private Portal portal;
    private BufferedImage[] spikeImg;
    private BufferedImage[] spikeEjectorImg;
    private BufferedImage[] torchImg;
    private BufferedImage[] portalImg;
    private ArrayList<Spike> spikes;
    private ArrayList<SpikeEjector> spike_ejector;
    private ArrayList<Torch> torches;
    private ArrayList<Portal> portals;
    private Level currentLevel;
    
    public ObjectManager(Playing playing, LevelManager levelManager){
        this.playing = playing;
        this.levelManager = levelManager;
        loadSpikes();
        loadSpikeEjector();
        loadTorches();
        loadPortals();
    }
    
    public void checkSpikesTouched(Player p) {
    for (Spike s : spikes) {
        if (s.getHitbox().intersects(p.getHitbox())) {
            p.changeHealth(-200); // Causando 20 de dano ao jogador
            if (p.getHealth() > 0) {
                    p.setSpawn(levelManager.getCurrentLevel().getPlayerSpawn());
                }
        }
    }
}
    public void checkSpikesTouched(Enemy e) {
		for (Spike s : currentLevel.getSpikes())
			if (s.getHitbox().intersects(e.getHitbox()))
				e.hurt(200);
	}

    
    public void checkSpikeEjectorTouched(Player p) {
    for (SpikeEjector se : spike_ejector) {
        if (se.getHitbox().intersects(p.getHitbox())) {
            if (se.getAniIndex() >= 4 && se.getAniIndex() <= 17) {
                p.changeHealth(-100);
                if (p.getHealth() > 0) {
                    p.setSpawn(levelManager.getCurrentLevel().getPlayerSpawn());
                }
            }
        }
    }
}
    
    public void checkPortalTouched(Player p) {
    // Flag para verificar se o jogador está dentro do portal
    boolean isInPortal = false;

    // Verifique se o jogador está dentro de algum portal
    for (Portal pt : portals) {
        if (pt.getHitbox().intersects(p.getHitbox())) {
            isInPortal = true;  // Jogador está dentro do portal
            break;
        }
    }

    // Se o jogador estiver dentro do portal, inicia a cura
    if (isInPortal) {
        p.addHealthOverTime(200);  // Começa a aumentar a vida enquanto o jogador estiver em cima do portal
    } else {
        p.stopHealthOverTime();  // Se o jogador sair do portal, pare a cura
    }
}

    
    public void loadObjects(Level newLevel) {
        currentLevel = newLevel;
        spikes = newLevel.getSpikes();
        spike_ejector = newLevel.getSpikeEjector();
        torches = newLevel.getTorches();
        portals = newLevel.getPortals();
    }

    private void loadSpikes() {
        BufferedImage spikeSprite = LoadSave.GetSpriteAtlas(LoadSave.SPIKE_ATLAS);
        spikeImg = new BufferedImage[9];
        for(int i = 0; i < spikeImg.length; i++)
        spikeImg[i] = spikeSprite.getSubimage(32 * i, 0, 32, 16); // A altura é sempre a mesma (0), e a largura varia com base em i.        
    }
    
    private void loadSpikeEjector(){
    BufferedImage spikeEjectorSprite = LoadSave.GetSpriteAtlas(LoadSave.SPIKE_EJECTOR_ATLAS);
        spikeEjectorImg = new BufferedImage[19];       
            for(int i = 0; i < spikeEjectorImg.length; i++)
        spikeEjectorImg[i] = spikeEjectorSprite.getSubimage(16 * i, 0, 16, 32);
            
    }
    
    private void loadTorches() {
        BufferedImage torchSprite = LoadSave.GetSpriteAtlas(LoadSave.TORCH_SPRITE);
        torchImg = new BufferedImage[6];
        for(int i = 0; i < torchImg.length; i++)
        torchImg[i] = torchSprite.getSubimage(16 * i, 0, 16, 16); // A altura é sempre a mesma (0), e a largura varia com base em i.        
    }
    
    private void loadPortals() {
        BufferedImage portalSprite = LoadSave.GetSpriteAtlas(LoadSave.PORTAL_SPRITE);
        portalImg = new BufferedImage[9];
        for(int i = 0; i < portalImg.length; i++)
        portalImg[i] = portalSprite.getSubimage(28 * i, 0, 28, 41); // A altura é sempre a mesma (0), e a largura varia com base em i.        
    }
    
    public void update(){
        updateSpikes();
        updateSpikeEjectors();
        updateTorches();
        updatePortals();
    }
    
    public void draw(Graphics g, int xLvlOffset, int YLvlOffset){
        drawSpikes(g, xLvlOffset, YLvlOffset);
        drawSpikeEjector(g, xLvlOffset, YLvlOffset);
        drawTorches(g, xLvlOffset, YLvlOffset);
        drawPortals(g, xLvlOffset, YLvlOffset);
    }
    
    
    
    private void drawSpikes(Graphics g, int xLvlOffset, int YLvlOffset) {
    for (Spike spike : spikes) {
        g.drawImage(spikeImg[spike.getAniIndex()], 
            (int)(spike.getHitbox().x - spike.getxDrawOffset() - xLvlOffset),
            (int)(spike.getHitbox().y - spike.getyDrawOffset() - YLvlOffset),
            SPIKE_WIDTH, SPIKE_HEIGHT, null);
    }
}

private void drawSpikeEjector(Graphics g, int xLvlOffset, int YLvlOffset) {
    for (SpikeEjector spikeEjector : spike_ejector) {
        g.drawImage(spikeEjectorImg[spikeEjector.getAniIndex()], 
            (int)(spikeEjector.getHitbox().x - spikeEjector.getxDrawOffset() - xLvlOffset),
            (int)(spikeEjector.getHitbox().y - spikeEjector.getyDrawOffset() - YLvlOffset),
            SPIKE_EJECTOR_WIDTH, SPIKE_EJECTOR_HEIGHT, null);
    }
}

private void drawTorches(Graphics g, int xLvlOffset, int YLvlOffset) {
    for (Torch torch : torches) {
        g.drawImage(torchImg[torch.getAniIndex()], 
            (int)(torch.getHitbox().x - torch.getxDrawOffset() - xLvlOffset),
            (int)(torch.getHitbox().y - torch.getyDrawOffset() - YLvlOffset),
            TORCH_WIDTH * 2, TORCH_HEIGHT * 2, null);
    }
    
}

private void drawPortals(Graphics g, int xLvlOffset, int YLvlOffset) {
    for (Portal portal : portals) {
        g.drawImage(portalImg[portal.getAniIndex()], 
            (int)(portal.getHitbox().x - portal.getxDrawOffset() - xLvlOffset),
            (int)(portal.getHitbox().y - portal.getyDrawOffset() - YLvlOffset),
            PORTAL_WIDTH, PORTAL_HEIGHT, null);
        
        portal.drawHitbox(g, xLvlOffset, YLvlOffset);
    }
}

private void updateSpikes() {
    for (Spike spike : spikes) {
        spike.update();
    }
}

private void updateSpikeEjectors() {
    for (SpikeEjector spikeEjector : spike_ejector) {
        spikeEjector.update();
    }
}

private void updateTorches() {
    for (Torch torch : torches) {
        torch.update();
    }
}

private void updatePortals() {
    for (Portal portal : portals) {
        portal.update();
    }
}

}

    

