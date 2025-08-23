# Eventos da Cidade - Sistema de Eventos em Java

Projeto desenvolvido para disciplina de Programação / Soluções Computacionais.

## Funcionalidades
- Cadastro de usuários
- Cadastro de eventos (nome, endereço, categoria, data/hora, duração, descrição)
- Listagem de eventos
- Listagem de eventos ativos no momento
- Listagem de eventos finalizados
- Busca de evento por ID
- Persistência de eventos em `events.data`

## Estrutura do projeto
- `src/model/` → classes principais (`User`, `Evento`, `CategoriaEvento`, `Participacao`)
- `src/servico/` → regras de negócio (`ServicoEvento`)
- `src/repositorio/` → persistência de dados (`EventoRepositorio`)
- `src/console/` → interface de console (`ConsoleApp`)
- `docs/` → diagrama de classes (`diagrama-classes.png`)

- `events.data` → arquivo de persistência de eventos
