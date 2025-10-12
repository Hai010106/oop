public class Introduction {
    public static void main(String[] args) {
        // Thông tin cá nhân
        System.out.println("Phạm Ngọc Hải \t 24020118 \t 2526I_INT2204_1 \t Hai010106 \t heyhey01012006@gmail.com");

        // In 20 dòng theo yêu cầu
        for (int i = 9; i > 0; i--) {
            if (i > 1) {
                System.out.println(i + " bottles of beer on the wall, " + i + " bottles of beer.");
                System.out.println("Take one down, pass it around,");
                System.out.println((i - 1) + (i - 1 == 1 ? " bottle" : " bottles") + " of beer on the wall, " + (i - 1) + (i - 1 == 1 ? " bottle" : " bottles") + " of beer.");
                System.out.println("Take one down, pass it around,");
            } else {
                System.out.println("1 bottle of beer on the wall, 1 bottle of beer.");
                System.out.println("Take one down, pass it around,");
                System.out.println("No more bottles of beer on the wall.");
            }
        }
    }
}
