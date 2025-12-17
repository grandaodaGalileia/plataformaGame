package utilz;

import com.mycompany.plataformagame.Game;

    

public class Constants {
    
    public static class ObjectConstants{
    public static final float GRAVITY = 0.04f * Game.SCALE;
    public static final int ANI_SPEED = 25;
    public static final int TORCH_ANI_SPEED = 32;
    
    public static final int SPIKE = 0;
    public static final int SPIKE_EJECTOR = 1;
    public static final int TORCH = 2;
    public static final int PORTAL = 3;
    
   public static final int SPIKE_WIDTH_DEFAUlT = 32;
   public static final int SPIKE_HEIGHT_DEFAUlT = 16;
   public static final int SPIKE_WIDTH = (int)(Game.SCALE * SPIKE_WIDTH_DEFAUlT);
   public static final int SPIKE_HEIGHT = (int)(Game.SCALE * SPIKE_HEIGHT_DEFAUlT);
   
   public static final int SPIKE_EJECTOR_WIDTH_DEFAUlT = 16;
   public static final int SPIKE_EJECTOR_HEIGHT_DEFAUlT = 32;
   public static final int SPIKE_EJECTOR_WIDTH = (int)((Game.SCALE * SPIKE_WIDTH_DEFAUlT) -20);
   public static final int SPIKE_EJECTOR_HEIGHT = (int)((Game.SCALE * SPIKE_HEIGHT_DEFAUlT)+60);
   
   public static final int TORCH_WIDTH_DEFAUlT = 16;
   public static final int TORCH_HEIGHT_DEFAUlT = 16;
   public static final int TORCH_WIDTH = (int)(Game.SCALE * TORCH_WIDTH_DEFAUlT);
   public static final int TORCH_HEIGHT = (int)(Game.SCALE * TORCH_HEIGHT_DEFAUlT);
   
   public static final int PORTAL_WIDTH_DEFAUlT = 28;
   public static final int PORTAL_HEIGHT_DEFAUlT = 41;
   public static final int PORTAL_WIDTH = (int)(Game.SCALE * PORTAL_WIDTH_DEFAUlT);
   public static final int PORTAL_HEIGHT = (int)(Game.SCALE * PORTAL_HEIGHT_DEFAUlT);
        
        public static int GetSpriteAmount(int object_type){
            switch(object_type){
                case SPIKE:
                case PORTAL:
                    return 9;
                case SPIKE_EJECTOR:
                    return 19;
                case TORCH:
                    return 6;    
            
            }
            return 1;
        }
    }
    
    public static class EnemyConstants{
        public static final int DARK_SHOOTER = 0;
        
        public static final int IDLE = 0;
        public static final int RUN = 1;
        public static final int ATTACK = 2;
        public static final int SHOOT = 3;
        public static final int GETTING_HIT = 4;
        public static final int DEATH = 5;
        
        public static final int DARK_SHOOTER_WIDTH_DEFAULT = 92;
        public static final int DARK_SHOOTER_HEIGHT_DEFAULT = 36;
        
        public static final int DARK_SHOOTER_WIDTH = (int)(DARK_SHOOTER_WIDTH_DEFAULT * Game.SCALE);
        public static final int DARK_SHOOTER_HEIGHT = (int)(DARK_SHOOTER_HEIGHT_DEFAULT * Game.SCALE);
        
        public static final int DARK_SHOOTER_DRAWOFFSET_X = (int)(12 * Game.SCALE);
        public static final int DARK_SHOOTER_DRAWOFFSET_Y = (int)(11 * Game.SCALE);
        
        
        
         public static final int CAGED_SHOCKER = 1;

        public static final int CAGED_IDLE = 0;
        public static final int CAGED_RUNNING = 1;
        public static final int CAGED_ATTACK = 2;
        public static final int CAGED_HIT = 3;
        public static final int CAGED_DEAD = 4;

        public static final int CAGED_SHOCKER_WIDTH_DEFAULT = 110;
        public static final int CAGED_SHOCKER_HEIGHT_DEFAULT = 42;

        public static final int CAGED_SHOCKER_WIDTH = (int) (CAGED_SHOCKER_WIDTH_DEFAULT * Game.SCALE);
        public static final int CAGED_SHOCKER_HEIGHT = (int) (CAGED_SHOCKER_HEIGHT_DEFAULT * Game.SCALE);
        
