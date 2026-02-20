package br.com.pedrocolombano.librarypoc.application.service.impl;

import br.com.pedrocolombano.librarypoc.application.mapper.BookMapper;
import br.com.pedrocolombano.librarypoc.application.service.BookService;
import br.com.pedrocolombano.librarypoc.domain.model.Book;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.out.BookRepositoryAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookMapper bookMapper;
    private final BookRepositoryAdapter bookRepositoryAdapter;

    @Override
    public Flux<Book> getBooks() {
        return bookRepositoryAdapter.getBooks()
                                    .map(bookMapper::toDomain);
    }
}
