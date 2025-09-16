public class NovelTest {
    public static void main(String[] args) {
        Novel book1 = new Novel(056, "White night", "Fyodor dosto", "Romance", 1995);
        Novel book2 = new Novel(250909, "Dark night", "ELMIRA", "Romance, SAD", 2008);

        book1.display();
        System.out.println();
        book2.display();

    }
}
