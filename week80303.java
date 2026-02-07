public class week80303 {
    public static void main(String[] args) {

        stuDent80303[] s = new stuDent80303[10];

        for (int i = 0; i < 10; i++) {
            System.out.println("\nStudent " + (i + 1));
            s[i] = new stuDent80303();
            s[i].sysTem3();
            s[i].total3();
            s[i].grade3();
        }

        for (int i = 0; i < 10; i++) {
            s[i].show3();
        }
    }
}
