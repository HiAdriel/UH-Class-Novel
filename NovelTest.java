public class NovelTest {
    public static void main(String[] args) {
        Novel novel1 = new Novel("The Great Gatsby", 123456, 150000, "F. Scott Fitzgerald", "Classic");
        Novel novel2 = new Novel("To Kill a Mockingbird", 789012, 200000, "Harper Lee", "Fiction");
        Novel novel3 = new Novel("1984", 345678, 180000, "George Orwell", "Dystopian");

        novel1.displayInfo();
        novel2.displayInfo();
        novel3.displayInfo();
    }
}
