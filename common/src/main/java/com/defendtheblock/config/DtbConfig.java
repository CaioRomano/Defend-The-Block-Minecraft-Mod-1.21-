package com.defendtheblock.config;

import com.defendtheblock.DefendTheBlock;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Configuracao do mod, salva em {@code config/defendtheblock.json}.
 *
 * <p>Todos os valores tem um padrao seguro, entao o arquivo pode ser apagado a
 * qualquer momento que ele e recriado no proximo boot.
 */
public final class DtbConfig {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static DtbConfig instance;

    // ------------------------------------------------------------ o Nexus
    /** Vida do bloco Nexus. Cada golpe de mob tira uma fracao disso. */
    public int nexusMaxHealth = 400;
    /**
     * Vida devolvida ao Nexus por <b>diamante</b> usado nele (clique com o
     * diamante na mao). 0 desliga o reparo.
     *
     * <p>O diamante e o material dominante da receita do bloco, e o custo e de
     * proposito alto: com os padroes, recuperar o Nexus do zero custa 20
     * diamantes. O saque de cada noite sobrevivida ajuda a pagar.
     */
    public int nexusRepairPerDiamond = 20;
    /**
     * Permite reparar o Nexus <b>durante</b> uma invasao.
     *
     * <p>Fica em {@code false} porque o reparo no meio do cerco torna o bloco
     * praticamente imortal para quem tem diamante guardado: a horda tira 3 de
     * vida por golpe e um unico diamante devolve 20. Com {@code false}, o
     * reparo e o que se faz nos dias de paz — e e justamente por isso que os
     * dias de paz existem.
     */
    public boolean nexusRepairDuringInvasion = false;
    /** Dano que um mob comum causa por golpe no Nexus. */
    public int nexusDamagePerHit = 3;
    /** Intervalo (ticks) entre golpes de um mesmo mob no Nexus. */
    public int nexusHitCooldown = 20;
    /**
     * Apaga a pasta do mundo quando o Nexus e destruido.
     *
     * <p><b>ATENCAO:</b> isso remove o save permanentemente, sem desfazer.
     * Por isso o padrao e {@code false}: a derrota mostra a mensagem, encerra a
     * campanha e deixa o mundo de pe. Quem quer a aposta de verdade — o save
     * inteiro na linha — liga em {@code true} de proposito, sabendo o que isso
     * significa.
     *
     * <p>O padrao ja foi {@code true}. Mudou porque um mod publico nao pode
     * apagar o save de quem so queria experimentar o modo de ondas: o custo de
     * errar e grande demais para ser o comportamento que vem de fabrica. Um
     * save antigo com {@code true} gravado no json <b>continua apagando</b> —
     * a troca vale para config nova.
     */
    public boolean deleteWorldOnNexusDestroyed = false;
    /**
     * Mantem os chunks em volta do Nexus sempre carregados, mesmo sem nenhum
     * jogador por perto (usa o forceload do proprio Minecraft).
     */
    public boolean keepNexusChunksLoaded = true;
    /**
     * Raio, <b>em chunks</b>, da area mantida carregada em volta do Nexus.
     *
     * <p>0 = so o chunk do Nexus, 1 = 3x3, 6 = 13x13 (o padrao).
     *
     * <p><b>Piso automatico:</b> o mod sempre carrega, no minimo, o anel onde a
     * invasao nasce ({@code minSpawnChunkDistance + spawnRingChunks - 1}). Um
     * valor menor que isso e elevado em silencio, porque um invasor que nasce
     * em chunk descarregado simplesmente nao nasce — e a onda ficaria vazia
     * sempre que o jogador se afastasse. Para carregar <i>menos</i>, reduza o
     * anel ({@code spawnRingChunks}) em vez deste numero.
     */
    public int forcedChunkRadius = 6;

