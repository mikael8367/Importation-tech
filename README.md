# Importation Tech

Mod experimental para Minecraft Java 1.12.2 (Forge 14.23.5.2860), em pt-BR, com foco em custo baixo de processamento: poucas entidades/ticks, sem shaders, sem dependência obrigatória de mods externos. Isso **não comprova compatibilidade/performance em Galaxy A12**; teste no aparelho ainda é necessário.

## Estado honesto

Protótipo inicial em desenvolvimento. O código inclui registro de itens e blocos, gerador a carvão com energia Forge Energy, tile de máquina com inventário e processamento básico, e Gradle/ForgeGradle. A interface, integração das receitas aos blocos/máquinas, modelos/texturas finais e validação em jogo ainda estão incompletos. Não há release/JAR pronto.

## Build

Requer JDK 8. Execute `./gradlew build` depois de adicionar o Gradle Wrapper (ainda não incluído). O build depende de baixar ForgeGradle/Forge e não foi executado neste ambiente. O alvo de build local deverá ser testado antes de instalar.

## Próximos passos

- Completar GUI/container, receitas específicas de cada máquina e saída/entrada apropriada.
- Criar modelos 3D e texturas distintas para cada máquina; os modelos atuais são placeholders do JSON vanilla.
- Adicionar testes automatizados de receitas, energia, persistência e compatibilidade com Forge 1.12.2.
- Executar cliente dedicado e confirmar jogabilidade, consumo de memória e FPS em hardware real.