        public static final int CAGED_SHOCKER_DRAWOFFSET_X = (int)(28 * Game.SCALE);
        public static final int CAGED_SHOCKER_DRAWOFFSET_Y = (int)(4 * Game.SCALE);
        
        


        
         public static final int DARK_WARDEN = 55;

        public static final int WARDEN_IDLE = 0;
        public static final int WARDEN_RUNNING = 1;
        public static final int WARDEN_ATTACK = 2;
        public static final int WARDEN_DEAD = 3;
        public static final int WARDEN_HIT = 4;

        public static final int DARK_WARDEN_WIDTH_DEFAULT = 97;
        public static final int DARK_WARDEN_HEIGHT_DEFAULT = 32;

        public static final int DARK_WARDEN_WIDTH = (int) (DARK_WARDEN_WIDTH_DEFAULT * Game.SCALE);
        public static final int DARK_WARDEN_HEIGHT = (int) (DARK_WARDEN_HEIGHT_DEFAULT * Game.SCALE);
        
        public static final int DARK_WARDEN_DRAWOFFSET_X = (int)(28 * Game.SCALE);
        public static final int DARK_WARDEN_DRAWOFFSET_Y = (int)(4 * Game.SCALE);
        
        public static int GetSpriteAmount(int enemy_type, int enemy_state){
            switch(enemy_type){
                case DARK_SHOOTER:
                    switch(enemy_state){
                        case IDLE:
                        case ATTACK:
                            return 6;
                        case SHOOT:
                        case RUN:
                            return 8;
                        case GETTING_HIT:
                            return 2;
                        case DEATH:
                            return 11;
                    }
                    case CAGED_SHOCKER:
                    switch (enemy_state) {
                        case IDLE:
                            return 24;
                        case CAGED_RUNNING:
                            return 12;
                        case CAGED_ATTACK:
                            return 16;
                        case CAGED_HIT:
                            return 2;
                        case CAGED_DEAD:
                            return 12;
                    }       
                    case DARK_WARDEN:
                    switch (enemy_state) {
                        case IDLE:
                            return 12;
                        case WARDEN_RUNNING:
                            return 12;
                        case WARDEN_ATTACK:
                            return 16;
                        case WARDEN_HIT:
                            return 3;
                        case WARDEN_DEAD:
                            return 11;
                    }    
            }
            return 0;
        }
        
        public static int GetMaxHealth(int enemy_type){ //metodo para setar qual inimigo o jogo está usando e receber sua vida adequada
            switch(enemy_type){
                case DARK_SHOOTER:
                    return 30;
                case CAGED_SHOCKER:
                    return 50;
                case DARK_WARDEN:
                    return 40;
                default:
                    return 1;
            }
        }
    
        
        public static int GetEnemyDmg(int enemy_type){ //metodo para receber o dano do inimigo dependendo de qual inimigo está setado
        switch(enemy_type){
                case DARK_SHOOTER:
                    return 15; //setando o dano do inimigo
                case CAGED_SHOCKER:
                    return 25;
                case DARK_WARDEN:
                    return 50;
                default:
                    return 0; //se nao dar dano retorna 0
            }
        }
                
        
    }
    
    public static class EnvironmentConstants{
        public static final int BOTTOM_1 = 17;
        public static final int BOTTOM_2 = 223;
        public static final int OBJECT_1 = 18;
        public static final int MAINBASE = 19;
        public static final int LIGHTSHARP = 20;
        public static final int TREEONBACK = 21;
        public static final int GEAR_1 = 23;
        public static final int GEAR_BACK_1 = 22;
        public static final int STREET_LIGHT_2 = 24;
        
        public static final int BOTTOM_1_WIDTH_DEFAUlT = 700;
        public static final int BOTTOM_1_HEIGHT_DEFAUlT = 66;
        public static final int BOTTOM_1_WIDTH = (int)(Game.SCALE * BOTTOM_1_WIDTH_DEFAUlT);
        public static final int BOTTOM_1_HEIGHT = (int)(Game.SCALE * BOTTOM_1_HEIGHT_DEFAUlT);
        
