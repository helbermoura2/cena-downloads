package br.com.nivo.volume;

/**
 * Matemática pura do NIVO: percentual de volume e encaixe lateral.
 * Sem dependência de Android para poder ser testada isoladamente.
 */
final class VolumeMath {
    private VolumeMath() {}

    static int clampPercent(int percent) {
        return Math.max(0, Math.min(100, percent));
    }

    /** Percentual exibido para um índice do sistema (0..max). */
    static int percentOf(int index, int max) {
        if (max <= 0) return 0;
        int safe = Math.max(0, Math.min(max, index));
        return clampPercent((int) Math.round(100.0 * safe / max));
    }

    /** Índice do sistema mais próximo de um percentual (0..100). */
    static int indexForPercent(int percent, int max) {
        if (max <= 0) return 0;
        return Math.max(0, Math.min(max,
                (int) Math.round(clampPercent(percent) * (double) max / 100.0)));
    }

    /** Um toque em + ou − anda exatamente 1 ponto percentual. */
    static int stepPercent(int percent, int delta) {
        return clampPercent(percent + (delta > 0 ? 1 : delta < 0 ? -1 : 0));
    }

    /**
     * Percentual que deve aparecer na tela. Se o último percentual pedido
     * pelo NIVO ainda corresponde ao índice atual do sistema, ele é mantido
     * (é o que permite andar de 1 em 1 mesmo em canais com poucos degraus).
     * Se o volume mudou por fora (botão físico, outro app), vale o real.
     */
    static int displayPercent(int targetPercent, int index, int max) {
        int actual = percentOf(index, max);
        if (targetPercent < 0 || max <= 0) return actual;
        if (indexForPercent(targetPercent, max) != Math.max(0, Math.min(max, index))) {
            return actual;
        }
        int halfStep = (int) Math.ceil(50.0 / max);
        return Math.abs(targetPercent - actual) <= halfStep
                ? clampPercent(targetPercent) : actual;
    }

    /** Verdadeiro quando o controle está mais perto da lateral direita. */
    static boolean isRightSide(int x, int width, int screenWidth) {
        return x + width / 2 >= screenWidth / 2;
    }

    /** X encaixado na lateral mais próxima, com uma pequena margem. */
    static int snapX(int x, int width, int screenWidth, int margin) {
        int safeMargin = Math.max(0, margin);
        int right = Math.max(safeMargin, screenWidth - width - safeMargin);
        return isRightSide(x, width, screenWidth) ? right : safeMargin;
    }

    /** X do painel expandido, ancorado na mesma lateral do controle. */
    static int panelX(boolean rightSide, int panelWidth, int screenWidth, int margin) {
        int safeMargin = Math.max(0, margin);
        return rightSide
                ? Math.max(safeMargin, screenWidth - panelWidth - safeMargin)
                : safeMargin;
    }
}
