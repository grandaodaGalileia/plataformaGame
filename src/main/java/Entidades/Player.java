package Entidades;

import Audio.AudioPlayer;
import GameStates.GameStatistics;
import GameStates.Playing;
import Levels.Level;
import Levels.LevelManager;
import com.mycompany.plataformagame.Game;
import conecta.Estatisticas;
import conecta.conectar;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import javax.swing.Timer;
import static utilz.Constants.Directions.LEFT;
import static utilz.Constants.Directions.RIGHT;
import static utilz.Constants.Directions.UP;
import static utilz.Constants.PlayerConstants.DEATH_ANI;
import static utilz.Constants.PlayerConstants.ATTACK_1;
import static utilz.Constants.PlayerConstants.WALL_SLIDE;
import static utilz.Constants.PlayerConstants.BLOCK;
import static utilz.Constants.PlayerConstants.GetSpriteAmount;
import static utilz.Constants.PlayerConstants.IDLE;
import static utilz.Constants.PlayerConstants.RUN;
import static utilz.Constants.PlayerConstants.JUMP;
import static utilz.Constants.PlayerConstants.FALL;
import static utilz.Constants.PlayerConstants.CROUCH;
import static utilz.Constants.PlayerConstants.HIT;
import utilz.LoadSave;
import static utilz.HelpMetodo.*;

public class Player extends Entidade {

    private BufferedImage[][] animations;
    private int aniTick, aniSpeed = 25;
    private int pulosRestantes = 2;
    private boolean left, up, right, down, jump;
    private boolean moving = false, attacking = false, blocking = false, crouch = false, wall_sliding = false;
    private float playerSpeed = 0.75f * Game.SCALE;
    private int[][] lvlData;
    private float xDrawOffset = 22 * Game.SCALE; //setando a posição inicial do personagem em X na sprite(quantidade de pixels)
    private float yDrawOffset = 10 * Game.SCALE; //setando a posição inicial do personagem em Y na sprite(quantidade de pixels)

    //Pulo e Gravidade
    private float airSpeed = 0f;
    private float gravidade = 0.03f * Game.SCALE;
    private float jumpSpeed = -2.0f * Game.SCALE;
    private float fallSpeedAfterCollision = 0.2f * Game.SCALE;
    private float wallSlideFallSpeed = 0.8f * Game.SCALE; // Velocidade de queda reduzida durante wall slide
    private boolean noAr = false;
    private boolean pulando = false;
    private boolean landed = false;

    private boolean walkingSoundPlaying = false;
    private long lastStepTime = 0;
    private long stepInterval = 500; // Intervalo de 500ms entre passos
    private boolean isWalkingSoundPlaying = false;
    private boolean wallSlideSoundPlaying = false;
    
    private int levelIndex;
    //Barra de vida Imagem
    private BufferedImage statusBarImg;
    private int statusBarWidth = (int) (76 * Game.SCALE) * 2;
    private int statusBarHeight = (int) (19 * Game.SCALE) * 2;
    private int statusBarX = (int) (10 * Game.SCALE);
    private int statusBarY = (int) (10 * Game.SCALE);
    private int healthBarWidth = (int) (56.5 * Game.SCALE) * 2;
    private int healthBarHeight = (int) (4 * Game.SCALE) * 2;
    private int healthBarXStart = (int) (19 * Game.SCALE) * 2;
    private int healthBarYStart = (int) (8 * Game.SCALE) * 2;

    private BufferedImage soulIconImg;
    private int soulIconWidth = (int) (286 * Game.SCALE) / 20;
    private int soulIconHeight = (int) (409 * Game.SCALE) / 20;
    private int soulIconX = (int) (47 * Game.SCALE);
    private int soulIconY = (int) (38 * Game.SCALE);

    private boolean isHit = false; // Adicionando o estado de hit
    //vida maxima do personagem
    //atualização da vida, comçando com a vida maxima
    private int healthWidth = healthBarWidth; //variavel q vai atualizar o tamanho da barra conforme a vida do player atualiza
    private boolean invulnerable = false;  // novo campo para invulnerabilidade
    private long lastHitTime = 0;          // timestamp do último acerto
    private Timer healTimer; 
    //AttackBox
    private Rectangle2D.Float attackBox;

