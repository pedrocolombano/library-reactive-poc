package br.com.pedrocolombano.librarypoc.domain.model;

public record Book(Long id,
                   String name,
                   String summary,
                   Author author) {
}
