public class TestArrays {
    public static void main(String[] args) {
        int[] index = new int[4];
        index[0] = 0;
        index[1] = 1;
        index[2] = 2;
        index[3] = 3;

        String[] islands = new String[4];
        islands[0] = "Бермуды";
        islands[1] = "Фиджи";
        islands[2] = "Таити";
        islands[3] = "Галапагоссы";

        int y = 0;
        int ref = 0;
        while (y < 4) {
            ref = index[y];
            System.out.print("острова = ");
            System.out.println(islands[ref]);
            y = y + 1;
        }
    }
}
