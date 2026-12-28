# Importation Tech

Mod experimental para Minecraft Java 1.12.2 (Forge 14.23.5.2860), em pt-BR, com foco em custo baixo de processamento: poucas entidades/ticks, sem shaders, dependendo do Mekanism 1.12.2 para a API energética nativa. Isso **não comprova compatibilidade/performance em Galaxy A12**; teste no aparelho ainda é necessário.

## Estado honesto

Protótipo inicial em desenvolvimento. O código inclui registro de itens e blocos, dois geradores (carvão e solar) e três máquinas de processamento (triturador, forno de liga e forno elétrico), energia nativa Mekanism em Joules e Forge Energy de compatibilidade; Mekanism 1.12.2 é dependência obrigatória, minérios de cobre e estanho gerados em novos chunks, GUIs próprias e Gradle/ForgeGradle. Já existem alguns mapeamentos de receitas por máquina em código (por exemplo, crusher e alloy furnace), mas são protótipos sem balanceamento nem validação em jogo; ainda não constituem um sistema final de receitas. Foram adicionadas GUIs próprias estilo inventário clássico para o gerador a carvão, o gerador solar, o triturador, o forno de liga e o forno elétrico. O gerador solar produz 10 J/t com luz do dia, céu aberto e luz direta; armazena até 10.000 J e tem saída Mekanism/Forge Energy. O forno elétrico processa os minérios de cobre e estanho em lingotes; GUIs e receitas continuam sem validação em jogo. Ainda faltam JEI, balanceamento e refinamento visual. Foram adicionados modelos e texturas próprios para máquinas, itens e minérios. Minérios de cobre e estanho são registrados, gerados em novos chunks do Overworld e têm receitas de fundição no forno vanilla; a distribuição ainda não foi balanceada em jogo. Máquinas, itens, GUIs e minérios usam imagens próprias; a referência de texturas vanilla foi removida dos modelos do mod, mas os recursos ainda não foram verificados em jogo. Existe um JAR experimental gerado pelo CI, mas nenhuma release estável.

## Build e validação

O build automatizado do GitHub Actions compilou o projeto com sucesso em 28/12/2026, usando Java 8, Gradle 4.10.3, ForgeGradle 3.0.197 e Forge 1.12.2-14.23.5.2860. Isso confirma a compilação naquele commit, mas **não** confirma que o mod inicia ou funciona corretamente no cliente, em servidor dedicado ou no Galaxy A12. Nenhum teste dentro do Minecraft foi realizado; as GUIs, geração solar, geração de minérios e conexão de cabos Mekanism permanecem sem validação em jogo. O repositório ainda não inclui Gradle Wrapper, então o build local exige instalar as ferramentas compatíveis. A partir do commit `95a3055`, o CI disponibiliza o JAR compilado como artefato na página da execução do GitHub Actions por 14 dias. O download pode exigir login no GitHub. Esse artefato é experimental e não é uma release nem prova de funcionamento no jogo.

## Revisão de acesso às GUIs

O handler do lado do servidor agora rejeita IDs desconhecidos, posições em chunks não carregados e combinações de ID de GUI, bloco e tipo de TileEntity que não correspondem. Os Containers também mantêm a checagem de distância e validade do tile. Isso reduz exposição acidental de um inventário por um pedido de GUI incompatível, mas não foi submetido a teste de exploração ou em servidor real; não é uma alegação de auditoria de segurança.

## Dados ao quebrar máquinas — limitação conhecida

As máquinas guardam inventário e energia no TileEntity (persistidos no NBT do bloco), mas ainda não serializam esses dados em seu ItemBlock nem soltam o conteúdo ao serem removidas. Portanto, quebrar uma máquina atualmente perde os itens dos slots e a energia armazenada; o bloco/item da máquina segue o comportamento normal de drop do Minecraft/Forge. Não trate esse drop do bloco como um backup dos dados internos.

Esse comportamento ainda não foi validado em jogo. Em particular, o código não define política especial para modo criativo, explosões, silk touch ou fortune; não assuma que esses casos preservam o conteúdo ou que a energia é recuperável. A perda do conteúdo e da energia é uma limitação conhecida, não um comportamento intencional de design.

### Checklist antes de implementar recuperação

- Escolher e documentar escopo: apenas colheita normal por jogador, ou também explosões e outras remoções; definir explicitamente o que acontece no criativo.
- Capturar estado do TileEntity antes de sua invalidação/remoção. Confirmar o fluxo real de chamadas do Forge 1.12.2 para a rota escolhida; não ler o tile depois de `breakBlock`/invalidação.
- Garantir uma única fonte de drops: manter o drop normal do ItemBlock da máquina e emitir somente conteúdo separado, nunca um segundo ItemBlock.
- Evitar duplicação em colheita, explosão, atualizações/substituições de bloco e chamadas repetidas; evitar perdas se o drop for suprimido ou se a remoção não concluir.
- Definir quais slots podem ser recuperados e como emitir pilhas corretamente; avaliar inventário cheio, limites de stack e itens com NBT. Não alterar diretamente pilhas retornadas por `IItemHandler`.
- Definir uma política explícita para energia e progresso. Se não forem serializados na máquina dropada ou emitidos por mecanismo seguro, informar que serão perdidos; não fabricar um item de energia sem formato de dados e compatibilidade definidos.
- Confirmar que silk touch/fortune não multipliquem nem mudem o conteúdo recuperado; esses encantamentos governam drops normais, não devem escalar inventário/energia de TileEntity.
- Se algum dia forem gravados dados do tile no ItemBlock, implementar também a restauração segura na colocação, validar NBT e impedir que estado arbitrário ou malformado cause duplicação/itens inválidos. Isso não está implementado.
- Testar em Forge 1.12.2 servidor e cliente: quebra normal com slots vazios/ocupados e energia/progresso, criativo, explosão, silk touch/fortune, drop cancelado e substituição do bloco; verificar drops/estado antes e depois. Não considerar a correção validada sem estes testes.

## Próximos passos

- Corrigir e testar a recuperação dos dados de máquina ao quebrar, seguindo o checklist acima.
- Desenvolver e balancear as receitas específicas de cada máquina, e integrar entradas/saídas à GUI e ao JEI; os mapeamentos existentes são protótipos não validados.
- Revisar os modelos 3D e testar em jogo as texturas distintas já adicionadas às três máquinas.
- Adicionar testes automatizados de receitas, energia, persistência e compatibilidade com Forge 1.12.2.
- Executar cliente e servidor dedicado e confirmar jogabilidade, consumo de memória e FPS em hardware real.
