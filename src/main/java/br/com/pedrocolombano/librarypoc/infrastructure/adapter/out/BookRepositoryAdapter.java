package br.com.pedrocolombano.librarypoc.infrastructure.adapter.out;

import br.com.pedrocolombano.librarypoc.infrastructure.adapter.out.projection.BookProjection;
import br.com.pedrocolombano.librarypoc.infrastructure.entity.BookEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;

public interface BookRepositoryAdapter extends R2dbcRepository<BookEntity, Integer> {

    @Query("""
           SELECT
                   b.id,
                   b.name,
                   b.summary,
                   a.id        AS author_id,
                   a.name      AS author_name
             FROM books b
            INNER JOIN authors a
               ON a.id = b.author_id
           """)
    Flux<BookProjection> getBooks();

}
