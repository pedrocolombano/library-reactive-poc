package br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.mapper;

import br.com.pedrocolombano.librarypoc.domain.model.Book;
import br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.dto.BookResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookResponseMapper {

    BookResponse toResponse(Book book);

}