    private int flipX = 0;
    private int flipW = 1;

    private boolean attackChecked;
    private Playing playing;
    private LevelManager levelManager;
    private GameStatistics gameStatistics;
    private  Estatisticas estatisticas;
    private conectar dbConexao;
    private Game game;
    
    private int mortes = 0;

    public Player(float x, float y, int width, int height, Playing playing, Estatisticas estatisticas, Game game) { //setando o tamanho do personagem baseado na escala em Comprimento e Largura
        super(x, y, width, height);
        this.playing = playing;
        this.game = game;
        this.estatisticas = estatisticas;
        this.state = IDLE;
        this.walkSpeed = Game.SCALE * 1.0f;
        this.maxHealth = 200; //vida maxima do personagem
        this.currentHealth = maxHealth; //atualização da vida, comçando com a vida maxima
        gameStatistics = new GameStatistics();
        this.dbConexao = game.getDbConexao();
        carregarAnimacoes(); //inicia o metodo para carregar animações
        initHitbox(x, y, (int) (11 * Game.SCALE), (int) (23 * Game.SCALE)); //Setando onde a hitbox vai iniciar, no caso, utilizando a largura e alguta do personagem
        initAttackBox();
        nextLevel();
    }

    public void setSpawn(Point spawn) {
        this.x = spawn.x;
        this.y = spawn.y;
        hitbox.x = x;
        hitbox.y = y;
    }

    private void initAttackBox() {
        attackBox = new Rectangle2D.Float(x, y, (int) (63 * Game.SCALE), (int) (15 * Game.SCALE)); //hitbox de ataque do player
    }

    public void update() {
        updateHealthBar();

        if (currentHealth <= 0) {
            if (state != DEATH_ANI) {
                state = DEATH_ANI;
                aniTick = 0;
                aniIndex = 0;
                playing.setPlayerDying(true);
                
                this.estatisticas = dbConexao.obterEstatisticas(game.getUsuarioId());
            if (estatisticas != null) {
                estatisticas.incrementarMortes(); // Atualiza as mortes localmente
                dbConexao.atualizarEstatisticas(); // Atualiza no banco
            }
            
            
                playing.getGame().getAudioPlayer().playEffect(AudioPlayer.DEATH);
                playing.getGame().getAudioPlayer().stopEffect(AudioPlayer.STONE_WALK);
                playing.getGame().getAudioPlayer().stopEffect(AudioPlayer.WALL_SLIDE);

                if (!IsEntidadeOnFloor(hitbox, lvlData,levelIndex)) {
                    noAr = true;
                    airSpeed = 0;
                }

            } else if (aniIndex == GetSpriteAmount(DEATH_ANI) - 1 && aniTick >= aniSpeed - 1) {
                playing.setGameOver(true);
            } else {
                updateAnimationTick();
                if (noAr) {
                    if (CanMoveHere(hitbox.x, hitbox.y + airSpeed, hitbox.width, hitbox.height, lvlData, levelIndex)) {
                        hitbox.y += airSpeed;
                        airSpeed += gravidade;
                    }
                } else {
                    noAr = false;
                }
            }
            return; //sai do update pq nao há mais nada a atualizar porque o player morreu
        }

        updateAttackBox();
        
        if (invulnerable && (System.currentTimeMillis() - lastHitTime > 1000)) {  // 1 segundo de invulnerabilidade
            invulnerable = false;
        }
        
        if (state == HIT) {
            if (aniIndex <= GetSpriteAmount(HIT) - 1) {
                pushBack(pushBackDir, lvlData, 1.25f, levelIndex);
                updatePushBackDrawOffset();
            }
        } else {
            updatePos(); //Atualiza a posição do player na tela
        }
        if (moving) {
            checkInsideWater();
            checkSpikesTouched();
            checkSpikeEjectorTouched(); 
            checkPortalTouched();
        }

        if (attacking) {
            checkAttack();
        }
//            fallAudioCheck();

        updateAnimationTick(); //Atualiza as animações quando solicitado
        setAnimation();  //Seta as animações baseado na tecla e na chamada do Switchcase na Array
        
        if (wall_sliding) {
        if (!wallSlideSoundPlaying) { // Toca o som apenas se ele não estiver tocando
            playing.getGame().getAudioPlayer().playWallSlideEffectContinuous(AudioPlayer.WALL_SLIDE); 
            wallSlideSoundPlaying = true;
        }
    } else {
        if (wallSlideSoundPlaying) { // Para o som quando o wall slide termina
            playing.getGame().getAudioPlayer().stopEffect(AudioPlayer.WALL_SLIDE);
            wallSlideSoundPlaying = false;
        }
    }
        
        if(moving && IsEntidadeOnFloor(hitbox, lvlData, levelIndex)){
            if(!walkingSoundPlaying){
            playing.getGame().getAudioPlayer().playWalkEffectContinuous(AudioPlayer.STONE_WALK); 
            walkingSoundPlaying = true;
            }
    }else {
        if (walkingSoundPlaying) { // Para o som quando o wall slide termina
            playing.getGame().getAudioPlayer().stopEffect(AudioPlayer.STONE_WALK);
            walkingSoundPlaying = false;
        } 
        }
    }
    
