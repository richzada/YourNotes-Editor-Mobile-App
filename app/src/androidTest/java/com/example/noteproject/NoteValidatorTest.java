package com.example.noteproject;

import static org.junit.Assert.assertThrows;

import com.example.noteproject.validator.InvalidDataException;
import com.example.noteproject.validator.NoteValidator;

import org.junit.Test;

public class NoteValidatorTest {

    // RF01: Título é obrigatório [10]
    @Test
    public void rf01_tituloVazio_lancaExcecao(){
        InvalidDataException e = assertThrows(InvalidDataException.class, () -> {
            NoteValidator.validar("", "Conteúdo válido");
        });
    }

    // RF02: Conteúdo também é obrigatório [10]
    @Test
    public void rf02_conteudoVazio_lancaExcecao(){
        InvalidDataException e = assertThrows(InvalidDataException.class, () -> {
            NoteValidator.validar("Título válido", "");
        });
    }

    // RF03: Dados válidos passam sem exceção [11]
    @Test
    public void rf03_dadosValidos_passamSemExcecao() throws Exception{
        NoteValidator.validar("Projeto final", "RF03: Dados válidos");
    }
}
