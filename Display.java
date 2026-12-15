package reina;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import java.util.Locale;

public final class Display {
    static final Identifier LOGO=Identifier.fromNamespaceAndPath("reina","textures/logo.png");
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
        g.blit(RenderPipelines.GUI_TEXTURED,LOGO,16,10,0f,0f,36,36,36,36);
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