    private void checkInsideWater() {
		if (IsEntityInWater(hitbox, playing.getLevelManager().getCurrentLevel().getLevelData())){
			changeHealth(-200);
                }
	}

    protected void checkSpikesTouched() {
        playing.checkSpikesTouched(this);
    }

    protected void checkSpikeEjectorTouched() {
        playing.checkSpikeEjectorTouched(this);
    }
    
    protected void checkPortalTouched() {
        playing.checkPortalTouched(this);
    }

    private void checkAttack() {
        if (attackChecked || aniIndex != 1) //checando o ataque somente quando attackChecked for true OU a animação estiver no index 1 da animação de ataque
        {
            return; //se ambos forem falsos, indicando que nao há ataque, sai do metodo
        }
        attackChecked = true;
        int enemyType = 0;

        playing.checkEnemyHit(attackBox, enemyType);
        playing.getGame().getAudioPlayer().playAttackSound();
    }

    private void updateAttackBox() { //metodo que faz com que a hitbox acompanhe o jogador quando ele virar para esquerda ou para a direita
        if (right) {
            attackBox.x = hitbox.x + (hitbox.width - 15) + (int) (Game.SCALE * 1);
        } else if (left) {
            attackBox.x = hitbox.x - hitbox.width - (int) (Game.SCALE * 45);
        }
        attackBox.y = hitbox.y + (Game.SCALE * 1);
    }

    private void updateHealthBar() {
        healthWidth = (int) ((currentHealth / (float) maxHealth) * healthBarWidth); //metodo que calcula o tamanho da vida do player
    }

    public void render(Graphics g, int lvlOffset, int yLvlOffset) {
        g.drawImage(animations[state][aniIndex], (int) (hitbox.x - xDrawOffset) - lvlOffset + flipX, (int) (hitbox.y - yDrawOffset + (int) (pushDrawOffset) - yLvlOffset), width * flipW, height, null); //desenhando o personagem baseado na posição inicial e usando a hitbox como parametro
//        drawHitbox(g, lvlOffset, yLvlOffset);
//        drawAttackBox(g, lvlOffset, yLvlOffset);
        drawUI(g);
    }

    private void drawAttackBox(Graphics g, int lvlOffsetX, int YlvlOffset) {
        g.setColor(Color.red);
        g.drawRect((int) attackBox.x - lvlOffsetX, (int) attackBox.y - YlvlOffset, (int) attackBox.width, (int) attackBox.height);
    }

    public void drawUI(Graphics g) {
        g.drawImage(statusBarImg, statusBarX, statusBarY, statusBarWidth, statusBarHeight, null);
        g.setColor(new Color(163, 56, 56));
        g.fillRect(healthBarXStart + statusBarX, healthBarYStart + statusBarY, healthWidth, healthBarHeight); //desenhando o retangulo da vida usando o statusbarX e Y como offset
        g.drawImage(soulIconImg, soulIconX, soulIconY, soulIconWidth, soulIconHeight, null);
    }

