package br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.mapper;

import br.com.pedrocolombano.librarypoc.domain.model.Author;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.dto.AuthorResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorResponseMapper {

    AuthorResponse toAuthorResponse(Author author);

}
