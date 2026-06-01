package com.stu.library.dao;

import com.stu.library.config.DBUtility;
import com.stu.library.entity.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDao {

    public static boolean existsBook(
            String title,
            String author) {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = DBUtility.getConnection();

            ps = con.prepareStatement(
                    """
                    SELECT *
                    FROM books
                    WHERE LOWER(title)=LOWER(?)
                    AND LOWER(author)=LOWER(?)
                    """
            );

            ps.setString(1, title);
            ps.setString(2, author);

            rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            DBUtility.closeConnection(
                    rs,
                    ps,
                    con
            );
        }

        return false;
    }

    public static boolean addBook(
            Book book) {

        if (existsBook(
                book.getTitle(),
                book.getAuthor())) {

            System.out.println(
                    "Book already exists!"
            );

            return false;
        }

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = DBUtility.getConnection();

            ps = con.prepareStatement(
                    """
                    INSERT INTO books(
                    title,
                    author,
                    published_year,
                    price
                    )
                    VALUES(?,?,?,?)
                    """
            );

            ps.setString(
                    1,
                    book.getTitle()
            );

            ps.setString(
                    2,
                    book.getAuthor()
            );

            ps.setInt(
                    3,
                    book.getPublishedYear()
            );

            ps.setBigDecimal(
                    4,
                    book.getPrice()
            );

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            DBUtility.closeConnection(
                    null,
                    ps,
                    con
            );
        }

        return false;
    }


    public static boolean updateBook(
            long id,
            Book book) {

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = DBUtility.getConnection();

            ps = con.prepareStatement(
                    """
                    UPDATE books
                    SET title=?,
                        author=?,
                        published_year=?,
                        price=?
                    WHERE id=?
                    """
            );

            ps.setString(
                    1,
                    book.getTitle()
            );

            ps.setString(
                    2,
                    book.getAuthor()
            );

            ps.setInt(
                    3,
                    book.getPublishedYear()
            );

            ps.setBigDecimal(
                    4,
                    book.getPrice()
            );

            ps.setLong(5, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            DBUtility.closeConnection(
                    null,
                    ps,
                    con
            );
        }

        return false;
    }


    public static boolean deleteBook(
            long id) {

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con = DBUtility.getConnection();

            ps = con.prepareStatement(
                    """
                    DELETE FROM books
                    WHERE id=?
                    """
            );

            ps.setLong(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            DBUtility.closeConnection(
                    null,
                    ps,
                    con
            );
        }

        return false;
    }

    public static List<Book> findBooksByAuthor(
            String author) {

        List<Book> books =
                new ArrayList<>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = DBUtility.getConnection();

            ps = con.prepareStatement(
                    """
                    SELECT *
                    FROM books
                    WHERE LOWER(author)
                    LIKE LOWER(?)
                    """
            );

            ps.setString(
                    1,
                    "%" + author + "%"
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                Book book = new Book();

                book.setId(
                        rs.getLong("id")
                );

                book.setTitle(
                        rs.getString("title")
                );

                book.setAuthor(
                        rs.getString("author")
                );

                book.setPublishedYear(
                        rs.getInt(
                                "published_year")
                );

                book.setPrice(
                        rs.getBigDecimal(
                                "price")
                );

                books.add(book);
            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            DBUtility.closeConnection(
                    rs,
                    ps,
                    con
            );
        }

        return books;
    }

    public static List<Book> listAllBooks() {

        List<Book> books =
                new ArrayList<>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = DBUtility.getConnection();

            ps = con.prepareStatement(
                    """
                    SELECT *
                    FROM books
                    ORDER BY id
                    """
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                Book book = new Book();

                book.setId(
                        rs.getLong("id")
                );

                book.setTitle(
                        rs.getString("title")
                );

                book.setAuthor(
                        rs.getString("author")
                );

                book.setPublishedYear(
                        rs.getInt(
                                "published_year")
                );

                book.setPrice(
                        rs.getBigDecimal(
                                "price")
                );

                books.add(book);
            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            DBUtility.closeConnection(
                    rs,
                    ps,
                    con
            );
        }

        return books;
    }
}