    private void updateAnimationTick() {
        aniTick++;
        if (aniTick >= aniSpeed) {
            aniTick = 0;
            aniIndex++;
            if (aniIndex >= GetSpriteAmount(state)) { // Ao fim de qualquer animação
                aniIndex = 0;
                if (state == ATTACK_1) {
                    attacking = false;
                    attackChecked = false;
                } else if (state == HIT) {
                    newState(IDLE);
                    airSpeed = 0f;
                    if (!isFloor(hitbox, 0, lvlData,levelIndex)) {
                        noAr = true;
                    }
                }
            }

        } else if (state == BLOCK && blocking) {
            int lastFrame = GetSpriteAmount(state) - 1;
            if (aniIndex >= lastFrame) {
                aniIndex = lastFrame;
            }
        }
    }

    private void setAnimation() {
        int startAni = state;

        if (state == HIT) {
            return;
        }

        if (moving) {
            state = RUN;
        } else {
            state = IDLE;
        }

        if (noAr) {
            if (airSpeed < 0) {
                state = JUMP;
            } else {
                state = FALL;
            }
        }

        if (crouch) {
            state = CROUCH;
        }

        if (attacking) {
            state = ATTACK_1;
            if (startAni != ATTACK_1) {
                aniIndex = 1;
                aniTick = 0;
                return;
            }
        }

        if (wall_sliding) {
            state = WALL_SLIDE;
        }

        if (blocking) {
            state = BLOCK;
        }

        if (startAni != state) {
            resetAniTick();
        }
    }

    private void resetAniTick() { //metodo para resetar as animações definindo o index da array como 0, ou seja, sem animações
        aniTick = 0;
        aniIndex = 0;
    }

    private void updatePos() {
        moving = false;
        updatePushBackDrawOffset();

        if (jump) {
            jump();
        }

        if (!noAr) {
            if ((!left && !right) || (right && left)) {
                return;
            }
        }

        float xSpeed = 0;

        if (left) {
            xSpeed -= playerSpeed;
            flipX = 135;
            flipW = -1;
        }
        if (right) {
            xSpeed += playerSpeed;
            flipX = 0;
            flipW = 1;
        }

        // Verifica se o personagem está no ar
        if (!noAr) {
            if (!IsEntidadeOnFloor(hitbox, lvlData,levelIndex)) {
                noAr = true;
                landed = false; // Marca que o jogador está no ar, permitindo o som de aterrissagem na próxima vez
            } else {
                resetNoAr(); // Restabelece as condições de pulo ao tocar o chão
            }
        }

        // Movimento no ar (pulo ou queda)
        if (noAr) {
            float currentFallSpeed = wall_sliding ? wallSlideFallSpeed : airSpeed; // Usa a velocidade reduzida se estiver wall sliding
            if (CanMoveHere(hitbox.x, hitbox.y + currentFallSpeed, hitbox.width, hitbox.height, lvlData, levelIndex)) {
                hitbox.y += currentFallSpeed;
                airSpeed += gravidade;

                // Atualiza a posição horizontal
                updateXPos(xSpeed);

                // Verifica se está tocando uma parede e ativa o wall slide
                boolean touchingWallRight = !CanMoveHere(hitbox.x + hitbox.width, hitbox.y, hitbox.width, hitbox.height, lvlData, levelIndex);
                boolean touchingWallLeft = !CanMoveHere(hitbox.x - hitbox.width, hitbox.y, hitbox.width, hitbox.height, lvlData, levelIndex);

                // Ativa o wall slide se estiver no ar e tocando uma parede
                if (airSpeed > 0 && (touchingWallRight || touchingWallLeft)) {
                    wall_sliding = true;
                    attacking = false;
                } else {
                    wall_sliding = false;
                }
            } else {
                hitbox.y = GetEntidadeYPosUnderRoofOrAboveFlor(hitbox, currentFallSpeed);
                if (airSpeed > 0) {
                    resetNoAr();
                    wall_sliding = false; // Desativa wall sliding ao tocar o chão
                } else {
                    airSpeed = fallSpeedAfterCollision;
                }
                updateXPos(xSpeed);
            }
        } else {
            wall_sliding = false; // Desativa wall sliding quando não estiver no ar
            updateXPos(xSpeed);
        }
        moving = true;

//    System.out.println("Posição em X: " + hitbox.x + "Posição em Y: " + hitbox.y);
    }


