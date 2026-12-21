package br.com.nivo.volume;

import java.util.HashSet;
import java.util.Set;

/**
 * Testes do catálogo de estilos, sem framework: rode com android.jar no
 * classpath (só os métodos puros são exercitados, nenhum stub é chamado).
 */
public final class ThemeStylesTest {
    private static int checks;

    private static void isTrue(boolean value, String label) {
        checks++;
        if (!value) throw new AssertionError(label);
    }

    public static void main(String[] args) {
        // 15 estilos antigos + 8 novos = 23, nomes e símbolos alinhados
        isTrue(ThemeStyles.NAMES.length == 23, "23 estilos");
        isTrue(ThemeStyles.SYMBOLS.length == ThemeStyles.NAMES.length,
                "símbolos alinhados aos nomes");
        Set<String> seen = new HashSet<>();
        for (String name : ThemeStyles.NAMES) {
            isTrue(name != null && !name.trim().isEmpty(), "nome não vazio");
            isTrue(seen.add(name), "nome único: " + name);
        }
        String[] novos = {"Prisma RGB", "Halo RGB", "Ouro VIP", "Safira",
                "Esmeralda", "Rubi", "Obsidiana", "Galáxia"};
        for (int i = 0; i < novos.length; i++) {
            isTrue(novos[i].equals(ThemeStyles.NAMES[15 + i]),
                    "novo estilo na posição " + (15 + i) + ": " + novos[i]);
        }
        // Luz RGB animada só nos estilos RGB
        isTrue(ThemeStyles.isAnimated(4), "RGB ∞ anima");
        isTrue(ThemeStyles.isAnimated(15), "Prisma RGB anima");
        isTrue(ThemeStyles.isAnimated(16), "Halo RGB anima");
        isTrue(ThemeStyles.isAnimated(22), "Galáxia anima");
        for (int style : new int[]{0, 1, 2, 3, 5, 12, 17, 18, 19, 20, 21}) {
            isTrue(!ThemeStyles.isAnimated(style), "estilo " + style + " não anima");
        }
        // Todo estilo tem destaque, fundo de cartão e cores de prévia opacos
        for (int style = 0; style < ThemeStyles.NAMES.length; style++) {
            isTrue((ThemeStyles.highlight(style, 0xFF65DDFD) >>> 24) == 0xFF,
                    "destaque opaco " + style);
            isTrue((ThemeStyles.tileBg(style) >>> 24) == 0xFF,
                    "fundo opaco " + style);
            for (boolean plus : new boolean[]{true, false}) {
                int[] colors = ThemeStyles.previewColors(style, 0xFF65DDFD, plus);
                isTrue(colors.length >= 2, "prévia com gradiente " + style);
                for (int color : colors) {
                    isTrue((color >>> 24) == 0xFF, "cor de prévia opaca " + style);
                }
            }
        }
        System.out.println("ThemeStylesTest: " + checks + " verificações OK");
    }
}
