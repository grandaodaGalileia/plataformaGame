
package Audio;

import java.io.IOException;
import java.net.URL;
import java.util.Random;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class AudioPlayer {
    
    public static int MENU_1 = 0;
    public static int LVL1_ST = 1;
    public static int LVL1_ATMOS = 2;
    public static int LVL2_ST = 3;
    public static int LVL2_ATMOS = 4;
    public static int LVL3_ST = 5;
    public static int LVL3_ATMOS = 6;
    public static int LVL4_ST = 7;
    public static int LVL4_ATMOS = 8;
    public static int BOSS_BATTLE = 9;
    
    
    public static int STONE_WALK = 0;
    public static int JUMP = 1;
    public static int FALLING = 2;
    public static int SOFT_LAND = 3;
    public static int WALL_JUMP = 4;
    public static int WALL_SLIDE = 5;
    public static int DAMAGE_1 = 6;
    public static int DEATH = 7;
    public static int ENEMY_DEATH = 8;
    
    public static int UI_CLICK = 9;
    
    public static int SHOOTER_ATTACK = 10;
    public static int SHOOTER_MISS_ATTACK = 11;
    public static int SHOOTER_HIT_01 = 12;
    public static int SHOOTER_HIT_02 = 13;
    public static int SHOOTER_HIT_03 = 14;
    
    public static int WARDEN_HIT_01 = 15;
    public static int WARDEN_ATK_01 = 16;
    
    public static int CAGED_HIT_01 = 17;
    public static int CAGED_MISS_ATK1 = 18;
    public static int CAGED_MISS_ATK2 = 19;
    public static int CAGED_ATK1 = 20;
    public static int CAGED_ATK2 = 21;
    
    
    public static int ATTACK_0 = 22;
    public static int ATTACK_1 = 23;
    public static int ATTACK_2 = 24;
    public static int ATTACK_3 = 25;
    public static int ATTACK_4 = 26;
    public static int ATTACK_5 = 27;
    public static int ATTACK_6 = 28;
    public static int ATTACK_7 = 29;
    
    private Clip[] songs, effects;
    private int currentSongId, currentEffectId;
    private float volume = 0.9f;
    private boolean songMute, effectMute;
    private Random rand = new Random();
    private Random rand2 = new Random();
    private Random rand3 = new Random();
    private Random rand4 = new Random();
    
    public AudioPlayer(){
        loadSongs();
        loadEffects();
        playSong(MENU_1);
    }
    
    private Clip getClip(String name){
    URL url = getClass().getResource("/Audio/" + name + ".wav");
    
    if (url == null) {
        System.err.println("Arquivo não encontrado: " + name);
        return null; // Retorna null se o arquivo não for encontrado
    }
    
    AudioInputStream audio;
    
        try {
            audio = AudioSystem.getAudioInputStream(url);
            Clip c = AudioSystem.getClip();
            c.open(audio);
            return c;
            
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
        return null;
    }

    private void loadSongs(){
        String[] names ={"menu_ST","lvl1_ST","lvl1_atmos","lvl2_ST","lvl2_atmos","lvl3_ST","lvl3_atmos","lvl4_ST","lvl4_atmos","boss_battle"};
        songs = new Clip[names.length];
        for(int i = 0; i < songs.length; i++)
            songs[i] = getClip(names[i]);
    }
    
    private void loadEffects(){
        String[] effectNames ={"hero_run_footsteps_stone","jump","falling","hero_land_soft","hero_wall_jump","hero_wall_slide","damage1","death1","enemy_death_sword","ui_option_click",
            "darkShooter_attack","darkShooter_attack","Shooter_hit_01","Shooter_hit_02","Shooter_hit_03","darkW_hit","Warden_Atk1","caged_hit","CagedMissAtk_1","CagedMissAtk_2","cagedShocker_Att1",
            "cagedShocker_Att2","sword_0","sword_1","sword_2","sword_3","sword_4","sword_5","sword_6","sword_7"};
        
        effects = new Clip[effectNames.length];
        for(int i = 0; i < effects.length; i++)
            effects[i] = getClip(effectNames[i]);
        
        updateEffectsVolume();
    }
    
    
    
    public void setLevelSong(int lvlIndex){
        stopAllSongs(); // Para todas as músicas que podem estar tocando
        
        switch(lvlIndex){
            case 0:
                playSong(LVL1_ST);
                playSong(LVL1_ATMOS);
                break;
            case 1:
                playSong(LVL2_ST);
                playSong(LVL2_ATMOS);
                break;
            case 2:
                playSong(LVL3_ST);
                playSong(LVL3_ATMOS);
                break;
            case 3:
                playSong(LVL4_ST);
                playSong(LVL4_ATMOS);
                break;
    }
    }
    
        
    public void playSong(int song){
        stopSong();
        
        currentSongId = song;
        updateSongVolume();
        songs[currentSongId].setMicrosecondPosition(0);
        songs[currentSongId].loop(Clip.LOOP_CONTINUOUSLY);
    }
    
    public void stopAllSongs() {
    for (Clip song : songs) {
        if (song != null && song.isRunning()) {
            song.stop();
        }
    }
}
    
    public void stopSong(){
        if(songs[currentSongId].isActive())
            songs[currentSongId].stop();
    }
    
    public void lvlCompleted(){
        stopSong();
    }
    
    public void playCagedMissAttackSound(){
        int startCagedMiss = 18;
        startCagedMiss += rand3.nextInt(2);
        playEffect(startCagedMiss);
    }

    public void playCagedAttackSound(){
        int startCaged = 20;
        startCaged += rand2.nextInt(2);
        playEffect(startCaged);
    }
    
    public void playAttackSound(){
        int start = 22;
        start += rand.nextInt(8);
        playEffect(start);
    }
    
    public void playShooterDmgSound(){
        int startShooterDmg = 12;
        startShooterDmg += rand4.nextInt(3);
        playEffect(startShooterDmg);
    }
    
    public void playWallSlideEffectContinuous(int effect) {
        currentEffectId = effect;
        effects[currentEffectId].setMicrosecondPosition(0);
        effects[currentEffectId].loop(Clip.LOOP_CONTINUOUSLY);
    
}
    
    public void playWalkEffectContinuous(int effect) {
        currentEffectId = effect;
        effects[currentEffectId].setMicrosecondPosition(0);
        effects[currentEffectId].loop(Clip.LOOP_CONTINUOUSLY);
}
    
    public void playEffect(int effect){
        effects[effect].setMicrosecondPosition(0);
        effects[effect].start();
    }
    
    public void stopEffect(int effect){
        if (effects[effect] != null && effects[effect].isRunning()) {
        effects[effect].setMicrosecondPosition(0);
        effects[effect].stop();
    }
    }

    
    private void updateSongVolume(){
    FloatControl gainControl = (FloatControl)songs[currentSongId].getControl(FloatControl.Type.MASTER_GAIN);
    float range = gainControl.getMaximum() - gainControl.getMinimum();
    float gain = (range * volume) + gainControl.getMinimum(); // Multiplicamos por volume
    gain = Math.min(gain, gainControl.getMaximum()); // Garante que o ganho não ultrapasse o máximo
    gainControl.setValue(gain);
}

    private void updateEffectsVolume(){
    for(Clip c : effects){
        FloatControl gainControl = (FloatControl)c.getControl(FloatControl.Type.MASTER_GAIN);
        float range = gainControl.getMaximum() - gainControl.getMinimum();
        float gain = (range * volume) + gainControl.getMinimum(); // Multiplicamos por volume
        gain = Math.min(gain, gainControl.getMaximum()); // Garante que o ganho não ultrapasse o máximo
        gainControl.setValue(gain);
    }
}

    
    
}