    // ----------------------------------------------------------- invasoes
    /**
     * Dias de <b>carencia</b> entre colocar o Nexus e a primeira invasao.
     *
     * <p>Da tempo de erguer as primeiras defesas antes da primeira noite valer.
     * A cada amanhecer da carencia aparece um aviso na tela com quantos dias
     * faltam, e no dia da estreia o aviso diz que a invasao e naquela noite.
     * 0 desliga a carencia (invasao ja na primeira noite).
     */
    public int gracePeriodDays = 3;
    /**
     * Dias entre uma invasao e a seguinte. O padrao e 3: duas noites em paz
     * para reconstruir, e na terceira a horda volta.
     *
     * <p>1 devolve o comportamento antigo, de invasao em toda noite.
     *
     * <p>As datas saem de uma <b>grade</b> ancorada no primeiro dia liberado
     * (dia da colocacao + {@link #gracePeriodDays}), nao de "a ultima invasao
     * mais N dias": uma noite que passe em branco — servidor desligado, Nexus
     * colocado de madrugada — nao desloca todas as proximas.
     */
    public int daysBetweenWaves = 3;
    /** Multiplicador global do ritmo de spawn da invasao. */
    public double mobMultiplier = 1.0D;
    /**
     * <b>Distancia minima, em chunks</b>, que um mob hostil precisa ter do
     * Nexus para conseguir nascer. O padrao e 4.
     *
     * <p>Medida em <b>3D</b>, em blocos ({@code chunks * 16}): com o padrao 4,
     * uma esfera de 64 blocos de raio em volta do bloco. Horizontalmente da
     * quase a mesma area de uma vizinhanca de 4 chunks; a diferenca e que a
     * protecao <b>tem fim na vertical</b> — ceu bem alto e caverna funda sao
     * lugar de mob de novo, porque estar 80 blocos abaixo da base e estar mais
     * longe do Nexus do que o campo aberto a 4 chunks.
     *
     * <p>A regra vale para <b>todo mob agressivo</b>, nao so para a invasao: o
     * spawn natural da noite tambem e barrado ali. Fora dessa distancia o mundo
     * segue com o spawn normal do vanilla. O que aparecer perto do Nexus veio
     * marchando de fora, nao brotou do lado.
     *
     * <p>Nao barra mob <i>andando</i> para dentro, so o nascimento — a checagem
     * roda quando a entidade entra no mundo.
     */
    public int minSpawnChunkDistance = 4;
    /**
     * Largura, <b>em chunks</b>, do anel onde a invasao nasce, contada a partir
     * de {@code minSpawnChunkDistance}.
     *
     * <p>Com os padroes (distancia minima 4 + anel de 3), os invasores nascem
     * entre o chunk 4 e o chunk 6 a partir do Nexus. O limite externo e
     * <b>circular</b> (distancia euclidiana), entao a area de spawn e uma coroa
     * em volta do quadrado seguro, nao outro quadrado.
     *
     * <p>Este numero manda no custo de {@code forcedChunkRadius}: o anel
     * inteiro precisa ficar carregado para a onda rodar sem jogador por perto.
     */
    public int spawnRingChunks = 3;
    /**
     * Raio, <b>em chunks</b>, no qual qualquer mob hostil que nascer (spawn
     * natural, spawner ou ovo) e atraido pelo Nexus e ganha as habilidades de
     * invasor. Endermen sao a unica excecao.
     *
     * <p>O padrao acompanha a borda externa do anel de invasao, para que um mob
     * que nasceu sozinho dentro do anel se comporte como os outros que estao
     * ali. Reduza para que mobs naturais longe do bloco sigam a vida deles.
     */
    public int attractionChunkRadius = 6;
    // A rampa de dificuldade mora nestes seis valores. Eles foram bem
    // reduzidos no inicio: com os numeros antigos a onda 1 ja saturava um teto
    // de 35 invasores vivos nos primeiros segundos, o que fazia a primeira
    // noite ser tao dura quanto uma noite avancada. Agora a noite 1 e quase um
    // tutorial (um mob a cada ~7s, teto 10) e a escalada leva ~25 invasoes
    // para chegar no mesmo teto de antes.
    /** Ticks entre cada lote de spawn na invasao 1. Diminui a cada invasao. */
    public int baseSpawnInterval = 140;
    /** Quanto o intervalo entre lotes encolhe a cada invasao, em ticks. */
    public int spawnIntervalStepPerWave = 6;
    /** Menor intervalo de spawn possivel, em ticks. */
    public int minSpawnInterval = 15;
    /** Quantos invasores nascem por lote na invasao 1. */
    public double baseSpawnBatch = 1.0D;
    /** Quanto o lote cresce a cada invasao. */
    public double spawnBatchGrowthPerWave = 0.30D;
    /** Teto de invasores vivos ao mesmo tempo na invasao 1. */
    public int baseConcurrentInvaders = 6;
    /** Quanto esse teto sobe a cada invasao. */
    public int concurrentInvadersPerWave = 4;
    /**
     * Teto absoluto de invasores vivos ao mesmo tempo.
     *
     * <p>A invasao nao tem numero fixo de mobs: ela spawna sem parar ate o fim
     * da noite, entao e este valor que segura a carga do servidor. Baixe se o
     * servidor sofrer nas invasoes altas.
     */
    public int maxConcurrentInvaders = 100;
    /**
     * Teto de zumbis <b>extras</b> que nascem junto quando o sorteio tira um
     * zumbi.
     *
     * <p>E diferente de so aumentar o peso no sorteio: o peso muda a
     * proporcao, isto aqui muda a <i>quantidade</i>. O zumbi e a base da
     * horda, entao ele chega em grupo enquanto os outros tipos chegam um a um.
     *
     * <p>O numero e liberado aos poucos, um a cada
     * {@code zombieExtraSpawnWavesPerStep} invasoes — nas primeiras noites o
     * zumbi chega sozinho, como todo mundo.
     */
    public int zombieExtraSpawnCount = 2;
    /** Quantas invasoes para liberar mais um zumbi extra por sorteio. */
    public int zombieExtraSpawnWavesPerStep = 4;
    /**
     * Quanto a <b>vida</b> de cada invasor cresce por invasao, somado a 1.0.
     *
     * <p>O teto de invasores vivos e so metade da escalada: sem isto, a noite
     * 30 e a noite 5 tem exatamente o mesmo zumbi, so que em maior numero. Com
     * o padrao (0.08), a invasao 1 usa a vida normal da especie, a 10 usa
     * 1.72x, e a partir da ~26 fica presa no teto de
     * {@code invaderHealthMultiplierMax} — mais ou menos quando o teto de
     * quantidade tambem satura, para as duas rampas terminarem juntas.
     *
     * <p>Aplicado com {@code setBaseValue} no atributo, nao com
     * {@code EntityAttributeModifier}: o construtor do modifier mudou entre
     * 1.20.1 (UUID) e 1.21 (Identifier), enquanto {@code setBaseValue} e igual
     * nas duas. Mesma razao da velocidade variavel dos zumbis.
     */
    public double invaderHealthPerWave = 0.08D;
    /** Teto do multiplicador de vida. 1.0 desliga a escalada de vida. */
    public double invaderHealthMultiplierMax = 3.0D;
    /**
     * Quanto o <b>dano corpo a corpo</b> de cada invasor cresce por invasao,
     * somado a 1.0.
     *
     * <p>Sobe mais devagar que a vida de proposito: vida a mais so alonga a
     * luta, dano a mais mata o jogador. Com o padrao, a invasao 21 chega ao
     * teto de 2x — um zumbi de 3 de dano passa a bater 6.
     *
     * <p>Nao afeta o esqueleto: o dano da flecha vem do projetil, nao do
     * atributo de ataque. Tambem nao afeta creeper e ghast, que nao tem esse
     * atributo (o dano deles e a explosao / a bola de fogo).
     */
    public double invaderDamagePerWave = 0.05D;
    /** Teto do multiplicador de dano. 1.0 desliga a escalada de dano. */
    public double invaderDamageMultiplierMax = 2.0D;
    /**
     * Invasores dropam item quando morrem?
     *
     * <p>Padrao false: a invasao spawna centenas de mobs por noite, entao os
     * drops viravam uma montanha de itens (e de lag) que nao tem nada a ver
     * com o desafio. A recompensa da noite vem do saque que o Nexus solta ao
     * amanhecer, nao de farmar a horda.
     */
    public boolean invadersDropLoot = false;

