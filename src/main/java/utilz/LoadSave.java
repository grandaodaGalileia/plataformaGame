
package utilz;
import Entidades.DarkShooter;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import com.mycompany.plataformagame.Game;
import java.awt.Point;
import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import static utilz.Constants.EnemyConstants.DARK_SHOOTER;

public class LoadSave {
    
    public static final String PLAYER_ATLAS = "Sword Master Sprite Sheet 90x37.png";
    public static final String LEVEL_ATLAS = "DARK Edition Tileset No background.png";
    public static final String LEVEL3_ATLAS = "Tileset Add on1.png";
//    public static final String LEVEL_ONE_DATA = "level_one_data_testLevel.png";
//    public static final String LEVEL_ONE_DATA = "most_large_lvl_2.png";
    public static final String MENU_BUTTONS = "botoes_soletras.png";
    public static final String MENU_BACKGROUND = "menu_background-1.png.png";
    public static final String MENU_TITULO_ENTER = "menu_titulo_enter.png";
    public static final String MENU_TITULO_JOGAR = "menu_titulo_jogar.png";
    public static final String LOGIN_TITULO = "LOGINFaça seu login para iniciar.png";
    public static final String MENU_BACKGROUND_IMG = "Flatten Horizontal.png";
    public static final String SCORE_BACKGROUND_IMG = "menu_background-1_copia.png.png";
    public static final String SCORE_BACKGROUND_IMG_FUNDO = "TELA_SCORE.png";
    public static final String LVL1_BG_IMG1 = "carvena_1.png";
    public static final String LVL1_BG_IMG2 = "carvena_2_resized.png";
    public static final String LVL1_BG_IMG3 = "carvena_3.png";
    public static final String LVL1_BG_IMG4 = "carvena_4.png";
    public static final String LVL1_BG_IMG5 = "carvena_5_resized.png";
    public static final String LVL1_BG_IMG6 = "carvena_6_resized.png";
    public static final String LVL1_BG_IMG7 = "carvena_7.png";
    public static final String LVL2_BG_IMG1 = "1c.png";
    public static final String LVL2_BG_IMG2 = "2c.png";
    public static final String LVL2_BG_IMG3 = "3c.png";
    public static final String LVL2_BG_IMG4 = "4c.png";
    public static final String LVL2_BG_IMG5 = "5c.png";
    public static final String LVL2_BG_IMG6 = "6c.png";
    public static final String LVL2_BG_IMG7 = "7c.png";
    public static final String LVL3_BG_IMG1 = "layer 1.1.png";
    public static final String LVL3_BG_IMG2 = "layer 1.2.png";
    public static final String LVL3_BG_IMG3 = "layer 1.3.png";
    public static final String LVL3_BG_IMG4 = "layer 1.4.png";
    public static final String LVL3_BG_IMG5 = "layer 1.5.png";
    public static final String LVL3_BG_IMG6 = "layer 1.6.png";
    public static final String LVL3_BG_IMG7 = "layer 1.7.png";
    public static final String MAIN_BASE = "main-base (1).png";
    public static final String LIGHT_SHARP = "light sharp.png";
    public static final String LIGHT_SOFT = "light soft.png";
    public static final String TREE_ON_BACK = "tree on back 1.png";
    public static final String TREE_2 = "tree 2.png";
    public static final String TREE_1 = "tree 1.png";
    public static final String FOG = "fog.png";
    public static final String SHOOTER_SPRITE = "Dark_Shooter Sprite 92x36.png";
    public static final String CAGED_SHOCKER_SPRITE = "caged shocker 110x42.png";
    public static final String DARK_WARDEN_SPRITE = "The Dark Warden 97x32_1.png";
    public static final String STATUS_BAR = "HealthBar DARK.png";
    public static final String SOUL_ICON = "soul_v2.png";
    public static final String SPIKE_ATLAS = "Spikes 32x16.png";
    public static final String SPIKE_EJECTOR_ATLAS = "Spike Ejector 16x32 (1).png";
    public static final String BOTTOM_1 = "Bottom1.png";
    public static final String BOTTOM_2 = "Bottom2.png";
    public static final String OBJECT_1 = "Object1.png";
    public static final String GEAR_1 = "gear_1.png";
    public static final String GEAR_BACK_1 = "gears_back_1.png";
    public static final String GEAR_3 = "Object1.png";
    public static final String STREET_LIGHT_2 = "street light 2.png";
    public static final String BOTTOM_BORDER = "border bottom part-copy.png";
    public static final String TOP_BORDER = "border top part-copy.png";
    public static final String GAMEOVER_BACKGROUND = "Menu_Theme_Void (1).png";
    public static final String WATER_TOP = "water_atlas_animation.png";
    public static final String WATER_BOTTOM = "water.png";
    
    public static final String LOADING_GIF = "gif_carregamento.png";
    // Adicione o caminho do seu spritesheet aqui
    public static final String TORCH_SPRITE = "Torch 16x16.png";
    public static final String PORTAL_SPRITE = "idle 28x41.png";
    
    
    
    public static final String JANELA_SCORE = "janela Score.png";

    
    public static BufferedImage GetSpriteAtlas(String fileName) {
    BufferedImage img = null;
    InputStream is = LoadSave.class.getResourceAsStream("/" + fileName);
    try {
        if (is == null) {
            System.out.println("Arquivo não encontrado: " + fileName);
            return null;
        }
        img = ImageIO.read(is);
    } catch (IOException e) {
        e.printStackTrace();
    } finally {
        try {
            if (is != null) {
                is.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    return img;
}
    
    public static BufferedImage[] GetAllLevels(){
        URL url = LoadSave.class.getResource("/lvls"); //caminho da pasta de levels
        File file = null; // intanciação
        
        try{ //try and catch para tentar acessar a pasta e os arquivos
        file = new File(url.toURI()); //url é o caminho e URI são os levels
        } catch (URISyntaxException e){
            e.printStackTrace();
        }
        
        File[] files = file.listFiles(); //array para rastrear os mapas e carregalos, criando uma lista
        File[] filesSorted = new File[files.length]; //metodo para ordenar os arquivos dos levels
        
        for(int i = 0; i < filesSorted.length; i++)
            for(int j = 0; j < files.length; j++){
                if(files[j].getName().equals((i+1) + ".png" )) //usando equals para comparar o nome dos arquivos, usando a variavel i do loop para procupar pelo menor numero(nome do arquivo), e assim, ordena-los
                    filesSorted[i] = files[j];//pega os valores salvos em j e os organiza na array filesSorted
            }
        
        BufferedImage[] imgs = new BufferedImage[filesSorted.length];//criando um bufferedImage em array e passando o comprimento de FilesSorted como parâmetro
        
        for(int i = 0; i < imgs.length; i++) //inserindo as imagens na array
            try{
            imgs[i] = ImageIO.read(filesSorted[i]);
            } catch(IOException e){
                e.printStackTrace();
            }    
        return imgs;
    }
    
    
    
    
    
    
}
