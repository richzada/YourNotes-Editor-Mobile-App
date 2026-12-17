# YourNotes Editor (Mobile App)
## Aplicativo mobile nativo para gerenciamento de anotações diárias com persistência local em banco de dados SQLite, arquitetura em camadas, validações com exceções customizadas, testes unitários automatizados e interface intuitiva em cartões (CardView).

* **Instituição**: SENAI Feira de Santana
* **Projeto**: YourNotes Editor (Mobile App)
* **Curso**: Desenvolvimento de Sistemas
* **Turma**: G101662
* **Prof°**: Jonathas dos Santos Carneiro

# DEMONSTRAÇÃO PRÁTICA
## https://github.com/user-attachments/assets/34edd936-402b-4e32-bfdf-85fb773b23ae


## 1\. Visão Geral e Objetivo do Projeto
O YourNote Editor é um aplicativo Android desenvolvido em Java e Layouts XML como projeto final da disciplina de Desenvolvimento Android. O objetivo principal da aplicação é permitir o controle completo (CRUD) de anotações pessoais, garantindo a retenção permanente das informações no dispositivo móvel, mesmo após o encerramento do aplicativo.
A aplicação foi estruturada seguindo boas práticas de arquitetura de software, separando responsabilidades entre camadas de visão (**UI**), regras de negócio e validação (**Validator**), acesso a dados (**DAO**) e modelos de domínio (**Model**).
## Principais Destaques
  - Interface Gráfica: Construída com RecyclerView, CardView com bordas arredondadas
  - Persistência de Dados: Banco de dados relacional **SQLite** gerenciado via **SQLiteOpenHelper** e comandos SQL parametrizados com marcação de variáveis **(?)**
  - Tratamento de Erros e Validação: Validações de entrada em classe Java pura e exceção customizada InvalidDataException
  - Qualidade e Testes: Suíte de testes unitários com JUnit e documentação formal Javadoc.

## 2\. Requisitos Funcionais(RFs)

| Código | Descrição do Requisito Funcional
| ------ | --------------------------------
| **RF01** | O app deve permitir cadastrar uma nova nota informando um título e o conteúdo textual. |
| **RF02** | O app deve validar se o título e o conteúdo da nota foram preenchidos, lançando uma exceção customizada `InvalidDataException` caso algum campo esteja em branco |
| **RF03** | O app deve listar todas as notas cadastradas em uma lista expansível (`RecyclerView`) na tela principal, ordenadas das mais recentes para as mais antigas. |
| **RF04** | O app deve permitir visualizar e editar o título e o conteúdo de uma nota existente selecionada na lista. |
| **RF05** | O app deve permitir apagar uma nota existente armazenada no banco de dados. |
| **RF06** | O app deve solicitar confirmação do usuário através de um diálogo de alerta (`AlertDialog`) antes de efetivar a remoção de uma nota. |
| **RF07** | O app deve persistir todos os dados em um banco de dados SQLite local (`notes.db`), mantendo as notas salvas após o fechamento do app ou rotação da tela. |

## 3\. Arquitetura de Software e Estrutura do Projeto

O código-fonte está organizado sob o pacote principal `com.example.noteproject`, dividido nas seguintes camadas e responsabilidades:

```
com.example.noteproject/
├── adapter/
│   └── NoteAdapter.java          # Liga a lista de notas ao RecyclerView e aos ViewHolders
├── dao/
│   ├── DbHelper.java             # Criação e atualização das tabelas SQLite (SQLiteOpenHelper)
│   └── NoteDao.java              # Execução dos comandos SQL CRUD (adicionar, listar, buscar, atualizar, remover)
├── model/
│   └── Note.java                 # Entidade de domínio (id, titulo, conteudo)
├── ui/
│   ├── MainActivity.java         # Tela principal: exibe RecyclerView, botão de nova nota e escuta cliques
│   └── EditNoteActivity.java     # Tela de edição/cadastro: lê inputs, executa validação e chama o DAO
└── validator/
    ├── InvalidDataException.java # Exceção customizada para falhas de validação de dados
    └── NoteValidator.java        # Regras de negócio puras (sem dependências do framework Android)
```

## 4\. Matriz de Rastreabilidade

A matriz de rastreabilidade estabelece o vínculo direto entre cada **Requisito Funcional**, a **Classe/Método** responsável por sua execução no código-fonte e o **Teste** (Unitário automatizado com JUnit ou Manual verificado na interface) que atesta seu cumprimento.