    // ------------------------------------------------- chances de habilidade
    // Sempre abaixo dos mobs "normais": a soma das habilidades especiais de um
    // tipo de mob nunca chega perto de 100%.
    /**
     * Chance de um creeper receber a habilidade de se explodir no obstaculo.
     *
     * <p>Padrao 1.0 (todos): desde que o peso de spawn do creeper caiu muito,
     * um creeper que nao sabe abrir passagem simplesmente nao contribui em
     * nada quando a horda encontra um muro.
     */
    public double creeperBreachChance = 1.0D;
    /**
     * Pavio do creeper depois de encostar no obstaculo, em ticks (60 = 3s).
     *
     * <p>E o tempo <b>total</b> ate a explosao: a segunda metade dele e o
     * inchaco branco do vanilla, para o jogador ter aviso visual e chance de
     * reagir em vez de levar uma explosao sem nenhum sinal.
     */
    public int creeperObstacleFuseTicks = 60;
    /**
     * Teto de tempo, em ticks, que um creeper fica tentando <b>chegar</b> ao
     * obstaculo antes de acender de qualquer jeito.
     *
     * <p>So vale para o caso de emergencia (ficou preso no caminho): uma
     * explosao mal posicionada e melhor que um creeper eternamente empacado.
     */
    public int creeperBreachTimeoutTicks = 100;
    /** Chance de uma aranha nascer sabendo cuspir teia. */
    public double spiderWebChance = 0.25D;
    /**
     * Chance de um zumbi nascer <b>sapador</b>: o que abre passagem pelo
     * obstaculo.
     *
     * <p>Ele escolhe a ferramenta pelo material — isqueiro na madeira,
     * picareta no resto — entao esta unica chance cobre o que antes eram duas
     * habilidades separadas (mineiro e incendiario).
     */
    public double zombiePickaxeChance = 0.28D;
    /**
     * Chance de um zumbi nascer <b>construtor</b>: o unico invasor que coloca
     * bloco no mundo.
     *
     * <p>Ele monta a escalada rente a um obstaculo alto e ergue rampa ate um
     * Nexus suspenso, sempre com escada nos lados livres para o resto da horda
     * subir junto. Absorveu a chance do antigo construtor de pilar, que deixou
     * de existir como habilidade separada.
     */
    public double zombieLadderChance = 0.28D;
    /** Chance de um zumbi nascer com uma unica TNT para arremessar. */
    public double zombieTntChance = 0.07D;
    /**
     * Multiplicador aplicado a chance de zumbi construtor quando o Nexus esta
     * suspenso no ar ou bem acima do chao.
     *
     * <p>E a unica habilidade que resolve esse cenario, entao faz sentido a
     * horda trazer mais dela quando ele acontece.
     */
    public double elevatedNexusBuilderBonus = 2.5D;
    /**
     * Multiplicador aplicado a chance de zumbi sapador quando o Nexus esta
     * enterrado — o espelho de {@link #elevatedNexusBuilderBonus}.
     *
     * <p>A invasao sempre nasce na superficie, entao contra uma base
     * subterranea o tunel do sapador e o unico caminho. Sem este bonus a horda
     * chegaria em cima da base com dois ou tres mobs capazes de descer.
     */
    public double buriedNexusMinerBonus = 2.5D;

