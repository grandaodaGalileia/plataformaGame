
package Entidades;
import Audio.AudioPlayer;
import GameStates.Playing;
import GameStates.SoulCounter;
import com.mycompany.plataformagame.Game;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import static utilz.Constants.EnemyConstants.*;
import static utilz.HelpMetodo.*;
import static utilz.Constants.Directions.*;


public abstract class Enemy extends Entidade {
    
    protected int aniIndex, enemyState, enemyType;
    protected int aniTick, aniSpeed = 25;
    protected boolean firstUpdate = true;
    protected float gravidade = 0.04f * Game.SCALE; 
    protected int walkDir = RIGHT;
    protected int tileY;
    protected float attackDistance = Game.TILES_SIZE * 2;
    protected float DarkShooterAttackDistance = Game.TILES_SIZE * 2;
    protected float CagedShockerAttackDistance = Game.TILES_SIZE * 2;
    protected float DarkWardenAttackDistance = (int)(Game.TILES_SIZE * 1.5);
    protected boolean active = true;
    protected boolean attackChecked;
    protected boolean attackChecked2;
    protected boolean missSoundPlayed;
    protected boolean missSoundPlayed2;
    protected boolean missShooterSound;
    protected boolean hitboxActive = true;
    private SoulCounter soulCounter;
    private Playing playing;
    private DarkShooter darkShooter;
    private AudioPlayer audioPlayer;
    
    public Enemy(float x, float y, int width, int height, int enemyType) {
        super(x, y, width, height);
        this.enemyType = enemyType;
        
        initHitbox(x,y,width,height);
        maxHealth = GetMaxHealth(enemyType);
        currentHealth = maxHealth;
        walkSpeed = Game.SCALE * 0.35f;
        
    }
    
    protected void firstUpdateCheck(int[][] lvlData, int levelIndex){
            if(!IsEntidadeOnFloor(hitbox, lvlData, levelIndex)){ //se retornar falso, indicando que não está no chão
                noAr = true; //atualiza para indicar que o inimigo está flutuando ou caindo
            firstUpdate = false;}
    }
    
    protected void updateNoAr(int[][] lvlData, int levelIndex){
        if(CanMoveHere(hitbox.x, hitbox.y + airSpeed, hitbox.width, hitbox.height, lvlData, levelIndex)){ //metodo para fazer o inimigo cair
                hitbox.y += airSpeed;
                airSpeed += gravidade;
            }else{
                noAr = false;
                hitbox.y = GetEntidadeYPosUnderRoofOrAboveFlor(hitbox, airSpeed); //metodo para checar se o inimigo está no chão ou de baixo dele
                tileY = (int)(hitbox.y / Game.TILES_SIZE); //seta a posição em Y do inimigo para usar no metodo do range do inimigo
        }
    }
    
    protected void move(int[][] lvlData, int levelIndex){
        float xSpeed = 0; //inicializa a velocidade como 0
                    if(walkDir == LEFT) //metodo para checar as direções do inimigo e aumentar ou diminuir a velocidade
                        xSpeed = -walkSpeed;
                    else
                        xSpeed = walkSpeed;
                    if(CanMoveHere(hitbox.x + xSpeed,hitbox.y,hitbox.width,hitbox.height,lvlData, levelIndex)) //metodo para checar se a borda no chão, para o inimigo não cair
                        if(isFloor(hitbox,xSpeed, lvlData, levelIndex)){
                            hitbox.x += xSpeed;
                            return;
                        }
                    
                    changeWalkDir(); //caso os dois metodos acima retornem falso, então, chama o metodo para mudar a direção do inimigo para não cair da borda.
    }
    
    protected void turnTowardsPlayer(Player player){ //metodo para checar em qual lado o player está do inimigo
        if(player.hitbox.x > hitbox.x) //se a hitbox do player for maior que a hitbox do inimigo
            walkDir = RIGHT; //escolhe a direção a direita se o jogador estiver a direita
        else
            walkDir = LEFT; //escolhe a direção a esquerda se o jogador estiver a esquerda
    }
    
