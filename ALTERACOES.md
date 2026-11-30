# Alterações — branch guilherme

## NOVOS ARQUIVOS

### `src/main/java/dados/SituacaoCandidato.java`
- Enum com os valores: `PRE_CANDIDATO`, `ELEGIVEL`, `INELEGIVEL`, `REMOVIDO`, `ELEITO`, `NAO_ELEITO`
- Cada valor define as transições válidas via `podeTransitarPara(SituacaoCandidato nova)`
- Transições permitidas:
  - `PRE_CANDIDATO` → `ELEGIVEL`, `INELEGIVEL`, `REMOVIDO`
  - `ELEGIVEL` → `INELEGIVEL`, `REMOVIDO`, `ELEITO`, `NAO_ELEITO`
  - `INELEGIVEL` → `ELEGIVEL`, `REMOVIDO`
  - `REMOVIDO`, `ELEITO`, `NAO_ELEITO` são terminais (sem saída)

### `src/main/java/aplicacao/CarregadorCSV.java`
- Classe sem Spring, criada com `new`
- Método `carregar(BaseDados base)`: lê os 4 CSVs da pasta raiz do projeto
- Ordem: partidos → localidades → candidatos → votos
- Candidatos do CSV entram como `PRE_CANDIDATO` e são promovidos a `ELEGIVEL` logo após
- Votos são lidos para uma `Queue` e só os válidos (sem `IllegalArgumentException`) são cadastrados

### `src/main/java/aplicacao/Persistencia.java`
- Classe sem Spring, criada com `new`
- `salvar(String nome, BaseDados base)`: serializa `BaseDados` para `nome + ".dat"`; erros viram `IllegalArgumentException`
- `carregar(String nome)`: desserializa de `nome + ".dat"`; erros viram `IllegalArgumentException`

### `src/main/java/aplicacao/Relatorios.java`
- Classe sem Spring, criada com `new`
- `relatorioPartidos(BaseDados base)`: lista partidos em ordem de código com total de votos válidos e destaca o partido com mais votos; lança `IllegalArgumentException` se vazio
- `relatorioLocalidades(BaseDados base)`: lista localidades em ordem de CEP com candidato eleito de cada uma; lança `IllegalArgumentException` se vazio
- `relatorioCandidatos(BaseDados base)`: lista candidatos em ordem decrescente de número com total de votos; lança `IllegalArgumentException` se vazio

### `partidos.csv`
- Colunas: `codigo,nome`
- 3 partidos de teste

### `localidades.csv`
- Colunas: `cep,nome,qtdEleitores,tipo`
- 4 localidades de teste

### `candidatos.csv`
- Colunas: `tipo,numero,nome,extra,codigoPartido,cepLocalidade`
- Campo `extra` = patrimônio (double) para PRESIDENTE, escolaridade (String) para GOVERNADOR
- 5 candidatos de teste

### `votos.csv`
- Colunas: `id,hora,numeroCandidato,cepLocalidade`
- 8 votos de teste

### `.gitignore`
- Adicionados: `target/`, `*.class`, `*.dat`, `*.zip`, `.DS_Store`, `*.iml`, `.idea/`, `*.log`

---

## ARQUIVOS MODIFICADOS

### `src/main/java/dados/Candidato.java`
- Adicionado `implements Serializable` + `serialVersionUID`
- Adicionado campo `private SituacaoCandidato situacao = SituacaoCandidato.PRE_CANDIDATO`
- Adicionado getter `getSituacao()`
- Adicionado `alterarSituacao(SituacaoCandidato nova)` — lança `IllegalArgumentException` se a transição for inválida
- `getDescricao()` atualizado para incluir `numero` e `situacao`

### `src/main/java/dados/Partido.java`
- Adicionado `implements Serializable` + `serialVersionUID`
- Adicionado `getDescricao()` retornando `codigo + " - " + nome`

