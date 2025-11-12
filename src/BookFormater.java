// Дан массив пар названий книг и авторов.
// Необходимо привести каждую пару в строку вида: "Название книги" Имя Отчество Фамилия автора

import java.util.Arrays;

public class BookFormater {
    public static void main(String[] args) {
        String[][] books = {
                {"Капитанская дочка", "Александр Сергеевич Пушкин"},
                {"Мертвые души", "Николай Васильевич Гоголь"},
                {"Война и мир", "Лев Толстой"}
        };

        Arrays.stream(books)
                .map(BookFormater::bookFormater)
                .forEach(System.out::println);
    }

    public static String bookFormater(String[] book) {
        if (book.length != 2) {
            throw new IllegalArgumentException("Должна быть пара из названия и автора книги");
        }

        String title = book[0];
        String author = book[1];

        return String.format("\"%s\" %s", title, author);
    }
}