    protected boolean canSeePlayer(int[][] lvlData, Player player, int levelIndex){
        int playerTileY = (int)(player.getHitbox().y / Game.TILES_SIZE); //pega a posição em Y do jogador (hitbox.y), divide pelo tamanho do bloco e adiciona a variavel
        if(playerTileY == tileY) //se a posição em Y do inimigo for a mesma do player, retorna true
            if(isPlayerInRange(player)){ //caso o jogador esteja no range do inimigo, retorna true
                if(IsSightClear(lvlData, hitbox, player.hitbox, tileY, levelIndex)) //se nao tiver nenhum obstaculo na frente do inimigo, retorna true
                    //lvlData para checar blocos, hitbox para checar a hitbox do inimigo, player.hitbox para checar a hitbox do player, e tileY para checar se o inimigo esta na mesma altura do player
                    return true;
                    }
        
        return false; //se tudo falhar, retorna falso, indicando que o inimigo nao pode ver o player
    }
    
    protected boolean isPlayerInRange(Player player){
        int absValue = (int)Math.abs(player.hitbox.x - hitbox.x); //calcula a distancia entre hitbox player e hitbox inimigo
        return absValue <= attackDistance * 3; //se a distancia entre o player e inimigo for menor ou igual que a distancia de ataque do inimigo, retorna true, se for maior, retorna falso
    }
    
    protected boolean isPlayerCloseForAttack(Player player){ //metodo para saber se o player esta perto o suficiente para atacar
        int absValue = (int)Math.abs(player.hitbox.x - hitbox.x); //calcula a distancia entre hitbox player e hitbox inimigo
        switch(enemyType){
        case DARK_SHOOTER:
        return absValue <= DarkShooterAttackDistance; //se a distancia entre o player e inimigo for menor ou igual que a distancia de ataque do inimigo, retorna true, atacando
        case CAGED_SHOCKER:
            return absValue <= CagedShockerAttackDistance;
        case DARK_WARDEN:
           return absValue <= DarkWardenAttackDistance; 
           
        }
        return absValue <= attackDistance;
    }

    
    @Override
    protected void newState(int enemyState){
        this.enemyState = enemyState;
        aniTick = 0;
        aniIndex = 0;
        
        if (enemyState == DEATH || enemyState == CAGED_DEAD || enemyState == WARDEN_DEAD) {
            hitboxActive = false;
        }
    }
    
    public void hurt(int amount){ //checa se o inimigo tomar dano
        currentHealth -= amount;
    if (currentHealth <= 0) {
        switch (enemyType) {
            case DARK_SHOOTER:
                newState(DEATH);
                break;
            case CAGED_SHOCKER:
                newState(CAGED_DEAD);
                break;
            case DARK_WARDEN:
                newState(WARDEN_DEAD);
                break;
        }
    } else {
        // Aplica estado de dano para o DARK_SHOOTER e os demais inimigos
        switch (enemyType) {
            case DARK_SHOOTER:
                if (enemyState != GETTING_HIT) { // Verifica se já está no estado GETTING_HIT para evitar conflito
                    newState(GETTING_HIT);
                    if (walkDir == LEFT){
                        pushBackDir = RIGHT; 
                    }
                    else {
                        pushBackDir = LEFT; 
                        pushBackOffsetDir = UP; 
                        pushDrawOffset = 0;
                }
                }
                break;
            case CAGED_SHOCKER:
                if (enemyState != CAGED_HIT) {
                    newState(CAGED_HIT);
                    if (walkDir == LEFT) 
                        pushBackDir = RIGHT; 
                    else 
                        pushBackDir = LEFT; 
                    pushBackOffsetDir = UP; 
                    pushDrawOffset = 0;
                }
                break;
            case DARK_WARDEN:
                if (enemyState != WARDEN_HIT) {
                    newState(WARDEN_HIT);
                    if (walkDir == LEFT) 
                        pushBackDir = RIGHT; 
                    else 
                        pushBackDir = LEFT; 
                    pushBackOffsetDir = UP; 
                    pushDrawOffset = 0;
                }
                break;
        }
    }
    }
    
    public boolean checkEnemyHit(Rectangle2D.Float attackBox, Player player) {
    if (attackBox.intersects(player.hitbox)) {
        player.changeHealth(-GetEnemyDmg(enemyType), this);
        return true; // Retorna true se o ataque acertou o jogador
    }
    return false; // Retorna false se o ataque não acertou
}
    