### `src/main/java/dados/Localidade.java`
- Adicionado `implements Serializable` + `serialVersionUID`
- Adicionado `getDescricao()` retornando `cep + " - " + nome + " - " + qtdEleitores + " - " + tipoLocal`

### `src/main/java/dados/Voto.java`
- Adicionado `implements Serializable` + `serialVersionUID`
- Adicionado `getDescricao()` retornando `id + " - " + hora + " - " + candidato.getNome() + " - " + localidade.getNome()`

### `src/main/java/dados/Presidente.java`
- Adicionado `serialVersionUID` (herda `Serializable` de `Candidato`)
- `getDescricao()` atualizado para incluir `numero` e `situacao`

### `src/main/java/dados/Governador.java`
- Adicionado `serialVersionUID` (herda `Serializable` de `Candidato`)
- `getDescricao()` atualizado para incluir `numero` e `situacao`

### `src/main/java/dados/CadastroPartidos.java` (reescrito)
- Adicionado `implements Serializable` + `serialVersionUID`
- Lista interna: `ArrayList<Partido>` com sort em `listar()` por código crescente
- Adicionado campo `CadastroVotos votos` — injetado por `BaseDados.inicializarVotos()`
- `cadastrarPartido` (era `cadastrarPartidos`): agora `void`, lança `IllegalArgumentException` em duplicata
- Adicionado `listar()` ordenado crescente por código
- Adicionado `contarVotosValidos(Partido p)`
- `partidoMaisVotos()` reescrito sem parâmetro `CadastroVotos`
- Removidos: `cadastrarPresidente`, `cadastrarGovernador`, `buscarCandidato`, `totalPartidos`, `partidoMaisEleitos`

### `src/main/java/dados/CadastroLocalidades.java` (atualizado)
- Adicionado `implements Serializable` + `serialVersionUID`
- Lista interna: `ArrayList<Localidade>` com sort em `listar()` por CEP crescente
- `cadastrarLocalidade` (era `cadastrarLocalidades`): agora `void`, lança `IllegalArgumentException` em duplicata ou tipo inválido
- Adicionado `listar()` ordenado crescente por CEP
- Removidos: `getLocalidades()`, `contarEleitos()`

### `src/main/java/dados/CadastroCandidatos.java` (implementado — era esqueleto vazio)
- Adicionado `implements Serializable` + `serialVersionUID`
- `cadastrarPresidente(int numero, String nome, double patrimonio, Partido p, Localidade l)`
- `cadastrarGovernador(int numero, String nome, String escolaridade, Partido p, Localidade l)`
- `consultarCandidato(int numero)` — retorna `null` se não existir
- `listar()` — ordenado decrescente por número
- `alterarSituacao(int numero, SituacaoCandidato nova)`
- `removerCandidato(int numero)` — remoção lógica (vira `REMOVIDO`)

### `src/main/java/dados/CadastroVotos.java` (atualizado)
- Adicionado `implements Serializable` + `serialVersionUID`
- `cadastrarVoto`: agora `void`, lança `IllegalArgumentException` com validações: id duplicado, hora fora de [8,17], candidato não elegível, localidade errada, limite de eleitores atingido
- Adicionado `listar()` ordenado decrescente por id
- `eleito(Localidade l)`: verifica candidato com status `ELEITO` antes de computar dinamicamente
- Adicionado `encerrarApuracao(Localidade l)` — marca `ELEITO`/`NAO_ELEITO`
- `buscarVoto` e `ultimaHora` tornados private
- Removido `contarVotosPartido` (absorvido por `CadastroPartidos.contarVotosValidos`)

### `src/main/java/dados/BaseDados.java` (atualizado)
- Adicionado `implements Serializable` + `serialVersionUID`
- Construtor chama `partidos.inicializarVotos(votos)` após criar os 4 catálogos
- `substituirPor` chama `this.partidos.inicializarVotos(this.votos)` após trocar as referências
