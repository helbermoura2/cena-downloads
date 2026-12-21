package br.com.nivo.volume;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Temas nativos do dock flutuante. Gradientes e formas são desenhados com
 * Android GradientDrawable: sem WebView, bibliotecas extras ou rastreamento.
 * O estilo "Liquid Glass" simula vidro translúcido; não lê pixels dos apps de fundo.
 */
final class ThemeStyles {
    static final String[] NAMES = {
        "Minimal", "Glass", "Neon", "Aurora", "RGB ∞",
        "Liquid Glass", "Titanium", "Carbon", "Synthwave",
        "Pearl", "Pixel", "Candy", "Néon gelo", "Néon violeta", "Néon lima",
        "Prisma RGB", "Halo RGB", "Ouro VIP", "Safira",
        "Esmeralda", "Rubi", "Obsidiana", "Galáxia"
    };
    static final String[] SYMBOLS = {
        "●","◌","✦","◈","∞","◉","⬡","▨","☾","◍","▣","♥","◇","✧","△",
        "⬢","◎","♛","◆","⬣","♦","⬟","✺"
    };
    private ThemeStyles(){}

    static int highlight(int style, int accent) {
        switch(style) {
            case 3: return 0xFFBD9FFF;
            case 5: return 0xFFB6F1FF;
            case 6: return 0xFFCCD7E4;
            case 7: return 0xFFB8FA77;
            case 8: return 0xFFFF5BCB;
            case 9: return 0xFF7789A4;
            case 10: return 0xFF9AFF74;
            case 11: return 0xFFFF91B9;
            case 12: return 0xFF66E9FF;
            case 13: return 0xFFD6A0FF;
            case 14: return 0xFFB7F952;
            case 15: return 0xFFFF5C8A;
            case 16: return 0xFF6EE7FF;
            case 17: return 0xFFF3C969;
            case 18: return 0xFF6EA8FF;
            case 19: return 0xFF4DE3A7;
            case 20: return 0xFFFF6B81;
            case 21: return 0xFFD7DEE8;
            case 22: return 0xFFC99CFF;
            default: return accent;
        }
    }
    static int tileBg(int style){
        switch(style){
            case 5:return 0xFF30465D;
            case 6:return 0xFF3D4653;
            case 7:return 0xFF182021;
            case 8:return 0xFF3B204D;
            case 9:return 0xFFE8EFF5;
            case 10:return 0xFF14291D;
            case 11:return 0xFF55364C;
            case 12:return 0xFF0B2530;
            case 13:return 0xFF24143C;
            case 14:return 0xFF1B2813;
            case 15:return 0xFF24142E;
            case 16:return 0xFF0B1622;
            case 17:return 0xFF241A08;
            case 18:return 0xFF0D1D3D;
            case 19:return 0xFF08251B;
            case 20:return 0xFF2B0E1B;
            case 21:return 0xFF0A0C10;
            case 22:return 0xFF1B1033;
            default:return 0xFF152334;
        }
    }
    /** Cores do botão para prévias desenhadas (Demo), espelhando applyDock. */
    static int[] previewColors(int style,int accent,boolean plus){
        switch(style){
            case 15:return plus?new int[]{0xFFFF5C8A,0xFFFFB84D,0xFF4DE3A7,0xFF4CA0FF,0xFFB06CFF}
                               :new int[]{0xFF24142E,0xFF10182B};
            case 16:return plus?new int[]{0xFF16283D,0xFF070D16}:new int[]{0xFF101B2A,0xFF05090F};
            case 17:return plus?new int[]{0xFFFFE9A8,0xFFF3C969,0xFFB9822E}
                               :new int[]{0xFF241A08,0xFF0D0A05};
            case 18:return plus?new int[]{0xFFB9D6FF,0xFF4C8DFF,0xFF173F9E}
                               :new int[]{0xFF10244D,0xFF07122B};
            case 19:return plus?new int[]{0xFFB8FFE0,0xFF2ED39B,0xFF0B7A55}
                               :new int[]{0xFF0A2E21,0xFF041A12};
            case 20:return plus?new int[]{0xFFFFD3DA,0xFFFF5C74,0xFFB3123F}
                               :new int[]{0xFF38101F,0xFF1C0510};
            case 21:return plus?new int[]{0xFF3A424E,0xFF0A0C10}:new int[]{0xFF171B21,0xFF05070A};
            case 22:return plus?new int[]{0xFFC99CFF,0xFF6EE7FF,0xFFFF7AC6}
                               :new int[]{0xFF1B1033,0xFF081426};
            default:return plus?new int[]{highlight(style,accent),highlight(style,accent)}
                               :new int[]{tileBg(style),tileBg(style)};
        }
    }
    static int previewInk(int style,boolean plus){
        if(!plus)return highlight(style,0xFF65DDFD);
        switch(style){
            case 16:return 0xFFDFF8FF;
            case 21:return 0xFFF2F5F9;
            case 12:case 13:case 14:return highlight(style,0xFF65DDFD);
            default:return 0xFF10131F;
        }
    }
    private static int d(Context c,float dp){return Ui.dp(c,dp);}
    private static GradientDrawable grad(Context c,int[] colors,float corner,int strokeColor,int strokeDp){
        GradientDrawable g=Ui.gradient(colors,d(c,corner),0);
        if(strokeDp>0)g.setStroke(d(c,strokeDp),strokeColor);
        return g;
    }
    private static GradientDrawable solid(Context c,int color,float corner,int strokeColor,int strokeDp){
        return Ui.rounded(color,d(c,corner),strokeColor,d(c,strokeDp));
    }
    /** Estilos com luz RGB animada (respeita o interruptor e a velocidade do RGB). */
    static boolean isAnimated(int style){
        return style==4 || style==15 || style==16 || style==22;
    }
    static void outlineButton(Context c,int style,int accent,float scale,TextView plus,TextView minus){
        if(style!=2&&style!=4&&style!=8&&(style<12||style>14))return;
        int light=highlight(style,accent);
        for(TextView button:new TextView[]{plus,minus}){
            button.setBackground(grad(c,new int[]{tileBg(style),0xFF080F19},18*scale,light,2));
            button.setTextColor(light);
        }
    }
    static void applyDock(Context c,int style,int accent,float scale,
                          LinearLayout dock,TextView plus,TextView minus,TextView mid){
        int buttonSize=Math.max(38,Math.min(92,Prefs.integer(c,"button_size",52)));
        int effective=(int)(buttonSize*scale);
        float pill=buttonSize*.40f*scale;
        float rounded=buttonSize*.57f*scale;
        int ink=0xFF07131D;
        plus.setTypeface(Typeface.create("sans-serif-medium",Typeface.BOLD));
        minus.setTypeface(Typeface.create("sans-serif-medium",Typeface.BOLD));
        dock.setElevation(0);

        switch(style){
            case 0: // Minimal: geométrico, sem efeitos ou brilho
                dock.setBackground(solid(c,0xFF141920,12*scale,0xFF384655,1));
                plus.setBackground(solid(c,accent,11*scale,0,0));
                minus.setBackground(solid(c,0xFF222D39,11*scale,0,0));
                plus.setTextColor(ink);minus.setTextColor(0xFFF2F5F9);mid.setTextColor(accent);
                break;
            case 1: // Glass: painel escuro, borda suave
                dock.setBackground(grad(c,new int[]{0xEE30475A,0xEF172434},23*scale,0xFF617A92,1));
                plus.setBackground(solid(c,accent,pill,0,0));
                minus.setBackground(solid(c,0xFF273A50,pill,0,0));
                plus.setTextColor(ink);minus.setTextColor(0xFFEEF8FF);mid.setTextColor(accent);
                break;
            case 2: // Neon: brilho colorido ao redor do corpo
                dock.setBackground(solid(c,0xFF090E19,23*scale,accent,2));
                dock.setElevation(d(c,9*scale));
                plus.setBackground(grad(c,new int[]{accent,0xFF48A7C9},pill,0,0));
                minus.setBackground(solid(c,0xFF132231,pill,accent,1));
                plus.setTextColor(ink);minus.setTextColor(accent);mid.setTextColor(accent);
                break;
            case 3: // Aurora: roxo profundo e tons aquáticos
                dock.setBackground(grad(c,new int[]{0xFF39305E,0xFF102E43,0xFF1A2942},26*scale,0xFFB89DFF,1));
                plus.setBackground(grad(c,new int[]{0xFFBFA5FF,0xFF75D4E8},rounded,0,0));
                minus.setBackground(solid(c,0xFF2D2D51,rounded,0xFF6D7DBD,1));
                plus.setTextColor(ink);minus.setTextColor(0xFFD5C9FF);mid.setTextColor(0xFFCFB9FF);
                break;
            case 4: // RGB ∞: cores atualizadas pelo serviço, quando habilitado
                dock.setBackground(solid(c,0xFF11111D,23*scale,accent,2));
                plus.setBackground(solid(c,accent,pill,0,0));
                minus.setBackground(solid(c,0xFF273A50,pill,0,0));
                plus.setTextColor(ink);minus.setTextColor(accent);mid.setTextColor(accent);
                break;
            case 5: // Liquid Glass: vidro translúcido com superfície acetinada
                dock.setBackground(grad(c,new int[]{0xC785A5BD,0xBF394B66,0xDA172536},30*scale,0xFFE2F7FF,1));
                plus.setBackground(grad(c,new int[]{0xD9FFFFFF,0x78A7E8FB},rounded,0xC9FFFFFF,1));
                minus.setBackground(grad(c,new int[]{0xAA6E8EA9,0x7B293E50},rounded,0xA1E8F6FF,1));
                plus.setTextColor(0xFF123046);minus.setTextColor(0xFFF7FCFF);mid.setTextColor(0xFFF6FDFF);
                dock.setElevation(d(c,10*scale));
                break;
            case 6: // Titanium: metal escovado por gradientes, sem textura de imagem
                dock.setBackground(grad(c,new int[]{0xFF596472,0xFF2E3744,0xFF151C26},17*scale,0xFFB0C1D1,1));
                plus.setBackground(grad(c,new int[]{0xFFDAE5F0,0xFF879BAE,0xFF5C7287},13*scale,0xFFE8F4FC,1));
                minus.setBackground(grad(c,new int[]{0xFF586879,0xFF242F3B},13*scale,0xFF73889A,1));
                plus.setTextColor(0xFF18232D);minus.setTextColor(0xFFF3F7FC);mid.setTextColor(0xFFD6DFE7);
                break;
            case 7: // Carbon: utilitário e discreto, sem exigir imagens externas
                dock.setBackground(solid(c,0xFF141A1B,8*scale,0xFF586660,1));
                plus.setBackground(solid(c,0xFF26312D,5*scale,0xFFB8FA77,1));
                minus.setBackground(solid(c,0xFF101919,5*scale,0xFF45584B,1));
                plus.setTypeface(Typeface.create("monospace",Typeface.BOLD));
                minus.setTypeface(Typeface.create("monospace",Typeface.BOLD));
                plus.setTextColor(0xFFB8FA77);minus.setTextColor(0xFFB8FA77);mid.setTextColor(0xFFB8FA77);
                break;
            case 8: // Synthwave: neon rosa + roxo, aspecto noturno retro-futurista
                dock.setBackground(grad(c,new int[]{0xFF4A255C,0xFF171329,0xFF261844},25*scale,0xFFFF62C8,2));
                dock.setElevation(d(c,12*scale));
                plus.setBackground(grad(c,new int[]{0xFFFF60C3,0xFF9E6CFF},rounded,0,0));
                minus.setBackground(solid(c,0xFF301943,rounded,0xFFAB7CFF,1));
                plus.setTextColor(0xFF230B37);minus.setTextColor(0xFFFFA6E1);mid.setTextColor(0xFFFF7CD6);
                break;
            case 9: // Pearl: claro e macio, alto contraste em superfícies claras
                dock.setBackground(grad(c,new int[]{0xFFF6FAFF,0xFFD7E1ED},28*scale,0xFFFFFFFF,1));
                plus.setBackground(grad(c,new int[]{0xFFE6D7FE,0xFFBCCFF5},rounded,0xFFFFFFFF,1));
                minus.setBackground(grad(c,new int[]{0xFFF4F7FB,0xFFCEDAE7},rounded,0xFFFFFFFF,1));
                plus.setTextColor(0xFF273856);minus.setTextColor(0xFF425775);mid.setTextColor(0xFF425775);
                dock.setElevation(d(c,7*scale));
                break;
            case 10: // Pixel: quinas quadradas e verde terminal
                dock.setBackground(solid(c,0xFF0A1711,0,0xFF83EE70,2));
                plus.setBackground(solid(c,0xFF9AFF74,0,0,0));
                minus.setBackground(solid(c,0xFF173021,0,0xFF9AFF74,1));
                plus.setTypeface(Typeface.create("monospace",Typeface.BOLD));
                minus.setTypeface(Typeface.create("monospace",Typeface.BOLD));
                plus.setTextColor(0xFF0A1811);minus.setTextColor(0xFFB4FFA0);mid.setTextColor(0xFF9AFF74);
                break;
            case 11: // Candy: botões doces de aspecto 3D e fundo vinho
                dock.setBackground(grad(c,new int[]{0xFF5A3D54,0xFF30273E},28*scale,0xFFF6A2C6,1));
                plus.setBackground(grad(c,new int[]{0xFFFFD2C3,0xFFFF91B9,0xFFD96ACB},rounded,0xFFFFE9EE,1));
                minus.setBackground(grad(c,new int[]{0xFF715271,0xFF473251},rounded,0xFFCC8EC4,1));
                plus.setTextColor(0xFF43213E);minus.setTextColor(0xFFFFE5F5);mid.setTextColor(0xFFFFB3D9);
                dock.setElevation(d(c,7*scale));
                break;
            case 12: case 13: case 14:
                int light=highlight(style,accent);
                dock.setBackground(grad(c,new int[]{tileBg(style),0xFF090F1A},23*scale,light,1));
                outlineButton(c,style,accent,scale,plus,minus);
                mid.setTextColor(light);
                break;
            case 15: // Prisma RGB: facetas em arco-íris, contorno animado pelo serviço
                dock.setBackground(solid(c,0xFF150E22,rounded,0xFFFF5C8A,2));
                dock.setElevation(d(c,12*scale));
                plus.setBackground(grad(c,new int[]{0xFFFF5C8A,0xFFFFB84D,0xFF4DE3A7,0xFF4CA0FF,0xFFB06CFF},rounded,0xFFFFFFFF,1));
                minus.setBackground(grad(c,new int[]{0xFF24142E,0xFF10182B},rounded,0xFF6EE7FF,2));
                plus.setTextColor(0xFF1B0B24);minus.setTextColor(0xFFBFF3FF);mid.setTextColor(0xFFFFD3E2);
                break;
            case 16: // Halo RGB: núcleo escuro com anel de luz animado
                dock.setBackground(solid(c,0xFF070D16,rounded,0xFF6EE7FF,2));
                dock.setElevation(d(c,12*scale));
                plus.setBackground(grad(c,new int[]{0xFF16283D,0xFF070D16},rounded,0xFF6EE7FF,3));
                minus.setBackground(grad(c,new int[]{0xFF101B2A,0xFF05090F},rounded,0xFFB06CFF,3));
                plus.setTextColor(0xFFDFF8FF);minus.setTextColor(0xFFE9DCFF);mid.setTextColor(0xFF9FEBFF);
                break;
            case 17: // Ouro VIP: preto profundo e metal dourado escovado
                dock.setBackground(grad(c,new int[]{0xFF2A1E08,0xFF0D0A05},17*scale,0xFFF3C969,1));
                dock.setElevation(d(c,10*scale));
                plus.setBackground(grad(c,new int[]{0xFFFFE9A8,0xFFF3C969,0xFFB9822E},15*scale,0xFFFFF3C4,1));
                minus.setBackground(grad(c,new int[]{0xFF241A08,0xFF0D0A05},15*scale,0xFFC79A45,1));
                plus.setTextColor(0xFF2A1B03);minus.setTextColor(0xFFF3C969);mid.setTextColor(0xFFF3C969);
                break;
            case 18: // Safira: gema azul profunda com brilho frio
                dock.setBackground(grad(c,new int[]{0xFF12295C,0xFF07122B},rounded,0xFF6EA8FF,1));
                dock.setElevation(d(c,10*scale));
                plus.setBackground(grad(c,new int[]{0xFFB9D6FF,0xFF4C8DFF,0xFF173F9E},rounded,0xFFDCEBFF,1));
                minus.setBackground(grad(c,new int[]{0xFF10244D,0xFF07122B},rounded,0xFF3E6FD6,1));
                plus.setTextColor(0xFF061633);minus.setTextColor(0xFFB9D6FF);mid.setTextColor(0xFF9CC2FF);
                break;
            case 19: // Esmeralda: verde-joia com luz interna
                dock.setBackground(grad(c,new int[]{0xFF0B3D2C,0xFF041A12},rounded,0xFF4DE3A7,1));
                dock.setElevation(d(c,10*scale));
                plus.setBackground(grad(c,new int[]{0xFFB8FFE0,0xFF2ED39B,0xFF0B7A55},rounded,0xFFDFFFF0,1));
                minus.setBackground(grad(c,new int[]{0xFF0A2E21,0xFF041A12},rounded,0xFF1F9E73,1));
                plus.setTextColor(0xFF032116);minus.setTextColor(0xFFB8FFE0);mid.setTextColor(0xFF7DEFC2);
                break;
            case 20: // Rubi: vermelho-joia com centro incandescente
                dock.setBackground(grad(c,new int[]{0xFF4A1024,0xFF1C0510},rounded,0xFFFF6B81,1));
                dock.setElevation(d(c,10*scale));
                plus.setBackground(grad(c,new int[]{0xFFFFD3DA,0xFFFF5C74,0xFFB3123F},rounded,0xFFFFE3E8,1));
                minus.setBackground(grad(c,new int[]{0xFF38101F,0xFF1C0510},rounded,0xFFC23A57,1));
                plus.setTextColor(0xFF33060F);minus.setTextColor(0xFFFFC2CC);mid.setTextColor(0xFFFF93A5);
                break;
            case 21: // Obsidiana: vidro vulcânico preto, fio prateado
                dock.setBackground(grad(c,new int[]{0xFF232830,0xFF05070A},15*scale,0xFF9AA7B8,1));
                dock.setElevation(d(c,10*scale));
                plus.setBackground(grad(c,new int[]{0xFF3A424E,0xFF0A0C10},13*scale,0xFFD7DEE8,1));
                minus.setBackground(grad(c,new int[]{0xFF171B21,0xFF05070A},13*scale,0xFF5B6775,1));
                plus.setTextColor(0xFFF2F5F9);minus.setTextColor(0xFFD7DEE8);mid.setTextColor(0xFFD7DEE8);
                break;
            case 22: // Galáxia: violeta, ciano e rosa cósmicos, contorno animado
                dock.setBackground(grad(c,new int[]{0xFF2B1650,0xFF0B1E3D,0xFF12082B},rounded,0xFFC99CFF,2));
                dock.setElevation(d(c,12*scale));
                plus.setBackground(grad(c,new int[]{0xFFC99CFF,0xFF6EE7FF,0xFFFF7AC6},rounded,0xFFFFFFFF,1));
                minus.setBackground(grad(c,new int[]{0xFF1B1033,0xFF081426},rounded,0xFF8F7BFF,2));
                plus.setTextColor(0xFF160A33);minus.setTextColor(0xFFDCCBFF);mid.setTextColor(0xFFDCCBFF);
                break;
            default: applyDock(c,1,accent,scale,dock,plus,minus,mid);
        }
    }
}
