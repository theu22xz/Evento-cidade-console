# Eventos da Cidade

Exercício acadêmico em Java para cadastrar e consultar eventos pelo terminal. Foi realizado com apoio de IA durante a graduação, depois de uma introdução à linguagem.

## O que está no código

- Cadastro e listagem de eventos, incluindo eventos ativos e finalizados.
- Opções para consultar eventos e acompanhar participações pelo terminal.
- Persistência local dos eventos em `eventos.data`.

## Estrutura

- `src/console/` contém o menu e o ponto de entrada `console.ConsoleApp`.
- `src/model/` contém os modelos.
- `src/servico/` agrupa as regras usadas pelo console.
- `src/repositorio/` contém a leitura e a gravação dos eventos.

A organização em interface, modelos, serviços e repositório torna o projeto um exemplo de estudo de separação de responsabilidades. Para testar no ambiente pessoal, use dados fictícios. A versão mínima do JDK e as instruções de execução ainda precisam de validação em ambiente limpo.