        public static final int BOTTOM_2_WIDTH_DEFAUlT = 700;
        public static final int BOTTOM_2_HEIGHT_DEFAUlT = 66;
        public static final int BOTTOM_2_WIDTH = (int)(Game.SCALE * BOTTOM_2_WIDTH_DEFAUlT);
        public static final int BOTTOM_2_HEIGHT = (int)(Game.SCALE * BOTTOM_2_HEIGHT_DEFAUlT);
        
        public static final int OBJECT_1_WIDTH_DEFAUlT = 202;
        public static final int OBJECT_1_HEIGHT_DEFAUlT = 148;
        public static final int OBJECT_1_WIDTH = (int)(Game.SCALE * OBJECT_1_WIDTH_DEFAUlT);
        public static final int OBJECT_1_HEIGHT = (int)(Game.SCALE * OBJECT_1_HEIGHT_DEFAUlT);
        
        public static final int MAINBASE_WIDTH_DEFAUlT = 700;
        public static final int MAINBASE_HEIGHT_DEFAUlT = 700;
        public static final int MAINBASE_WIDTH = (int)(Game.SCALE * MAINBASE_WIDTH_DEFAUlT);
        public static final int MAINBASE_HEIGHT = (int)(Game.SCALE * MAINBASE_HEIGHT_DEFAUlT);
        
        public static final int LIGHTSHARP_WIDTH_DEFAUlT = 1500;
        public static final int LIGHTSHARP_HEIGHT_DEFAUlT = 1125;
        public static final int LIGHTSHARP_WIDTH = (int)(Game.SCALE * LIGHTSHARP_WIDTH_DEFAUlT);
        public static final int LIGHTSHARP_HEIGHT = (int)(Game.SCALE * LIGHTSHARP_HEIGHT_DEFAUlT);
        
        public static final int TREEONBACK_WIDTH_DEFAUlT = 700;
        public static final int TREEONBACK_HEIGHT_DEFAUlT = 461;
        public static final int TREEONBACK_WIDTH = (int)(Game.SCALE * TREEONBACK_WIDTH_DEFAUlT);
        public static final int TREEONBACK_HEIGHT = (int)(Game.SCALE * TREEONBACK_HEIGHT_DEFAUlT);
        
        public static final int GEAR_1_WIDTH_DEFAULT = 150;
        public static final int GEAR_1_HEIGHT_DEFAULT = 150;
        public static final int GEAR_1_WIDTH = (int)(Game.SCALE * GEAR_1_WIDTH_DEFAULT);
        public static final int GEAR_1_HEIGHT = (int)(Game.SCALE * GEAR_1_HEIGHT_DEFAULT);
        
        public static final int GEAR_BACK_1_WIDTH_DEFAULT = 100;
        public static final int GEAR_BACK_1_HEIGHT_DEFAULT = 100;
        public static final int GEAR_BACK_1_WIDTH = (int)(Game.SCALE * GEAR_BACK_1_WIDTH_DEFAULT);
        public static final int GEAR_BACK_1_HEIGHT = (int)(Game.SCALE * GEAR_BACK_1_HEIGHT_DEFAULT);
        
        public static final int STREET_LIGHT_2_WIDTH_DEFAULT = 2000;
        public static final int STREET_LIGHT_2_HEIGHT_DEFAULT = 1924;
        public static final int STREET_LIGHT_2_WIDTH = (int)(Game.SCALE * STREET_LIGHT_2_WIDTH_DEFAULT)/10;
        public static final int STREET_LIGHT_2_HEIGHT = (int)(Game.SCALE * STREET_LIGHT_2_HEIGHT_DEFAULT)/10;
        
        public static int GetEnvironmentType(int environment_type){
            switch(environment_type){
                case BOTTOM_1:
                    return 17;
                case BOTTOM_2:
                    return 223;
                case OBJECT_1:
                    return 18;
                case MAINBASE:
                    return 19;
                case LIGHTSHARP:
                    return 20;
                case TREEONBACK:
                    return 21;
                case GEAR_BACK_1:
                    return 22;
                case GEAR_1:
                    return 23;
                case STREET_LIGHT_2:
                    return 24;
            }
            return 1;
        }
    }

    
    public static class Environment{
        public static final int LVL1_WIDTH_DEFAULT = 129;
        public static final int LVL1_HEIGHT_DEFAULT = 91;
        public static final int LVL2_WIDTH_DEFAULT = 384;
        public static final int LVL2_HEIGHT_DEFAULT = 216;
        public static final int LVL3_WIDTH_DEFAULT = 314;
        public static final int LVL3_HEIGHT_DEFAULT = 100;
        