    // --------------------------------------------- velocidade dos zumbis
    /** Chance de um zumbi nascer mais lento que o normal. */
    public double zombieSlowChance = 0.25D;
    /** Chance de um zumbi nascer mais rapido, ja na primeira invasao. */
    public double zombieFastChanceBase = 0.08D;
    /**
     * Quanto a chance de zumbi rapido sobe a cada invasao.
     *
     * <p>E o que faz a horda ir ficando mais agressiva com o tempo sem precisar
     * de mais mobs: as mesmas quantidades chegam antes. Limitado por
     * {@code zombieFastChanceMax}.
     */
    public double zombieFastChancePerWave = 0.035D;
    /** Teto da chance de zumbi rapido, para a horda nunca virar so corredores. */
    public double zombieFastChanceMax = 0.55D;
    /** Multiplicador de velocidade do zumbi lento. */
    public double zombieSlowFactor = 0.75D;
    /** Multiplicador de velocidade do zumbi rapido. */
    public double zombieFastFactor = 1.3D;

    /** Dureza maxima de bloco que um zumbi mineiro consegue quebrar. */
    public double maxMineHardness = 30.0D;
    /** Ticks que o zumbi leva minerando um bloco (multiplicado pela dureza). */
    public int mineTicksPerHardness = 14;
    /**
     * Angulo total do campo de visao do invasor, em graus.
     *
     * <p>Usado para decidir se ele <i>enxerga</i> um jogador ou uma torreta e
     * pode escolher como alvo. Fora do cone, ele simplesmente segue para o
     * Nexus. 120 graus e o cone humano aproximado: 60 para cada lado do rumo
     * em que a cabeca esta virada.
     */
    public double invaderFieldOfViewDegrees = 120.0D;
    /**
     * Raio, em blocos, que os outros invasores desocupam em volta de quem esta
     * cavando ou construindo.
     *
     * <p>Sem isso a horda empurrava o trabalhador para fora do ponto exato de
     * que a tarefa precisa, e o servico nunca terminava. Quem ja esta em
     * alcance de golpe do Nexus nunca recua — chegar no bloco vem antes.
     */
    public double workerClearanceRadius = 3.0D;
    /**
     * Deixa qualquer invasor construir um caminho de blocos (pilar/pontilhar)
     * quando fica preso e o Nexus esta visivelmente acima dele. E uma
     * heuristica simples, nao um pathfinder — desligue se nao quiser mobs
     * colocando bloco no mundo.
     */
    public boolean invadersCanBridge = true;
    /**
     * Deixa o zumbi sapador cavar um tunel descendente quando fica preso e o
     * Nexus esta visivelmente abaixo dele — o espelho de
     * {@link #invadersCanBridge}, para a base subterranea.
     *
     * <p>Desligue se nao quiser que a invasao remova bloco do mundo por
     * iniciativa propria. Com isso desligado, uma base enterrada e bem fechada
     * fica praticamente inatacavel.
     */
    public boolean invadersCanTunnel = true;
    /**
     * Ticks por bloco removido pelo tunel do sapador.
     *
     * <p>Deliberadamente mais rapido que o {@code mineTicksPerHardness} de
     * arrombar parede: um tunel sao dezenas de blocos, e no ritmo de parede
     * (uns 21 ticks por bloco de pedra) ele nao terminaria dentro de uma noite.
     */
    public int tunnelTicksPerBlock = 8;
    /**
     * Alcance, em blocos, dentro do qual um invasor mantem o alvo de combate
     * atual (jogador ou torreta) em vez de esquece-lo e voltar para o Nexus.
     *
     * <p>E o que garante que o Nexus continua sendo a prioridade: um alvo mais
     * longe que isso e "esquecido" a cada tick, entao o mob nunca sai do
     * caminho para cacar algo distante — so briga com o que realmente estiver
     * bloqueando a passagem. Com varias torretas espalhadas, isso evita que o
     * invasor tenha que mata-las todas em sequencia antes de sequer tentar o
     * bloco.
     */
    public double nexusPriorityEngageRange = 6.0D;
    /**
     * Alcance, em blocos, no qual um invasor <b>de ataque a distancia</b>
     * (esqueleto e afins) prioriza atirar numa torreta.
     *
     * <p>E bem maior que {@code nexusPriorityEngageRange} de proposito: ele
     * atira parado, sem sair do caminho, entao priorizar a torreta de longe
     * nao atrapalha a marcha ate o Nexus.
     */
    public double rangedTurretPriorityRange = 20.0D;
    /**
     * Teto de tempo, em ticks, que qualquer invasor fica focado numa torreta
     * antes de desistir e voltar para o Nexus.
     */
    public int maxTurretEngageTicks = 200;
    /** Carencia, em ticks, antes do invasor poder mirar em outra torreta. */
    public int turretIgnoreTicksAfterGiveUp = 120;
    /** Ticks por ponto de dureza para arrombar uma porta fechada. */
    public int doorBreakTicksPerHardness = 10;

