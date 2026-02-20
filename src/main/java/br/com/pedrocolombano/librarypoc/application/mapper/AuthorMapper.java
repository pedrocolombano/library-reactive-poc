package br.com.pedrocolombano.librarypoc.application.mapper;

import br.com.pedrocolombano.librarypoc.domain.model.Author;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.dto.AuthorRequest;
import br.com.pedrocolombano.librarypoc.infrastructure.entity.AuthorEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    AuthorEntity toEntity(AuthorRequest request);
    Author toAuthor(AuthorEntity entity);

}
