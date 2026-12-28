# Importation Tech

Mod experimental para Minecraft Java 1.12.2 (Forge 14.23.5.2860), em pt-BR, com foco em custo baixo de processamento: poucas entidades/ticks e sem shaders. A API energética nativa depende do Mekanism 1.12.2. Isso **não comprova compatibilidade ou desempenho no Galaxy A12**.

## Estado honesto

Todos os itens e blocos registrados agora ficam na aba criativa própria **Importation Tech**. O mod inclui também capacete, peitoral, calças e botas de liga, com receitas de bancada e texturas autorais; defesa e equilíbrio das receitas ainda não foram testados no jogo. Há minério de prata gerado no Overworld e lingote processado nas máquinas, mas sua distribuição ainda não foi testada nem balanceada. O protótipo registra dois geradores (carvão e solar) e três máquinas de processamento (triturador, forno de liga e forno elétrico), com energia Mekanism em Joules e compatibilidade Forge Energy. O triturador gera 2 pós de cada minério; o forno elétrico funde minério ou pó em lingote. O forno de liga combina 2 lingotes de cobre e 1 de estanho para 1 de liga. Essas receitas e o encaminhamento por shift-click ainda precisam de validação e balanceamento no jogo. As GUIs próprias seguem o estilo clássico de inventário. O gerador solar produz 10 J/t sob luz do dia, céu aberto e luz direta, com armazenamento de 10.000 J. O forno elétrico processa minérios de cobre, estanho e chumbo em lingotes; o forno vanilla também funde esses minérios. O chumbo aparece em veios menores e mais profundos no Overworld, ainda sem balanceamento em jogo. A fundição de cobre, estanho e chumbo no forno vanilla é registrada no código Java; o JSON de chumbo não foi mantido porque o formato de fundição varia entre versões.

O forno de liga combina 2 lingotes de cobre e 1 de estanho para produzir 1 liga; há duas entradas visíveis e shift-click por tipo. Essas interações ainda precisam ser testadas no jogo. As outras receitas e a distribuição dos minérios seguem em protótipo. JEI está pendente. Não há release estável.

## Build e validação

O GitHub Actions compilou o projeto e executou `tools/validate_assets.py`, que verifica JSON, decodificação e CRC de PNGs, referências de texturas vanilla e referências dos modelos/blockstates. A execução mais recente aprovada é [run 52384153529](https://github.com/mikael8367/Importation-tech/actions/runs/52384153529). O workflow também publica um JAR experimental baixável por 14 dias; ele **não** é uma release e o build não demonstra que o mod inicia ou funciona no jogo. Nenhum teste no cliente, servidor dedicado ou Galaxy A12 foi realizado. O repositório não inclui Gradle Wrapper.

## Dependência de energia

Mekanism 1.12.2 é obrigatório para a API nativa em Joules. O código também mantém interfaces Forge Energy. A conexão real com cabos universais Mekanism continua sem teste em jogo.

## Limitações ao quebrar máquinas

O inventário e a energia ficam salvos no NBT do TileEntity, mas não são recuperados no ItemBlock nem largados quando o bloco é removido. Quebrar uma máquina perde os itens dos slots e a energia. Não há política testada para criativo, explosões, silk touch, fortune ou drops cancelados.

Antes de implementar recuperação, é preciso definir o escopo, capturar os dados antes da invalidação do tile, assegurar uma única fonte de drops e evitar duplicação/perda, incluindo slots com NBT, progresso, inventário cheio e comportamento em servidor.

## Próximas etapas

- Testar as GUIs, transferências de itens, geração dos minérios e energia Mekanism em cliente e servidor Forge 1.12.2.
- Projetar e testar uma política segura para drops de inventário ao quebrar máquinas.
- Balancear receitas e geração dos minérios, e adicionar JEI.
- Testar carga e desempenho em hardware real; Galaxy A12 não foi validado.
