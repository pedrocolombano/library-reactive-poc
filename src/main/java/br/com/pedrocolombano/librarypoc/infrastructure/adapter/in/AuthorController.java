package br.com.pedrocolombano.librarypoc.infrastructure.adapter.in;

import br.com.pedrocolombano.librarypoc.application.service.AuthorService;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.dto.AuthorRequest;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.dto.AuthorResponse;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.mapper.AuthorResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;
    private final AuthorResponseMapper authorResponseMapper;

    @GetMapping
    public Flux<AuthorResponse> getAuthors() {
        return authorService.getAuthors()
                            .map(authorResponseMapper::toAuthorResponse);
    }

    @GetMapping("/{id}")
    public Mono<AuthorResponse> getAuthorById(@PathVariable Long id) {
        return authorService.getAuthorById(id)
                            .map(authorResponseMapper::toAuthorResponse);
    }

    @PostMapping
    public Mono<AuthorResponse> createAuthor(@RequestBody AuthorRequest request) {
        return authorService.createAuthor(request)
                            .map(authorResponseMapper::toAuthorResponse);
    }

}