        public static final int LVL1_WIDTH = (int)((LVL1_WIDTH_DEFAULT *4)* Game.SCALE);
        public static final int LVL1_HEIGHT = (int)((LVL1_HEIGHT_DEFAULT*4) * Game.SCALE);
        public static final int LVL2_WIDTH = (int)((LVL2_WIDTH_DEFAULT*4) * Game.SCALE);
        public static final int LVL2_HEIGHT = (int)((LVL2_HEIGHT_DEFAULT*4) * Game.SCALE*4);
        public static final int LVL3_WIDTH = (int)((LVL3_WIDTH_DEFAULT*4) * Game.SCALE);
        public static final int LVL3_HEIGHT = (int)((LVL3_HEIGHT_DEFAULT*4) * Game.SCALE);
    }

    public static class UI {

        public static class Buttons {

            public static final int B_WIDTH_DEFAULT = 140;
            public static final int B_HEIGHT_DEFAULT = 56;
            public static final int B_WIDTH = (int) (B_WIDTH_DEFAULT * Game.SCALE);
            public static final int B_HEIGHT = (int) (B_HEIGHT_DEFAULT * Game.SCALE);
        }
    }

    public static class Directions { //setando as direções do personagem

        public static final int LEFT = 0;
        public static final int UP = 1;
        public static final int RIGHT = 2;
        public static final int DOWN = 3;
    }

    public static class PlayerConstants { //seta cada animação (ordem de cima para baixo) como um ID e retorna um numero Inteiro

        public static final int IDLE = 0;
        public static final int WALK = 1;
        public static final int RUN = 2;
        public static final int RUN_FAST = 3;
        public static final int ROLL = 4;
        public static final int ROLL_ATTACK = 5;
        public static final int ATTACK_1 = 6;
        public static final int ATTACK_2 = 7;
        public static final int SLAM_ATTACK = 8;
        public static final int SPIN_ATTACK = 9;
        public static final int BLOCK = 10;
        public static final int DASH = 11;
        public static final int JUMP = 12;
        public static final int FALL = 13;
        public static final int GROUND = 14;
        public static final int JUMP_TELEPORT = 15;
        public static final int APPEAR_TELEPORT = 16;
        public static final int FALL_ATTACK = 17;
        public static final int CROUCH = 18;
        public static final int LEDGE_GRAB = 19;
        public static final int STATIC_WALL_HOLD = 20;
        public static final int WALL_SLIDE_FALLING = 21;
        public static final int WALL_SLIDE = 22;
        public static final int WALL_SLIDE_STOP = 23;
        public static final int HIT = 24;
        public static final int DEATH_ANI = 25;


        public static int GetSpriteAmount(int player_action) { //definindo a quantidade de sprites de cada animação, e fazendo o switch case retornar esses numeros inteiros definidos acima
            switch (player_action) {
                case IDLE:
                case FALL_ATTACK:
                    return 9;
                case FALL:
                case CROUCH:
                    return 4;
                case GROUND:
                case JUMP:
                case WALL_SLIDE:
                case WALL_SLIDE_STOP:
                    return 3;
                case WALL_SLIDE_FALLING:
                case HIT:
                    return 2;
                case ROLL_ATTACK:
                    return 10;
                case ATTACK_2:
                case SLAM_ATTACK:
                case LEDGE_GRAB:
                    return 5;
                case ATTACK_1:
                case JUMP_TELEPORT:
                    return 7;
                case STATIC_WALL_HOLD:
                    return 1;
                case WALK:
                case RUN:
                case RUN_FAST:
                case ROLL:
                    return 8;
                case SPIN_ATTACK:
                case BLOCK:
                case DASH:
                case APPEAR_TELEPORT:
                case DEATH_ANI:
                    return 6;
                default:
                    return 1;
            }
        }
    }
}
