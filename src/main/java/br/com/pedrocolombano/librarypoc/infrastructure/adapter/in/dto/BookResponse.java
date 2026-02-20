package br.com.pedrocolombano.librarypoc.infrastructure.adapter.in.dto;

public record BookResponse(String id,
                           String name,
                           String summary,
                           AuthorResponse author) {
}
