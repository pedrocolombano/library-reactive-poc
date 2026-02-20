package br.com.pedrocolombano.librarypoc.application.service;

import br.com.pedrocolombano.librarypoc.domain.model.Author;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.dto.AuthorRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AuthorService {

    Flux<Author> getAuthors();
    Mono<Author> getAuthorById(Long id);
    Mono<Author> createAuthor(AuthorRequest request);
}
