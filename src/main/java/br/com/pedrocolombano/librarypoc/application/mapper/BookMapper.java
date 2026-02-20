package br.com.pedrocolombano.librarypoc.application.mapper;

import br.com.pedrocolombano.librarypoc.domain.model.Book;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.out.projection.BookProjection;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(source = "authorId", target = "author.id")
    @Mapping(source = "authorName", target = "author.name")
    Book toDomain(BookProjection projection);

}
