public class UC3 {
    public static void main(String[] args) {
        String spacing = "  ";

        String line1 = String.join(spacing, " OOO ", " OOO ", "PPPP ", " SSSS");
        String line2 = String.join(spacing, "O   O", "O   O", "P   P", "S    ");
        String line3 = String.join(spacing, "O   O", "O   O", "PPPP ", " SSS ");
        String line4 = String.join(spacing, "O   O", "O   O", "P    ", "    S");
        String line5 = String.join(spacing, " OOO ", " OOO ", "P    ", "SSSS ");

        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);
        System.out.println(line4);
        System.out.println(line5);
    }
}