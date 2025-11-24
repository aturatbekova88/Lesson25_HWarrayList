package serviceImpl;

import base.Database;
import models.Book;
import models.Library;
import service.BookService;

import java.util.ArrayList;
import java.util.List;

public class BookServiceImpl implements BookService {

    @Override
    public Book saveBook(Long libraryId, Book book) {
        for (Library l : Database.libraries) {
            if (l.getId() == libraryId) {
                l.getBooks().add(book);
            }
        }
        return book;
    }

    @Override
    public List<Book> getAllBooks(Long libraryId) {
        for (Library l : Database.libraries) {
            if (l.getId() == libraryId) {
                return l.getBooks();
            }
        }
        return new ArrayList<>();
    }

    @Override
    public Book getBookById(Long libraryId, Long bookId) {
        try {
            if (libraryId <= 0 || bookId <= 0) {
                throw new RuntimeException("Ошибка, ID не должен быть меньше 0 или же равнятся 0 ");
            }
            for (Library library : Database.libraries) {
                if (library.getId() == libraryId) {
                    for (Book book : library.getBooks()) {
                        if (book.getId() == bookId) {
                            return book;
                        }
                    }
                }
            }

        } catch (RuntimeException e) {
            e.getMessage();
        } finally {
            System.out.println();
        }
        return null;
    }

    @Override
    public String deleteBook(Long libraryId, Long bookId) {
        try {
            if (libraryId <= 0) {
                throw new RuntimeException("Ошибка, ID не должен быть меньше 0 или же равнятся 0");
            }

            for (Library library : Database.libraries) {
                if (library.getId() == libraryId) {
                    boolean isTrue = library.getBooks().removeIf(book -> book.getId() == bookId);
                    if (isTrue) {
                        return "удалено";
                    }
                } else {
                    return "не существует такого ID";
                }
            }
        } catch (RuntimeException e) {
            e.getMessage();
        }
        return null;
    }


    @Override
    public void clearBooksByLibraryId(Long libraryId) {
        try {
            if (libraryId <= 0) {
                throw new RuntimeException("Ошибка, ID не должен быть меньше 0 или же равнятся 0");
            }
            for (Library library : Database.libraries) {
                if (library.getId() == libraryId) {
                    library.getBooks().clear();
                    System.out.println("удалено");
                } else {
                    System.out.println("не существует такого ID");
                }
            }
        } catch (RuntimeException e) {
            e.getMessage();
        }
    }
}