| Requisito | Descrição do Requisito                       | Mapeamento no Código (Classe e Método)                                           | Teste de Verificação                                                                                                                                                       |
| --------- | -------------------------------------------- | -------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------                   |
| **RF01**  | Cadastrar nova nota (título e conteúdo)      | `NoteDao.adicionar(Note note)` `EditNoteActivity.saveNote()`                     | `NoteValidatorTest.validar_dadosValidos_passa()` *(JUnit)*                                                                                    |
| **RF02**  | Validar campos obrigatórios e lançar exceção | `NoteValidator.validar(String titulo, String conteudo)`                          | `NoteValidatorTest.validar_tituloVazio_lancaExcecao()` `NoteValidatorTest.validar_conteudoVazio_lancaExcecao()` *(JUnit)*                     |
| **RF03**  | Listar notas cadastradas no RecyclerView     | `NoteDao.listar()` `NoteAdapter.onBindViewHolder(...)` `MainActivity.onResume()` | **Teste Manual 01**: Inserir notas e verificar renderização nos cartões do `RecyclerView`.                                                                                 |
| **RF04**  | Carregar e editar nota existente             | `NoteDao.buscarPorId(int id)` `NoteDao.atualizar(Note note)`                     | `NoteValidatorTest.validar_dadosEdicaoValidos_passa()` \*(JUnit)\* **Teste Manual 02**: Clique na nota, alteração do texto e confirmação de atualização. |
| **RF05**  | Apagar nota do banco de dados                | `NoteDao.excluir(int id)`                                                        | **Teste Manual 03**: Remover nota e verificar atualização na lista e no `Database Inspector`.                                                                              |
| **RF06**  | Confirmar remoção com AlertDialog            | `MainActivity.confirmarExclusao(Note note)`                                      | **Teste Manual 04**: Pressionar e segurar nota (clique longo), verificar caixa de diálogo e ação de confirmação.                                                   |
| **RF07**  | Persistir dados no SQLite                    | `DbHelper.onCreate(SQLiteDatabase db)` `NoteDao`                                 | **Teste Manual 05**: Reiniciar o aplicativo no emulador e confirmar permanência dos registros.                                                                     |

## 5\. Relato de Defeito Corrigido com o Depurador
Durante o ciclo de desenvolvimento e testes da aplicação, um defeito crítico relacionado à edição de uma nota já existente surgiu. Utilizando o **debugger** e mensagens de log no **Logcat** o erro foi identificado.

5.1 Sintoma do Problema
Ao cadastrar a primeira nota no aplicativo (que é gerada com **ID = 1** no SQLite) e tentar visualizá-la ou editá-la clicando sobre o cartão, a `EditNoteActivity` abria com os campos todos em brancos (as informações não eram visíveis por dentro da nota, apesar que se eu editasse, aquela nota em específico atualizava). Mas, quando notas seguintes eram criadas, a visualização por dentro delas acontecia normalmente.

5.2 Processo de Investigação no Depurador
  1.  Foi inserido um *breakpoint* no arquivo `EditNoteActivity.java`, exatamente onde a Activity lê a intenção recebida da `MainActivity`: 
```
noteId = getIntent().getIntExtra("id", -1);
```
  2. * O aplicativo foi executado em modo de depuração (**Debug**).
  3. * Ao clicar na primeira nota da lista (`ID = 1`), a execução pausou no *breakpoint*. No painel **Variables**, confirmou-se que a variável `noteId` recebeu o valor `1`.
  4. * Utilizando o comando **Step Over (`F8`)**, avançou-se para a linha de verificação condicional. Observou-se que o fluxo de execução saltava para fora do bloco condicional, ignorando as chamadas `dao.buscarPorId(noteId)` e `etTitulo.setText(...)`.

### 5.3 Causa Raiz (Defeito no Código)
No arquivo `EditNoteActivity.java`, a instrução condicional continha um erro de digitação no operador lógico de comparação:
```
// Código com defeito:
noteId = getIntent().getIntExtra("id", -1);
if (noteId != 1) { // Quando noteId era igual a 1, a condição (1 != 1) dava FALSE e pulava a busca no banco!
  Note existentNote = dao.buscarPorId(noteId);
  if (existentNote != null) {
    etTitulo.setText(existentNote.getTitulo());
    etConteudo.setText(existentNote.getConteudo());
  }
}
```
Após a alteração e reexecução, a primeira nota (ID 1) passou a ser carregada e exibida com sucesso na tela de edição.

## 6\. Testes Unitários e Qualidade de Código

### 6.1 Testes Unitários com JUnit 4
As regras de validação do aplicativo foram isoladas na classe Java pura `NoteValidator.java` (localizada fora da camada de UI) para permitir a execução de testes unitários rápidos diretamente na JVM local, sem a necessidade de instanciar o emulador Android.

Os testes foram escritos no pacote `app/src/test/kotlin+java/com.example.noteprojetct/validator/NoteValidatorTest.java`:

```
package com.example.noteproject;

import static org.junit.Assert.assertThrows;

import com.example.noteproject.validator.InvalidDataException;
import com.example.noteproject.validator.NoteValidator;

import org.junit.Test;

public class NoteValidatorTest {

    // [RF01] Título é obrigatório
    @Test
    public void rf01_tituloVazio_lancaExcecao(){
        InvalidDataException e = assertThrows(InvalidDataException.class, () -> {
            NoteValidator.validar("", "Conteúdo válido");
        });
    }

    // [RF02] Conteúdo também é obrigatório
    @Test
    public void rf02_conteudoVazio_lancaExcecao(){
        InvalidDataException e = assertThrows(InvalidDataException.class, () -> {
            NoteValidator.validar("Título válido", "");
        });
    }

    // [RF03] Dados válidos passam sem exceção
    @Test
    public void rf03_dadosValidos_passamSemExcecao() throws Exception{
        NoteValidator.validar("Projeto final", "RF03: Dados válidos");
    }
}
```

### 6.2 Documentação Javadoc
As classes da camada de dados (`NoteDao`) e de validação (`NoteValidator`) foram documentadas no padrão Javadoc com as tags `@param`, `@return` e `@throws`.

Exemplo de documentação no `NoteValidator.java`:

```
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
```