    private void jump() {
        if (pulosRestantes > 0 && !pulando) { // Permite o pulo se há pulos restantes e a tecla foi pressionada uma vez
            noAr = true;
            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.JUMP);
            airSpeed = jumpSpeed; // Aplica a velocidade de pulo
            pulosRestantes--; // Reduz a quantidade de pulos restantes
            pulando = true; // Marca que o jogador está pulando
            landed = false; // Reseta a marcação de aterrissagem ao iniciar um novo pulo
        }
    }

    private void resetNoAr() {
        noAr = false;
        airSpeed = 0;
        pulosRestantes = 2; // Reseta a quantidade de pulos ao tocar o chão
        pulando = false; // Permite que a tecla de pulo seja novamente utilizada

        if (!landed && pulosRestantes == 2) { // Verifica se está aterrisando e se é após o primeiro pulo
            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.SOFT_LAND);
            landed = true; // Marca que o jogador aterrissou
        }
    }

    private void updateXPos(float xSpeed) {
        if (CanMoveHere(hitbox.x + xSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData, levelIndex)) { //metodo para saber se é possivel o personagem andar baseado na hitbox e no lvlData que verifica as sprites
            hitbox.x += xSpeed;
        } else {
            hitbox.x = GetEntidadeXPosNextToWall(hitbox, xSpeed);
        }
    }

