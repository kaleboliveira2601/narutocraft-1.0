# Especificação completa — mod de Naruto e Boruto

## Plataforma e direção visual
- Minecraft Java 1.20.1 com Forge.
- Tema visual inspirado em Naruto clássico: interface ninja, bonita, legível e coerente entre HUD, menus, gráfico e animações.
- Usar a skin Minecraft do jogador na tela de status e criar arte/modelos/animações próprios, sem copiar recursos oficiais da série.
- Meta de longo prazo: expandir o conteúdo para Naruto e Boruto. As classes A, S e SS, que serão personagens conhecidos, ficam fora desta etapa.

## HUD
Três barras no canto superior esquerdo, cada uma com identidade visual própria:
- VIDA
- ESTAMINA
- CHAKRA

## Criação de personagem — tecla M
Abrir o menu de criação com cinco opções:
1. **Clã:** concede atributos adicionais. Não concede automaticamente poderes como Sharingan ou Byakugan; aumenta a chance de desbloqueá-los depois.
2. **Random:** define as escolhas da criação aleatoriamente.
3. **Caminho ninja:** terá cinco caminhos; os nomes e regras serão definidos depois.
4. **Vila:** ajuda em missões futuras.
5. **Buff + Nerf:** permite escolher uma vantagem acompanhada de uma desvantagem.

## Menu principal do personagem
Depois da criação, mostrar:
- A parte superior do personagem Minecraft usando a skin do jogador, de frente ou em pose compatível com o estilo da interface.
- O personagem ao lado do gráfico radar e dos atributos numéricos.
- Gráfico radar com seis eixos: **ATTK** (ataque), **DEF** (defesa), **CKR** (chakra), **INT** (inteligência; afeta a eficiência das técnicas), **VCD** (velocidade) e **VDA** (vida).
- Pontos de atributo para aumentar cada status; controles de quantidade **1, 50, 100 e 1000**.
- A partir de 50 pontos investidos em um atributo, cada ponto adicional custa 2 pontos disponíveis. (Regra registrada conforme descrita; confirmar se o limite/custo se refere aos pontos investidos ou ao nível final do atributo.)
- Na parte inferior, três botões: **Missão (EM BREVE)**, **NGTKSD** e **Modos**.
- **NGTKSD** organiza as técnicas em Ninjutsu, Genjutsu, Kenjutsu, Dōjutsu, Taijutsu e Senjutsu.

## Equipamento de jutsus e atalhos
- **R:** abre o inventário/organizador de nove espaços de jutsu equipado.
- Jutsus equipados aparecem escurecidos e com contagem/região visual de recarga depois de usados.
- **C:** carregar chakra, com animação e feedback visual.
- **G:** ativar/desativar o modo ocular disponível, como Sharingan ou Byakugan.
- **H:** avançar o estágio ocular do Sharingan para dois e três tomoe. Mangekyō fica para uma etapa futura.
- **V:** ativar o modo especial de corpo/besta de cauda. Nesta etapa, implementar Kurama; outros modos, como Oito Portões, ficam para depois.

## Modos previstos nesta etapa
- Sharingan, com progressão visual até três tomoe.
- Byakugan.
- Kurama, começando com uma cauda e progredindo até três caudas.
- Modos consomem chakra ao ativar; custos, drenagem contínua, duração e regra de desligamento ainda precisam ser definidos.
- Animações de transformação ocular e corporal.

## Técnicas previstas nesta etapa
- Bola de fogo.
- Prisão de água.
- Socos de Taijutsu.
- Clone das sombras.
- Kawarimi/Substituição: quando ativado, aplica leve tom verde à tela; ao receber dano, evita o dano e teletransporta o jogador para o lado; deixa um tronco na posição anterior, surgindo em fumaça e desaparecendo após 5 segundos.
- Todo jutsu tem cooldown e consome chakra quando ativado. Valores de custo/recarga, alcance, dano e duração ainda precisam ser definidos.
- Animações para as técnicas e para carregar chakra.

## Ninjas no mundo
- Gerar diversos ninjas genéricos das classes **E, D, C e B**.
- Não criar agora classes **A, S ou SS** nem os personagens conhecidos dessas categorias.
- Nomes, distribuição de dificuldade, comportamento, aldeias e locais de surgimento ainda precisam ser detalhados.

## Comandos de teste
- Um comando para testar recursos do mod.
- Um comando para colocar os atributos no máximo e liberar todas as técnicas e modos implementados, sem precisar desbloqueá-los normalmente.
- Sintaxe final e lista de permissões ainda precisam ser definidas.

## Estado do protótipo incluído
Esta pasta ainda **não implementa a especificação completa**. O código atual registra itens e pergaminhos simples e comandos de teste. Os efeitos são protótipos: clone das sombras ainda não cria clones; Kawarimi ainda não reage a dano nem deixa tronco; interface/HUD de três barras, menus, gráfico com pontos, modos oculares/transformações, atalhos G/H/V/C/R, ninjas NPC e animações não estão implementados. O comando `/ninjacraft max` não libera modos ainda inexistentes. A compilação deste projeto também ainda não foi concluída com sucesso.