    // ------------------------------------------------------------- torreta
    /** Multiplicador de dano global das torretas. */
    public double turretDamageMultiplier = 1.0D;
    /** Torretas gastam municao? Deixe false para municao infinita. */
    public boolean turretConsumesAmmo = true;
    /** Vida recuperada por unidade de material usada no reparo (botao direito). */
    public double turretRepairHealthPerItem = 8.0D;
    /**
     * Abertura vertical do cone de visao da torreta, em graus para cima e para
     * baixo.
     *
     * <p>Ela gira 360 graus na horizontal, mas so inclina ate este limite —
     * o que deixa dois pontos cegos, um logo acima e outro logo abaixo dela.
     * Mobs fora do cone nunca sao escolhidos como alvo, entao ela nunca trava
     * mirando algo que jamais conseguiria apontar. Suba para 80+ se quiser
     * pontos cegos bem pequenos.
     */
    public double turretVerticalFovDegrees = 60.0D;

    // ------------------------------------------------- modulos da torreta
    // Cada valor e o ganho POR GRAU do modulo correspondente, e cada torreta
    // so aceita dois tipos de modulo — entao o teto real de qualquer um deles
    // e "valor x grau maximo", nao a soma de todos. Ver TurretModifier.
    /** Alcance a mais por grau do modulo de Alcance (0.15 = +15%). */
    public double turretModuleRangePerGrade = 0.15D;
    /** Dano a mais por grau do modulo de Dano. */
    public double turretModuleDamagePerGrade = 0.20D;
    /** Vida maxima a mais por grau do modulo de Fortificacao. */
    public double turretModuleHealthPerGrade = 0.25D;
    /** Capacidade de municao a mais por grau do modulo de Aljava. */
    public double turretModuleAmmoPerGrade = 0.50D;
    /** Reducao do tempo de recarga por grau do modulo de Cadencia (0.15 = -15%). */
    public double turretModuleReloadPerGrade = 0.15D;
    /**
     * Chance por grau de o modulo de Catador poupar a flecha do disparo.
     *
     * <p>Tem teto de 0.9 no codigo: mesmo com uma config exagerada a torreta
     * nunca vira municao infinita, senao o carregador (e o modulo de Aljava
     * junto) perderia o sentido.
     */
    public double turretModuleSavePerGrade = 0.20D;
    /**
     * Segundos de efeito por grau dos modulos de Gelo e Veneno.
     *
     * <p>O nivel do efeito acompanha o grau: grau 1 aplica o efeito I, grau 3
     * aplica o III.
     */
    public double turretModuleEffectSeconds = 2.0D;

    // --------------------------------------------------------------- totem
    /** Cooldown do Totem de Reuniao, em ticks. */
    public int totemCooldown = 600;

    public static DtbConfig get() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }

    private static Path path() {
        return FabricLoader.getInstance().getConfigDir().resolve(DefendTheBlock.MOD_ID + ".json");
    }

    private static DtbConfig load() {
        Path file = path();
        if (Files.exists(file)) {
            try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                DtbConfig loaded = GSON.fromJson(reader, DtbConfig.class);
                if (loaded != null) {
                    loaded.save();
                    return loaded;
                }
            } catch (Exception e) {
                DefendTheBlock.LOGGER.error("Falha ao ler {}, usando os valores padrao.", file, e);
            }
        }
        DtbConfig fresh = new DtbConfig();
        fresh.save();
        return fresh;
    }

    public void save() {
        Path file = path();
        try {
            Files.createDirectories(file.getParent());
            try (Writer writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
                GSON.toJson(this, writer);
            }
        } catch (IOException e) {
            DefendTheBlock.LOGGER.error("Nao foi possivel salvar {}", file, e);
        }
    }
}
