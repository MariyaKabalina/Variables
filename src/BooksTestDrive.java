public class BooksTestDrive {
    public static void main(String[] args) {
        Books[] myBooks = new Books[3];
        myBooks[0] = new Books();
        myBooks[1] = new Books();
        myBooks[2] = new Books();

        int x = 0;

        myBooks[0].title = "Плоды Java";
        myBooks[1].title = "Java Гэдсби";
        myBooks[2].title = "Сборник рецептов по Java";

        myBooks[0].author = "Bob";
        myBooks[1].author = "Sue";
        myBooks[2].author = "Jahn";

        while (x < 3) {
            System.out.println(myBooks[x].title);
            System.out.print(", author" + " ");
            System.out.println(myBooks[x].author);
            x = x + 1;
        }
    }
}
