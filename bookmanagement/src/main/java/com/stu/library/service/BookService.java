package com.stu.library.service;

import com.stu.library.dao.BookDao;
import com.stu.library.entity.Book;

import java.util.List;

public class BookService {

    public boolean addBook(Book book) {
        return BookDao.addBook(book);
    }

    public boolean updateBook(
            long id,
            Book book) {

        return BookDao.updateBook(
                id,
                book
        );
    }

    public boolean deleteBook(
            long id) {

        return BookDao.deleteBook(id);
    }

    public List<Book> findBooksByAuthor(
            String author) {

        return BookDao.findBooksByAuthor(
                author
        );
    }

    public List<Book> listAllBooks() {

        return BookDao.listAllBooks();
    }
}