//    public void changeHealth(int value) {
//        currentHealth += value;
//
//        if (currentHealth <= 0) {
//            currentHealth = 0;
//            // gameOver();
//        } else if (currentHealth >= maxHealth) {
//            currentHealth = maxHealth;
//        }
//
//        if (value < 0) { // Se o jogador tomou dano
//            triggerHitAnimation();
//        }
//    }
    
    public void addHealthOverTime(int amount) {
    int targetHealth = Math.min(currentHealth + amount, maxHealth);
    int increment = 1;
    int delay = 10; 

    // Se já existir um timer, não se cria outro
    if (healTimer != null && healTimer.isRunning()) return;

    
    healTimer = new Timer(delay, e -> {
        if (currentHealth < targetHealth) {
            currentHealth += increment;
            if (currentHealth > targetHealth) {
                currentHealth = targetHealth; // Garante que a vida não passe do valor alvo
            }
            updateHealthBar(); // Atualiza a barra de vida conforme a vida atualiza
        } else {
            ((Timer) e.getSource()).stop(); // Para o timer quando atingir o valor alvo
        }
    });
    healTimer.start();
}
    
    public void stopHealthOverTime() {
    if (healTimer != null && healTimer.isRunning()) {
        healTimer.stop();
    }
}




    
    public void changeHealth(int value) {
    if (value < 0) {
        if (invulnerable) return;  // Se invulnerável, ignora o dano

        if (state == HIT) {
            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.DAMAGE_1);
            return;
        } else {
            newState(HIT);
            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.DAMAGE_1);
            invulnerable = true;
            lastHitTime = System.currentTimeMillis();
        }
    }
    currentHealth += value;
    currentHealth = Math.max(Math.min(currentHealth, maxHealth), 0);
}

    public void changeHealth(int value, Enemy e) {
        if (state == HIT) {
            return;
        }
        changeHealth(value);
        this.estatisticas = dbConexao.obterEstatisticas(game.getUsuarioId());
        if (estatisticas != null) {
        estatisticas.setDanoRecebido(estatisticas.getDanoRecebido() + value);
        dbConexao.atualizarEstatisticas();
    }
        pushBackOffsetDir = UP;
        pushDrawOffset = 0;

        if (e.getHitbox().x < hitbox.x) {
            pushBackDir = RIGHT;
        } else {
            pushBackDir = LEFT;
        }
    }

    public void kill() {
        currentHealth = 0;
    }

    private void carregarAnimacoes() {
        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.PLAYER_ATLAS); //carregando as animações

        animations = new BufferedImage[26][10]; //definindo o comprimento da array baseado na spritesheet
        for (int j = 0; j < animations.length; j++) {
            for (int i = 0; i < animations[j].length; i++) {
                animations[j][i] = img.getSubimage(i * 90, j * 37, 90, 37); //definindo o tamanho das sprites 
            }
        }
        statusBarImg = LoadSave.GetSpriteAtlas(LoadSave.STATUS_BAR);
        soulIconImg = LoadSave.GetSpriteAtlas(LoadSave.SOUL_ICON);
    }

    public void loadLvlData(int[][] lvlData) { //Carregando o metodo level para carregar o level
        this.lvlData = lvlData;
        if (lvlData == null) {
        System.out.println("Erro: lvlData é nulo ao carregar dados do nível no Player.");
        return; // Adicione este retorno para evitar exceções
    }

    if (!IsEntidadeOnFloor(hitbox, lvlData, levelIndex)) {
        noAr = true;
        System.out.println("LevelIndex: " + levelIndex);
    }
    }

    public void resetDirBooleans() { //metodo para resetar o movimento do personagem quando a tela é minimizada
        left = false;
        right = false;
        up = false;
        down = false;
    }

    public boolean isTouchingWall(float xSpeed) {
        float offset = Game.SCALE; // Ajuste pequeno para compensar velocidade lenta
        if (xSpeed > 0) {
            return !CanMoveHere(hitbox.x + xSpeed + offset, hitbox.y, hitbox.width, hitbox.height, lvlData, levelIndex);
        } else if (xSpeed < 0) {
            return !CanMoveHere(hitbox.x + xSpeed - offset, hitbox.y, hitbox.width, hitbox.height, lvlData, levelIndex);
        }
        return false;
    }
    
    public int nextLevel(){
        levelIndex = playing.getLevelManager().getCurrentLevelIndex();
        System.out.println("CurrentLevel: "+playing.getLevelManager().getCurrentLevelIndex());
        return levelIndex;
    }

    public float getX() {
        return x; // Retorna a posição X
    }

    public float getY() {
        return y; // Retorna a posição Y
    }

    public void setAttacking(boolean attacking) { //setando animação de ataque
        this.attacking = attacking;
    }

    public void setWall_sliding(boolean wall_sliding) { //setando animação de ataque
        this.wall_sliding = wall_sliding;
    }

    public void setBlocking(boolean blocking) { //setando animação de block
        this.blocking = blocking;
    }

    public boolean isLeft() { //Setando os getters and setters das booleans de movimentação
        return left;
    }

    public void setLeft(boolean left) { //Setando os getters and setters das booleans de movimentação
        this.left = left;
    }

    public boolean isUp() { //Setando os getters and setters das booleans de movimentação
        return up;
    }

    public void setUp(boolean up) { //Setando os getters and setters das booleans de movimentação
        this.up = up;
    }

    public boolean isRight() { //Setando os getters and setters das booleans de movimentação
        return right;
    }

    public void setRight(boolean right) { //Setando os getters and setters das booleans de movimentação
        this.right = right;
    }

    public boolean isDown() { //Setando os getters and setters das booleans de movimentação
        return down;
    }

    public void setDown(boolean down) { //Setando os getters and setters das booleans de movimentação
        this.down = down;
    }

    public void setJumping(boolean jump) {
        if (!jump) {
            pulando = false; // Reseta o estado de pulando quando a tecla é solta
        }
        this.jump = jump;
    }

    public void setCrouch(boolean crouch) { //setando animação de block
        this.crouch = crouch;
    }

    public int getHealth() {
        return currentHealth;
    }
    
    public int getCurrentLevelIndex(){
        return levelIndex;
    }
    
    public int getMortes() {
    return mortes;
}
    
    public GameStatistics getStatistics() {
        return game.getStatistics();
    }

    public void resetAll() {

        resetDirBooleans();
        noAr = false;
        blocking = false;
        moving = false;
        wall_sliding = false;
        walkingSoundPlaying = false;
        wallSlideSoundPlaying = false;
        invulnerable = false;
        state = IDLE;
        
        if(currentHealth == 0){
            currentHealth = maxHealth;
        }else if(currentHealth <= maxHealth){
            System.out.println("eNTROu no IF");
        }
        
        
        pushDrawOffset = 0;
        hitbox.x = x;
        hitbox.y = y;

        if (!noAr) {
            if (!IsEntidadeOnFloor(hitbox, lvlData,levelIndex)) {
                noAr = true;
            }
        }

    }
}
