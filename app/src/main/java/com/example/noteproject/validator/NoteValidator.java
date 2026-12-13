package com.example.noteproject.validator;

public class NoteValidator {

    /**
     * [RF02] Valida os dados de uma anotação antes de salvar
     * @param titulo Título da nota (não pode ser vazio)
     * @param conteudo Conteúdo da nota (não pode ser vazio)
     * @throws InvalidDataException se algum dado for inválido
     */
    public static void validar(String titulo, String conteudo) throws InvalidDataException{
        if(titulo == null || titulo.trim().isEmpty()){
            throw new InvalidDataException("O título da nota não pode estar vazio.");
        }

        if(conteudo == null || conteudo.trim().isEmpty()){
            throw new InvalidDataException("O conteúdo não pode estar vazio.");
        }
    }
}
