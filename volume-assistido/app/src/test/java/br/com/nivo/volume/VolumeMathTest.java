package br.com.nivo.volume;

/**
 * Testes da matemática do NIVO, sem framework: rode com
 * javac VolumeMath.java VolumeMathTest.java && java br.com.nivo.volume.VolumeMathTest
 */
public final class VolumeMathTest {
    private static int checks;

    private static void eq(int expected, int actual, String label) {
        checks++;
        if (expected != actual) {
            throw new AssertionError(label + ": esperado " + expected + ", veio " + actual);
        }
    }

    private static void isTrue(boolean value, String label) {
        checks++;
        if (!value) throw new AssertionError(label);
    }

    public static void main(String[] args) {
        // Percentual <-> índice
        eq(0, VolumeMath.percentOf(0, 15), "zero");
        eq(100, VolumeMath.percentOf(15, 15), "máximo");
        eq(47, VolumeMath.percentOf(7, 15), "7 de 15");
        eq(44, VolumeMath.percentOf(66, 150), "66 de 150");
        eq(7, VolumeMath.indexForPercent(44, 15), "44% de 15");
        eq(66, VolumeMath.indexForPercent(44, 150), "44% de 150");
        eq(0, VolumeMath.indexForPercent(-5, 15), "percentual negativo");
        eq(15, VolumeMath.indexForPercent(140, 15), "percentual acima de 100");

        // Um toque = 1 ponto percentual, com limites
        eq(45, VolumeMath.stepPercent(44, 1), "sobe 1");
        eq(43, VolumeMath.stepPercent(44, -1), "desce 1");
        eq(100, VolumeMath.stepPercent(100, 1), "não passa de 100");
        eq(0, VolumeMath.stepPercent(0, -1), "não passa de 0");

        // Andar de 1 em 1 mesmo com poucos degraus (max 15):
        // o percentual pedido é mantido enquanto o índice não muda.
        int target = 44;
        int index = VolumeMath.indexForPercent(target, 15);
        for (int i = 0; i < 6; i++) {
            target = VolumeMath.stepPercent(
                    VolumeMath.displayPercent(target, index, 15), 1);
            index = VolumeMath.indexForPercent(target, 15);
            eq(45 + i, target, "sequência de 1 em 1, passo " + i);
        }

        // Mudança por fora (botão físico) manda no percentual exibido
        eq(53, VolumeMath.displayPercent(44, 8, 15), "volume mudou por fora");
        eq(47, VolumeMath.displayPercent(-1, 7, 15), "sem alvo salvo");

        // Encaixe lateral: nunca no meio
        eq(6, VolumeMath.snapX(10, 62, 1080, 6), "encaixa à esquerda");
        eq(1012, VolumeMath.snapX(900, 62, 1080, 6), "encaixa à direita");
        eq(1012, VolumeMath.snapX(540, 62, 1080, 6), "meio vai para a direita");
        isTrue(!VolumeMath.isRightSide(0, 62, 1080), "lado esquerdo");
        isTrue(VolumeMath.isRightSide(1018, 62, 1080), "lado direito");

        // Painel ancorado na mesma lateral
        eq(8, VolumeMath.panelX(false, 288, 1080, 8), "painel à esquerda");
        eq(784, VolumeMath.panelX(true, 288, 1080, 8), "painel à direita");

        System.out.println("VolumeMathTest: " + checks + " verificações OK");
    }
}
