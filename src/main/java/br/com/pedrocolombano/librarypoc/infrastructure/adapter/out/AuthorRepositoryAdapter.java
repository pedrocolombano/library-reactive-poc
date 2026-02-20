package br.com.pedrocolombano.librarypoc.infrastructure.adapter.out;

import br.com.pedrocolombano.librarypoc.infrastructure.entity.AuthorEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;

public interface AuthorRepositoryAdapter extends R2dbcRepository<AuthorEntity, Long> {
}