    protected void updateAnimationTick(){
    aniTick++;
    if(aniTick >= aniSpeed){
        aniTick = 0;
        aniIndex++;
        if(aniIndex >= GetSpriteAmount(enemyType, enemyState)){
            aniIndex = 0;
                switch(enemyType){
                case DARK_SHOOTER:
                    switch(enemyState){
                    case SHOOT:
                        enemyState = IDLE;
                        break;
                    case GETTING_HIT:
                        enemyState = IDLE; //se o inimigo atirar ou ser atingido, retorna IDLE
                        break;
                    case DEATH:
                        active = false; //se o inimigo for morto, retorna active = false, setando que o inimigo n pode ser respawnado
                        break;
                    
                }
                    case CAGED_SHOCKER:
                    switch (enemyState) {
                    case CAGED_ATTACK:
                        enemyState = CAGED_IDLE;
                        break;
                    case CAGED_HIT:
                        enemyState = CAGED_IDLE; //se o inimigo atirar ou ser atingido, retorna IDLE
                        break;
                    case CAGED_DEAD:
                        active = false; //se o inimigo for morto, retorna active = false, setando que o inimigo n pode ser respawnado
                        break;
                    
                    }
                    case DARK_WARDEN:
                    switch (enemyState) {
                    case WARDEN_ATTACK:
                        enemyState = WARDEN_IDLE;
                        break;
                    case WARDEN_HIT:
                        enemyState = WARDEN_IDLE; //se o inimigo atirar ou ser atingido, retorna IDLE
                        break;
                    case WARDEN_DEAD:
                        active = false; //se o inimigo for morto, retorna active = false, setando que o inimigo n pode ser respawnado
                        break;
                    
                    }
            }
        }
    }
    }


	protected void inAirChecks(int[][] lvlData, Playing playing, int levelIndex) {
            switch(enemyType){
                    case DARK_SHOOTER:
                        if (state != GETTING_HIT && state != DEATH) {
			updateNoAr(lvlData, levelIndex);
			playing.getObjectManager().checkSpikesTouched(this);
			if (IsEntityInWater(hitbox, lvlData))
				hurt(maxHealth);
                        }
                    break;
                        case CAGED_SHOCKER:
                        if (state != CAGED_HIT && state != CAGED_DEAD) {
			updateNoAr(lvlData, levelIndex);
			playing.getObjectManager().checkSpikesTouched(this);
			if (IsEntityInWater(hitbox, lvlData))
				hurt(maxHealth);
		}
                        break;
                        case DARK_WARDEN:
                        if (state != WARDEN_HIT && state != WARDEN_DEAD) {
			updateNoAr(lvlData, levelIndex);
			playing.getObjectManager().checkSpikesTouched(this);
			if (IsEntityInWater(hitbox, lvlData))
				hurt(maxHealth);
		}
                    break;
		}
            }
    
    
    protected void changeWalkDir() { //metodo da patrutlha para alterar as direções dos inimigos
        if(walkDir == LEFT)
            walkDir = RIGHT;
        else
            walkDir = LEFT;
    }
    
    public void resetEnemy(){
        hitbox.x = x;
        hitbox.y = y;
        firstUpdate = true;
        currentHealth = maxHealth;
        switch(enemyType){
            case DARK_SHOOTER:
            newState(IDLE);
            case CAGED_SHOCKER:
            newState(CAGED_IDLE);
            case DARK_WARDEN:
            newState(WARDEN_IDLE); 
        }
        airSpeed = 0;
        pushDrawOffset = 0;
        active = true;
    }
    
    @Override
    public int getAniIndex(){
        return aniIndex;
    }
    public int getEnemyState(){
        return enemyState;
}

    public boolean isActive(){
        return active;
    }
    
    public float getPushDrawOffset() {
	return pushDrawOffset;
    }
    
    public SoulCounter getSoulCounter() {
        return soulCounter;
    }
    
    public AudioPlayer getAudioPlayer(){
        return audioPlayer;
    }
    
    public Playing getPlaying(){
        return playing;
    }
    
    public boolean isHitboxActive() {
        return hitboxActive;
    }
}

