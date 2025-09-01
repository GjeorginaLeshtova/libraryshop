package mk.finki.ukim.mk.lab.web.servelt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import mk.finki.ukim.mk.lab.model.Author;
import mk.finki.ukim.mk.lab.model.Book;
import mk.finki.ukim.mk.lab.service.AuthorService;
import mk.finki.ukim.mk.lab.service.BookService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "author-servlet",urlPatterns = {"/author"})
@AllArgsConstructor
public class АuthorServlet extends HttpServlet {
    private final SpringTemplateEngine springTemplateEngine;
private final BookService bookService;
private final AuthorService authorService;
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        IWebExchange webExchange = JakartaServletWebApplication.buildApplication(getServletContext()).buildExchange(req, resp);
        WebContext context =  new WebContext(webExchange);
        String isbn = req.getParameter("isbn");
        List<Author> authorsOfBook = bookService.findBookByIsbn(isbn).getAuthors();
        List<Author> authors= authorService.listAuthors();
       authors.removeAll(authorsOfBook);
        context.setVariable("authors",authors);
        context.setVariable("isbn",isbn);
        this.springTemplateEngine.process("authorList.html", context, resp.getWriter());
        authors.addAll(authorsOfBook);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       Long id = Long.valueOf(req.getParameter("authorId"));
        String isbn = req.getParameter("bookIsbn");
        bookService.addAuthorToBook(id,isbn);
        resp.sendRedirect("/bookDetails"+"?isbn="+isbn);
    }
}
