# LogiTrack - Sistema de Frota Logistica

Projeto academico em Java (Maven) para gerenciamento de frota com abstracao, heranca, interfaces, enums com dados e colecoes (`List` e `Map`).

## Relatorio (Singleton + SOLID: S e D)

### Contexto do sistema
O LogiTrack e um sistema simples de gerenciamento de frota. Existem diferentes tipos de veiculos (ex.: caminhao e van), cada um com particularidades, mas todos pertencem a mesma frota e precisam ser cadastrados, listados, consultados e avaliados por autonomia.

### Padrao de Projeto Singleton
O Singleton e um padrao de projeto cujo objetivo e garantir que uma classe possua **uma unica instancia** durante a execucao do programa, oferecendo um ponto unico de acesso a ela.

No LogiTrack, o `GerenciadorFrota` foi implementado como Singleton porque ele representa o "estado central" do sistema: a lista de veiculos cadastrados e o mapa de busca por placa. Se varias instancias desse gerenciador existissem ao mesmo tempo, seria facil cair em inconsistencias (por exemplo, cadastrar em uma instancia e tentar buscar em outra).

Em termos praticos, o Singleton foi aplicado com:
- construtor privado (impede `new GerenciadorFrota()`);
- metodo publico `getInstancia()` que sempre retorna o mesmo objeto;
- armazenamento interno da frota (`List<Veiculo>`) e um indice por placa (`Map<String, Veiculo>`).

Resultado: todos os pontos do sistema trabalham sobre a mesma frota, mantendo consistencia e evitando duplicidade de dados.

### SOLID - Principio S (Single Responsibility Principle)
O Principio da Responsabilidade Unica diz que uma classe deve ter **um unico motivo para mudar**. Isso reduz acoplamento, facilita manutencao e melhora a legibilidade.

No LogiTrack, a divisao ficou clara:
- `Veiculo`, `Caminhao` e `Van` (modelo): representam entidades e regras do dominio (ex.: autonomia).
- `Monitoravel` (interface): define apenas o contrato de monitoramento (rastreamento).
- `GerenciadorFrota` (servico): concentra operacoes de gerenciamento de colecoes (adicionar, listar disponiveis, relatorio e busca por placa).
- `Main` (app): cuida somente do fluxo de interacao com o usuario (menu).

Assim, mudancas de regra de negocio (autonomia, status, combustivel) ficam no modelo; mudancas de armazenamento/busca ficam no servico; e mudancas de interface do usuario ficam no `Main`.

### SOLID - Principio D (Dependency Inversion Principle)
O Principio da Inversao de Dependencia recomenda que modulos de alto nivel dependam de **abstracoes**, e nao de implementacoes concretas. Isso diminui acoplamento e deixa o sistema mais flexivel.

No LogiTrack, o `Main` trabalha com a abstracao `FrotaService`, em vez de depender diretamente de `GerenciadorFrota`. O `GerenciadorFrota` e apenas uma implementacao concreta dessa interface.

Beneficios praticos:
- facilita evoluir o sistema (por exemplo, trocar a implementacao para persistir em arquivo ou banco) sem reescrever o menu;
- ajuda em testes (e possivel substituir o servico real por um "mock" que implemente a interface).

### Conclusao
No LogiTrack, o Singleton foi usado para garantir consistencia do gerenciador de frota como instancia unica. Os principios S e D do SOLID ajudaram a manter o codigo mais organizado, com responsabilidades bem separadas e dependencias voltadas a abstracoes, facilitando manutencao e evolucao do projeto.

## Como executar

- Rode a classe `br.edu.logistica.app.Main` para acessar o menu interativo no console.
- Alternativamente, `org.example.Main` delega para o `Main` do LogiTrack.

