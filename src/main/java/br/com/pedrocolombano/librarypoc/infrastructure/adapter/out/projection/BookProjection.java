package br.com.pedrocolombano.librarypoc.infrastructure.adapter.out.projection;

public record BookProjection(Long id,
                             String name,
                             String summary,
                             Long authorId,
                             String authorName) {

}
