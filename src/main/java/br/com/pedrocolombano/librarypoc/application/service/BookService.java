package br.com.pedrocolombano.librarypoc.application.service;

import br.com.pedrocolombano.librarypoc.domain.model.Book;
import reactor.core.publisher.Flux;

public interface BookService {

    Flux<Book> getBooks();
}
