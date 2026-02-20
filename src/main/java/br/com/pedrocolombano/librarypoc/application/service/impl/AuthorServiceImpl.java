package br.com.pedrocolombano.librarypoc.application.service.impl;

import br.com.pedrocolombano.librarypoc.application.exception.NotFoundException;
import br.com.pedrocolombano.librarypoc.application.mapper.AuthorMapper;
import br.com.pedrocolombano.librarypoc.application.service.AuthorService;
import br.com.pedrocolombano.librarypoc.domain.model.Author;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.dto.AuthorRequest;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.out.AuthorRepositoryAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorMapper authorMapper;
    private final AuthorRepositoryAdapter authorRepository;

    @Override
    public Flux<Author> getAuthors() {
        return authorRepository.findAll()
                               .map(authorMapper::toAuthor);
    }

    @Override
    public Mono<Author> getAuthorById(Long id) {
        return authorRepository.findById(id)
                               .map(authorMapper::toAuthor)
                               .switchIfEmpty(Mono.error(new NotFoundException("Author not found with id: " + id)));
    }

    @Override
    public Mono<Author> createAuthor(AuthorRequest request) {
        return Mono.fromCallable(() -> authorMapper.toEntity(request))
                   .flatMap(authorRepository::save)
                   .map(authorMapper::toAuthor);
    }
}
