import java.util.Scanner;

public class SafeCheck {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- SAFECHECK: ASSISTENTE DE SEGURANÇA DO TRABALHO ---");
        System.out.println("Responda com 'S' para Sim ou 'N' para Não.");
        System.out.println("-----------------------------------------------------");

        // Entrada de dados
        System.out.print("1. Existe ruído excessivo no ambiente? ");
        boolean ruido = scanner.nextLine().equalsIgnoreCase("S");

        System.out.print("2. Há manipulação de produtos químicos ou poeira? ");
        boolean quimico = scanner.nextLine().equalsIgnoreCase("S");

        System.out.print("3. Existe risco de queda de objetos ou batidas na cabeça? ");
        boolean cabeca = scanner.nextLine().equalsIgnoreCase("S");

        System.out.print("4. O trabalho exige proteção para os olhos (faíscas/estilhaços)? ");
        boolean olhos = scanner.nextLine().equalsIgnoreCase("S");

        // Resultado
        System.out.println("\n=====================================================");
        System.out.println("📋 RELATÓRIO DE RECOMENDAÇÕES TÉCNICAS:");
        System.out.println("=====================================================");

        if (!ruido && !quimico && !cabeca && !olhos) {
            System.out.println("- Nenhum risco crítico imediato detectado.");
        } else {
            if (ruido) System.out.println("- [EPI] Protetor Auricular adequado.");
            if (quimico) System.out.println("- [EPI] Máscara PFF2 e Luvas específicas.");
            if (cabeca) System.out.println("- [EPI] Capacete de Segurança.");
            if (olhos) System.out.println("- [EPI] Óculos de Proteção.");
        }

        System.out.println("\nSegurança em primeiro lugar!");
        System.out.println("=====================================================");

        scanner.close();
    }
}