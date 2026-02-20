package br.com.pedrocolombano.librarypoc.infrastructure.adapter.in;

import br.com.pedrocolombano.librarypoc.application.service.BookService;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.dto.BookResponse;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.mapper.BookResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequiredArgsConstructor
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final BookResponseMapper bookResponseMapper;

    @GetMapping
    public Flux<BookResponse> getBooks() {
        return bookService.getBooks()
                          .map(bookResponseMapper::toResponse);
    }

}
