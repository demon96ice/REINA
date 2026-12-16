package reina;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import java.util.Locale;

public final class Display {
    // Horizontal spans of logo.svg at 2x resolution: left, row, right, shade.
    private static final byte[] LOGO = {
        27, 2, 34, 1,
        24, 3, 28, 1, 28, 3, 29, 2, 29, 3, 31, 1,
        22, 4, 29, 1, 40, 4, 45, 1,
        20, 5, 27, 1, 35, 5, 50, 1,
        19, 6, 25, 1, 32, 6, 53, 1,
        17, 7, 24, 1, 30, 7, 55, 1,
        16, 8, 22, 1, 28, 8, 57, 1,
        15, 9, 21, 1, 26, 9, 58, 1,
        14, 10, 20, 1, 25, 10, 41, 1, 48, 10, 59, 1,
        13, 11, 19, 1, 24, 11, 36, 1, 53, 11, 60, 1,
        13, 12, 18, 1, 23, 12, 34, 1, 56, 12, 61, 1,
        12, 13, 18, 1, 22, 13, 31, 1, 58, 13, 62, 1,
        11, 14, 17, 1, 21, 14, 30, 1, 60, 14, 61, 1, 61, 14, 62, 2, 62, 14, 63, 1,
        11, 15, 16, 1, 21, 15, 28, 1, 61, 15, 62, 1, 62, 15, 63, 2,
        10, 16, 16, 1, 20, 16, 27, 1, 32, 16, 33, 2, 50, 16, 51, 2, 63, 16, 64, 1,
        10, 17, 15, 1, 19, 17, 26, 1, 30, 17, 32, 2, 50, 17, 53, 2, 64, 17, 65, 1,
        9, 18, 15, 1, 19, 18, 25, 1, 29, 18, 32, 2, 51, 18, 54, 2,
        9, 19, 14, 1, 18, 19, 24, 1, 29, 19, 32, 2, 52, 19, 56, 2,
        9, 20, 14, 1, 18, 20, 24, 1, 28, 20, 31, 2, 53, 20, 56, 2,
        8, 21, 14, 1, 18, 21, 23, 1, 28, 21, 31, 2, 53, 21, 57, 2,
        5, 22, 6, 1, 8, 22, 13, 1, 17, 22, 22, 1, 27, 22, 31, 2, 54, 22, 58, 2,
        5, 23, 6, 1, 8, 23, 13, 1, 17, 23, 22, 1, 27, 23, 31, 2, 54, 23, 58, 2,
        5, 24, 6, 1, 8, 24, 13, 1, 17, 24, 21, 1, 27, 24, 31, 2, 53, 24, 59, 2,
        4, 25, 5, 1, 7, 25, 13, 1, 17, 25, 21, 1, 26, 25, 31, 2, 53, 25, 59, 2,
        4, 26, 5, 1, 7, 26, 13, 1, 17, 26, 21, 1, 26, 26, 32, 2, 53, 26, 59, 2,
        4, 27, 5, 1, 7, 27, 13, 1, 17, 27, 20, 1, 26, 27, 32, 2, 52, 27, 59, 2,
        4, 28, 5, 1, 7, 28, 13, 1, 17, 28, 20, 1, 26, 28, 33, 2, 52, 28, 60, 2,
        3, 29, 5, 1, 7, 29, 13, 1, 17, 29, 20, 1, 26, 29, 35, 2, 53, 29, 60, 2,
        3, 30, 5, 1, 7, 30, 13, 1, 17, 30, 20, 1, 27, 30, 37, 2, 56, 30, 60, 2,
        3, 31, 5, 1, 7, 31, 13, 1, 17, 31, 20, 1, 27, 31, 43, 2, 58, 31, 60, 2,
        3, 32, 5, 1, 7, 32, 13, 1, 17, 32, 19, 1, 27, 32, 55, 2,
        3, 33, 5, 1, 7, 33, 13, 1, 17, 33, 19, 1, 28, 33, 57, 2,
        3, 34, 5, 1, 8, 34, 13, 1, 17, 34, 19, 1, 28, 34, 58, 2,
        3, 35, 5, 1, 8, 35, 13, 1, 17, 35, 18, 1, 18, 35, 19, 2, 29, 35, 59, 2,
        3, 36, 6, 1, 8, 36, 13, 1, 17, 36, 18, 1, 18, 36, 19, 2, 31, 36, 59, 2,
        3, 37, 6, 1, 8, 37, 14, 1, 18, 37, 19, 2, 33, 37, 60, 2,
        3, 38, 6, 1, 9, 38, 14, 1, 18, 38, 19, 1, 38, 38, 61, 2,
        3, 39, 6, 1, 9, 39, 14, 1, 18, 39, 20, 1, 49, 39, 61, 2,
        3, 40, 7, 1, 10, 40, 15, 1, 19, 40, 20, 1, 56, 40, 62, 2,
        3, 41, 7, 1, 10, 41, 15, 1, 19, 41, 20, 1, 36, 41, 43, 2, 57, 41, 63, 2,
        3, 42, 7, 1, 11, 42, 16, 1, 19, 42, 20, 1, 36, 42, 44, 2, 58, 42, 63, 2,
        3, 43, 8, 1, 11, 43, 16, 1, 37, 43, 44, 2, 59, 43, 64, 2,
        3, 44, 8, 1, 12, 44, 17, 1, 37, 44, 45, 2, 59, 44, 64, 2,
        4, 45, 9, 1, 12, 45, 18, 1, 38, 45, 45, 2, 60, 45, 65, 2,
        4, 46, 9, 1, 13, 46, 18, 1, 38, 46, 46, 2, 60, 46, 66, 2,
        4, 47, 10, 1, 14, 47, 15, 1, 15, 47, 16, 2, 16, 47, 19, 1, 39, 47, 47, 2, 61, 47, 66, 2,
        4, 48, 10, 1, 15, 48, 20, 1, 39, 48, 48, 2, 61, 48, 67, 2,
        5, 49, 11, 1, 16, 49, 21, 1, 40, 49, 50, 2, 62, 49, 67, 2,
        5, 50, 12, 1, 18, 50, 22, 1, 40, 50, 68, 2,
        6, 51, 13, 1, 19, 51, 21, 1, 21, 51, 22, 2, 22, 51, 23, 1, 41, 51, 68, 2,
        6, 52, 14, 1, 21, 52, 22, 1, 22, 52, 23, 2, 23, 52, 24, 1, 42, 52, 69, 2,
        7, 53, 14, 1, 23, 53, 26, 1, 43, 53, 70, 2,
        8, 54, 16, 1, 25, 54, 28, 1, 45, 54, 70, 2,
        8, 55, 17, 1, 60, 55, 61, 1,
        9, 56, 18, 1, 59, 56, 61, 1,
        10, 57, 19, 1, 58, 57, 60, 1,
        11, 58, 21, 1, 56, 58, 58, 1, 58, 58, 59, 2, 59, 58, 60, 1,
        12, 59, 23, 1, 55, 59, 57, 1, 57, 59, 58, 2, 58, 59, 59, 1,
        13, 60, 25, 1, 53, 60, 58, 1,
        14, 61, 28, 1, 50, 61, 57, 1,
        15, 62, 31, 1, 47, 62, 56, 1,
        17, 63, 54, 1,
        19, 64, 53, 1,
        21, 65, 51, 1,
        23, 66, 49, 1,
        26, 67, 46, 1,
        31, 68, 42, 1,
    };
    static void drawLogo(GuiGraphicsExtractor g){
        var pose = g.pose();
        pose.pushMatrix();
        pose.translate(16, 10);
        pose.scale(.5f, .5f);
        for(int i=0; i<LOGO.length; i+=4){
            int y = LOGO[i+1];
            int color = LOGO[i+3]==1 ? 0xff00d9af : 0xff24ffcd;
            g.fill(LOGO[i], y, LOGO[i+2], y+1, color);
        }
        pose.popMatrix();
    }
    static final String[] BOOT={"[ BOOT ] Initializing neural interface...",
        "[ OK ] Resonant entity detected.","[ OK ] Synchronizing consciousness...",
        "[ ROOT ] Administrator: R.E.I.N.A.","[ SUCCESS ] ABSOLUTE ACCESS GRANTED."};
    static String dimension, biome="", candidate="", title="", code="", note="", clock="";
    static long now, start, duration, since, scanAfter, nextHit;
    static float hp;
    static boolean booted, boot, dead;
    static void show(String event,String name,String message,long ms){
        code=event; title=name; note=message; start=now; duration=ms; boot=false;
    }
    public static void render(GuiGraphicsExtractor g){
        Minecraft mc=Minecraft.getInstance();
        if(mc.gui.overlay()!=null)return;
        now=System.nanoTime()/1000000;
        var p=mc.player;
        var world=mc.level;
        if(world==null){
            if(dimension!=null){
                dimension=null;
                show("RESONANCE PROTOCOL","ADMINISTRATOR OFFLINE","Связь прервана. До встречи, оператор.",2900);
            }else if(!booted && mc.gui.screen() instanceof TitleScreen){
                booted=true;
                show("NEURAL INTERFACE","","",5800); boot=true;
            }
        }else if(p!=null && world.getChunkSource().hasChunk(p.blockPosition().getX() >> 4,p.blockPosition().getZ() >> 4)){
            String dim=world.dimension().identifier().toString();
            float h=p.getHealth();
            boolean dying=p.isDeadOrDying();
            boolean enter=dimension==null;
            boolean change=!dim.equals(dimension);
            if(change){biome=candidate=""; scanAfter=0;}
            if(dying && (!dead || enter))
                show("CORRUPTION PROTOCOL","HOST CONNECTION LOST","Сигнал потерян. Я сохраню канал, оператор.",4500);
            else if(dead && !dying && !enter)
                show("RESONANCE PROTOCOL","RESTORING HOST","Снова слышу тебя, оператор.",2800);
            else if(enter)
                show("NEURAL INTERFACE","INITIALIZING REALITY ENGINE","Добро пожаловать, оператор.",2700);
            else if(change && !dying){
                String event=switch(dim){
                    case "minecraft:the_nether" -> "REALITY BREACH DETECTED";
                    case "minecraft:the_end" -> "UNKNOWN DIMENSION";
                    default -> "REALITY SYNCHRONIZED";
                };
                show("REALITY SCAN",event,"Новая частота. Проверяю координаты.",2600);
            }else if(!dying && h<=6 && hp>6)
                show("CORRUPTION PROTOCOL","CRITICAL SYSTEM FAILURE","Оператор, отступай. Я теряю сигнал.",3200);
            else if(!dying && h<hp && now>=nextHit && (h>6 || now>=start+duration)){
                show("NEURAL INTERFACE","HOST INTEGRITY COMPROMISED","Фиксирую повреждение. Береги себя.",1650);
                nextHit=now+2400;
            }
            dimension=dim; hp=h; dead=dying;
            if(!dead && now>=scanAfter){
                scanAfter=now+150;
                String id=world.getBiome(p.blockPosition()).unwrapKey()
                    .map(k->k.identifier().toLanguageKey("biome")).orElse("");
                if(!id.equals(candidate)){candidate=id; since=now;}
                if(!id.isEmpty() && !biome.equals(id) && now-since>=550 && now>=start+duration){
                    biome=id;
                    String fallback=id.substring(id.lastIndexOf('.')+1).replace('_',' ');
                    show("TERRITORY DETECTED",Component.translatableWithFallback(id,fallback).getString().toUpperCase(Locale.ROOT),
                        "[ LOCATION SYNCHRONIZED ]   //   REALITY SCAN",3900);
                }
            }
            if(mc.gui.hud.isHidden())return;
            if(now-start<duration){
                long ticks=world.getOverworldClockTime();
                long sec=Math.floorMod(ticks+6000,24000)*36L/10;
                clock=String.format(Locale.ROOT,"DAY_%03d     %02d:%02d:%02d",ticks/24000+1,sec/3600,sec/60%60,sec%60);
            }
        }else return;
        long age=now-start;
        if(age>=duration || age<0)return;
        draw(g,mc.font,age,world!=null);
    }
    static void line(GuiGraphicsExtractor g,Font f,String s,int x,int y,float scale,int color){
        float size=Math.min(scale,(340f-x)/Math.max(1,f.width(s)));
        var pose=g.pose(); pose.pushMatrix(); pose.translate(x,y); pose.scale(size,size);
        g.text(f,s,0,0,color,false); pose.popMatrix();
    }
    static void draw(GuiGraphicsExtractor g,Font f,long age,boolean playing){
        int mint=0xff22ffd1, faint=0xff56bba6;
        float scale=Math.min(1f,Math.min(g.guiWidth()*.56f/352,g.guiHeight()*.42f/159));
        float t=Math.max(0,1-Math.min(age/240f,(duration-age)/310f));
        int glitch=age<290 || age%1730<80 ? (int)(age/29%7)-3:0;
        var pose=g.pose(); g.nextStratum(); pose.pushMatrix();
        pose.translate(9+scale*(-380*t*t+glitch),9); pose.scale(scale,scale);
        g.fill(0,0,352,159,0xe603100f);
        for(int y=1;y<159;y+=3)g.fill(0,y,352,y+1,0x1700ffce);
        for(int i=0;i<13;i++){
            int x=224+(int)((i*53+age/80)%93),y=55+i*7;
            g.fill(x,y,x+8+i*2,y+1,glitch==0?0x2600ffbf:0x8800ffbf);
        }
        for(int x:new int[]{6,345})for(int y:new int[]{6,152}){
            g.fill(x,y==6?6:139,x+1,y==6?20:153,faint);
            g.fill(x==6?6:332,y,x==6?20:346,y+1,faint);
        }
        drawLogo(g);
        line(g,f,"REALITY ENGINE   //   V.01",60,12,.8f,faint);
        line(g,f,"ADMINISTRATOR: R.E.I.N.A.",60,23,1.35f,mint);
        line(g,f,"ABSOLUTE ADMINISTRATOR   //   ROOT",60,38,.78f,faint);
        g.fill(16,51,336,52,0xaa00cfa6);
        if(boot){
            for(int i=0;i<5 && age>=i*480;i++)line(g,f,BOOT[i],17,60+i*12,1,mint);
            if(age>=2300){
                line(g,f,"Нейронная синхронизация завершена.",17,124,1,mint);
                line(g,f,"Администратор Рейна в сети. Добро пожаловать, оператор.",17,137,1,mint);
            }
        }else{
            line(g,f,"[ "+code+" ]",17,61,1,faint);
            line(g,f,title,15-glitch,81,2.1f,0xaa008679);
            line(g,f,title,18+glitch,79,2.1f,mint);
            if(playing)line(g,f,clock,18,106,1.25f,mint);
            line(g,f,note,18,129,1,mint);
        }
        for(int i=0;i<40*(duration-age)/duration;i++)g.fill(17+i*8,146,23+i*8,148,0xff00b99a);
        pose.popMatrix();
    }
}
