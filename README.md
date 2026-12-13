# NinjaCraft 0.1.0 — Minecraft 1.20.1 / Forge 47.4.20

Protótipo inicial de um mod inspirado no universo ninja de Naruto e Boruto. Requer Java 17 e Minecraft Forge 47.x para Minecraft 1.20.1. Os requisitos completos estão em [ESPECIFICACAO_COMPLETA.md](ESPECIFICACAO_COMPLETA.md).

## Conteúdo inicial
- Sistema básico de chakra (0–100, regeneração de 2 por segundo; exibido na barra de ação a cada 5 segundos).
- Kunai, shuriken e cristal de chakra (itens-base).
- Pergaminhos de Rasengan, Katon: Gokakyu, Kage Bunshin e Kawarimi.
- Suiton: Suirou (prisão d'água) e golpe de taijutsu.
- Técnicas consomem chakra e têm recarga; use o item com o botão direito.
- Comandos de operador: `/ninjacraft teste` restaura chakra/estamina; `/ninjacraft max` aplica atributos de teste e entrega os pergaminhos implementados.

## Abrir no ForgeGradle
Abra a pasta do projeto em IntelliJ IDEA ou Eclipse com suporte a Gradle. Use Gradle 8.8 com Java 17. O primeiro build baixa ForgeGradle e Forge; para gerar o mod, execute `gradle build`. O JAR, quando a compilação concluir, sai em `build/libs/`. A compilação ainda não foi concluída neste ambiente.

## Próximos marcos
1. HUD com Vida, Estamina e Chakra; tela de criação ao apertar M; personagem com skin e gráfico radar com seis atributos.
2. Progressão: clãs, cinco caminhos ninja, aldeia e escolha Buff + Nerf; pontos de atributo e custo progressivo.
3. Comandos, teclas G/H/V/C, barra de nove jutsus, cooldowns e modos progressivos de Sharingan, Byakugan e Kurama (até três caudas).
4. Ninjas NPC de classes E, D, C e B; missões futuras e menu de técnicas por categoria.
5. Animações e visuais próprios para técnicas, transformações, carregamento de chakra e ninjas. Personagens de classes A, S e SS ficam fora desta etapa.

Os itens acima dos marcos ainda não estão implementados nesta primeira base. Os efeitos atuais são protótipos e usam efeitos padrão do Minecraft; animações e modelos próprios ainda precisam ser criados. Consulte a especificação completa para ver o que está previsto e o que falta.

O escopo total de Naruto e Boruto é grande; esta entrega é a fundação inicial, não uma adaptação completa. Arte, nomes, personagens e marcas pertencem aos respectivos titulares. O projeto inclui apenas código e nomes, sem recursos oficiais copiados.
