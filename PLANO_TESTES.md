# Plano de Testes

## 1. Ferramentas

| Ferramenta | Uso |
| --- | --- |
| Java 17 | Execucao e compilacao do projeto |
| Maven | Build, gerenciamento de dependencias e execucao dos testes |
| Maven Checkstyle Plugin | Verificacao estatica do codigo |
| JUnit 5 | Testes unitarios e de componente |
| Maven Surefire Plugin | Execucao dos testes unitarios (`*Test`) |
| Maven Failsafe Plugin | Execucao dos testes de componente/integracao (`*IT`) |
| GitHub Actions | Integracao continua obrigatoria do projeto |

## 2. Procedimentos

1. Criar uma branch a partir da `main`.
2. Implementar a alteracao ou correcao desejada.
3. Executar localmente:
   - `mvn validate` para verificacao estatica.
   - `mvn test` para testes unitarios.
   - `mvn verify` para testes unitarios, teste de componente e validacao completa.
4. Fazer commit somente com codigo, testes e documentacao relacionados a alteracao.
5. Abrir um Pull Request para a `main`.
6. Aguardar o GitHub Actions concluir com sucesso.
7. Revisar o Pull Request e corrigir falhas apontadas pelo CI.
8. Fazer merge apenas depois da aprovacao e do CI verde.

## 3. Requisitos, Restricoes e Configuracoes

| Item | Definicao |
| --- | --- |
| Versao do Java | Java 17 |
| Build local | Maven 3.x |
| Sistema operacional | Independente, validado no CI com Ubuntu |
| Dependencias externas | Baixadas pelo Maven a partir do `pom.xml` |
| Banco de dados | Nao utilizado; a classe `BD` usa listas em memoria |
| API HTTP | Nao existe no projeto; o teste de componente valida a API publica das classes Java |
| Classes de teste unitario | Nomeadas como `*Test.java` |
| Classes de teste de componente | Nomeadas como `*IT.java` |
| Comando principal de CI | `mvn -B verify` |

## 4. Matriz de Funcionalidades Versus Testes

| Funcionalidade | Teste unitario | Teste de componente |
| --- | --- | --- |
| Criar livro com codigo, titulo, disponibilidade, prateleira e usuario | `LivroTest.deveCriarLivroComDadosBasicos` | `BibliotecaComponentIT.deveExecutarFluxoDeCadastroEmprestimoEDevolucaoDaBiblioteca` |
| Alterar disponibilidade de livro | `LivroTest.deveAtualizarDisponibilidadeDoLivro` | `BibliotecaComponentIT.deveExecutarFluxoDeCadastroEmprestimoEDevolucaoDaBiblioteca` |
| Registrar emprestimo | `EmprestimoTest.deveRegistrarEmprestimoMarcandoLivrosComoIndisponiveis` | `BibliotecaComponentIT.deveExecutarFluxoDeCadastroEmprestimoEDevolucaoDaBiblioteca` |
| Impedir emprestimo de livro indisponivel | `EmprestimoTest.naoDeveAdicionarLivroJaIndisponivelAoEmprestimo` | Nao aplicado |
| Devolver livros | `EmprestimoTest.deveDevolverLivrosMarcandoEmprestimoComoFinalizado` | `BibliotecaComponentIT.deveExecutarFluxoDeCadastroEmprestimoEDevolucaoDaBiblioteca` |
| Contabilizar livros emprestados por usuario | `UsuarioTest.deveContabilizarLivrosJaEmprestados` | Nao aplicado |
| Pesquisar livro por codigo | `UsuarioTest.devePesquisarLivroPorCodigoNosEmprestimosDoUsuario` | Nao aplicado |
| Listar emprestimos ativos | `UsuarioTest.deveListarSomenteEmprestimosAtivos` | Nao aplicado |
| Listar livros nao disponiveis | `UsuarioTest.deveListarLivrosNaoDisponiveis` | `BibliotecaComponentIT.deveExecutarFluxoDeCadastroEmprestimoEDevolucaoDaBiblioteca` |
| Trocar livro de prateleira | `ServicosTest.deveTrocarLivroDePrateleira` | Nao aplicado |
| Fluxo de biblioteca em memoria com usuarios, livros, emprestimos e devolucoes | Nao aplicado | `BibliotecaComponentIT.deveExecutarFluxoDeCadastroEmprestimoEDevolucaoDaBiblioteca` |

## 5. Criterios de Aceite

O projeto e considerado aprovado quando:

1. `mvn validate` termina sem falhas.
2. `mvn test` termina sem falhas.
3. `mvn verify` termina sem falhas.
4. O workflow do GitHub Actions termina com sucesso no Pull Request.
