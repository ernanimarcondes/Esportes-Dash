# Esportes-Dash

Painel de esportes para Android TV, com fundo preto, cartões em grafite, azul-gelo e destaque em âmbar no quadro selecionado e na próxima sessão de F1.

> **Baseado no [Free My TV, de simbasjungles e colaboradores](https://github.com/simbasjungles/free-my-tv), e desenvolvido a partir do [TV-Dashboard](https://github.com/ernanimarcondes/TV-Dashboard).** A licença MIT e os avisos dos componentes utilizados estão preservados. Créditos detalhados em [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

Este é o projeto independente do painel esportivo. Para a base com Dash Pessoal e suporte à implementação de outros perfis, consulte TV-Dashboard.

## Baixar e instalar

Baixe **[Esportes-Dash-v1.6.1.apk](https://github.com/ernanimarcondes/Esportes-Dash/releases/download/v1.6.1/Esportes-Dash-v1.6.1.apk)** na [página da versão](https://github.com/ernanimarcondes/Esportes-Dash/releases/tag/v1.6.1). O APK é público, sem configurações pessoais, e dispensa compilação. Requer Android TV 8 ou superior; veja as orientações e limitações em **Compatibilidade e instalação** abaixo.

Com a depuração habilitada e autorizada na sua TV, use o ADB oficial:

```text
adb connect ENDERECO_DA_TV:5555
adb install -r Esportes-Dash-v1.6.1.apk
```

Abra Free My TV → Home Screen → Esportes Dash. Configure sua cidade no aplicativo. Para voltar à tela de fábrica, selecione Original. As próximas versões públicas usarão a mesma chave de assinatura para permitir atualização sem desinstalar. APKs compilados por outras pessoas ou das variantes Free My TV e TV-Dashboard podem ter assinatura diferente: nesse caso, volte a Original antes de remover a variante anterior. Este APK público não substitui por atualização a instalação personalizada do autor.

O arquivo **SHA256SUMS.txt** da versão permite conferir a integridade do download. As chaves de assinatura ficam fora do repositório e não são distribuídas.

## Novidades da versão 1.6.0: Playoffs

A última aba dos painéis **NBA, NFL, NHL e MLB** agora mostra a chave dos playoffs, com a identidade visual de cada liga, logos das conferências e troféus ilustrados em alta resolução. As abas anteriores continuam disponíveis.

- **NFL:** Wild Card, Divisional, finais AFC/NFC e Super Bowl; folga dos líderes e reseeding após o Wild Card. Jogos usa a rodada oficial atual e Resultados a anterior, sem incluir o Pro Bowl.
- **NBA:** Play-In, primeira rodada, semifinais, finais de conferência e Final; séries melhor de sete na chave principal.
- **NHL:** chave por divisões e Wild Cards, duas rodadas, finais de conferência e Stanley Cup Final; séries melhor de sete.
- **MLB:** Wild Card (melhor de três), Division Series (melhor de cinco), finais de liga e World Series (melhor de sete), com as folgas dos dois primeiros de cada liga.
- **Antes da definição oficial:** mostra **Panorama provisório**, uma projeção conforme a classificação disponível. Não representa vaga garantida nem previsão. A indicação é ocultada quando a fonte oferece a chave oficial completa.
- **Durante os playoffs:** confrontos, placares e vencedores vêm dos eventos publicados pela fonte, na temporada correspondente. Fases futuras permanecem a definir até a confirmação dos classificados; a NFL preserva sua regra de reseeding.
- **Atualização:** a aba consulta os dados ao abrir e depois aproximadamente a cada cinco minutos na NFL; nas demais ligas, cinco minutos na pós-temporada ou 15 minutos no panorama provisório, enquanto o painel está ativo. Sem resposta válida, conserva o cache. Não é um serviço de placar ao vivo.
- **Visual:** troféus isolados de artes oficiais, proporções preservadas, redução de alta qualidade para a resolução física da TV e espaço separado para a legenda de campeão e o confronto final.

Capturas reais da validação na TV em 27/11/2026. As imagens retratam aquele momento e dependem da cobertura da fonte; não são dados ao vivo.

| NBA | NFL |
| --- | --- |
| ![Playoffs NBA com Play-In e caminho até a Final](docs/images/nba-playoffs.png) | ![Playoffs NFL com AFC, NFC e caminho até o Super Bowl](docs/images/nfl-playoffs.png) |

| NHL | MLB |
| --- | --- |
| ![Chave NHL e Stanley Cup ilustrada](docs/images/nhl-playoffs.png) | ![Chave MLB, World Series e indicação de campeão](docs/images/mlb-playoffs.png) |

## Correções da versão 1.6.1

- Calendários por time de NBA, NHL e MLB consultados a cada 30 minutos.
- Jogos de hoje e de amanhã têm prioridade na fila de consultas; partidas pendentes que atravessam a meia-noite mantêm consultas de cinco minutos.
- Proteção contra respostas atrasadas que regressem jogos encerrados/em andamento para agendados; placares ausentes são apresentados sem inventar valores.
- Escudos dos playoffs alinhados à resolução física, evitando uma segunda redução. A janela Sobre mostra a versão instalada e os créditos atuais.

## TV e entradas HDMI

Na tela inicial, **TV / HDMI** abre o seletor de entradas. **TV · canais / antena** solicita os canais da televisão; cada HDMI abre a entrada correspondente, com o nome e o estado informados pelo aparelho. Entradas em espera continuam disponíveis para seleção. A disponibilidade dos canais depende da antena e da sintonia já configuradas na TV.

## O painel

![Esportes Dash com o mapa compacto de F1 e setores coloridos](docs/images/esportes-dashboard.png)

- Classificações: Brasileirão Série A e B, Premier League, Ligue 1, LaLiga, Liga Portugal e Bundesliga. Troca a cada 30 segundos. As classificações de futebol são consultadas novamente a cada 15 minutos enquanto o painel está aberto.
- Jogos do dia: dois confrontos por página, escudos e horários de Brasília, em ordem de horário. Troca a cada 10 segundos.
- Resultados: partidas encerradas nas últimas 72 horas em ordem de data e horário, dois confrontos por página e troca a cada 10 segundos.
- Futebol de clubes e seleções: ligas selecionadas, Libertadores, Sul-Americana, Champions, Europa League, Conference League, copas nacionais e outras competições importantes disponíveis na fonte. Nas copas nacionais, prioriza os clubes das ligas acompanhadas; amistosos priorizam seleções de maior destaque.
- Fórmula 1: programação e traçado vetorial compacto do próximo GP por 30 segundos; classificação de pilotos em páginas consecutivas de dez nomes, com 15 segundos por página; construtores por 15 segundos. A próxima sessão permanece visível. Os 26 circuitos usam o mesmo enquadramento proporcional, setores coloridos e desenho vetorial na resolução da tela; os números das curvas ficam no painel exclusivo de F1. As classificações de pilotos e construtores mostram as logos das equipes em alta qualidade.
- NBA e NFL: até oito times por página, com troca a cada 15 segundos. Todas as páginas da conferência atual são mostradas antes da próxima. NHL e MLB compartilham o quadro: primeiro são exibidas todas as páginas de cada conferência da NHL, depois de cada liga da MLB. OK nos quadros NBA e NFL abre seus respectivos painéis exclusivos; o quadro compartilhado NHL/MLB abre a tela exclusiva da liga que estiver sendo exibida no momento do clique.
- Relógio, data, clima da cidade configurada e atalhos para aplicativos, TV/HDMI e ajustes.
- Escudos de futebol, seleções, NBA, NFL, NHL e MLB priorizam as versões da ESPN próprias para fundo escuro em todos os quadros, incluindo jogos do dia e resultados recentes. O original é usado como alternativa se a variante não estiver disponível. O carregador mantém o recorte transparente e a redução de alta qualidade para o tamanho real da tela, sem recolorir os escudos. Variantes antigas de Athletico-PR, New York Jets e Cleveland Guardians são evitadas para preservar as identidades atuais.

As classificações de futebol, NBA, NFL, NHL e MLB, os dados de resultados/classificação de F1 e a programação das sessões de F1 são consultados aproximadamente a cada 15 minutos, enquanto o dashboard está aberto. Os jogos de hoje mantêm cinco minutos; os resultados de dias anteriores e o clima, 30 minutos. Jogos de dias anteriores ainda em andamento ou com início passado sem confirmação são consultados a cada cinco minutos até a definição. Respostas atrasadas que regressem um jogo de encerrado/em andamento para agendado não substituem o placar já conhecido; correções mais recentes de placares finais continuam aceitas.

Os tempos acima controlam a rotação visual. As consultas de dados são periódicas, com cache local e conservação da última resposta válida. Não é um serviço de placar em tempo real. Não há grade de transmissão de TV. A cobertura depende das fontes e pode ter jogos ausentes, dados indisponíveis ou programação alterada.

## Novo painel exclusivo de Fórmula 1

Na tela principal, selecione o quadro **Fórmula 1** e pressione **OK** no controle: ele abre um painel de F1 em tela cheia. O botão **Voltar** retorna ao Esportes Dash e mantém o quadro selecionado.

![Painel de F1: circuito, programação, pilotos e construtores](docs/images/f1-dashboard.png)

- **Visão geral:** próximo GP, programação dos treinos, Qualy e Race, próxima sessão, classificações e próximas corridas.
- **Pilotos:** classificação completa, logo da equipe, pontos, vitórias e pódios da temporada.
- **Construtores:** logos, pontos, vitórias, pódios e comparação de pontos.
- **Calendário:** datas e horários de Brasília para as corridas da temporada.
- **Resultados:** classificação final de cada GP em ordem do calendário, da primeira corrida até a mais recente, com troca automática a cada 30 segundos. Mostra posições, logos, tempos/status, pontos e a volta mais rápida (piloto e tempo), quando disponível na fonte. Ao chegar à última corrida, recomeça pela primeira.
- **26 circuitos preparados:** traçados com linhas contínuas, curvas numeradas, largada e setores em vermelho, azul e amarelo. O mapa muda automaticamente conforme o próximo GP. A imagem intermediária é renderizada com três vezes a resolução de exibição e reduzida com alta qualidade para o tamanho real da tela. Os nomes dos setores aparecem somente na legenda abaixo do desenho.

![Resultados de F1 na ordem do calendário, com a volta mais rápida](docs/images/f1-results.png)

Novos resultados entram automaticamente após a publicação pela fonte, sem recompilar ou reinstalar. Com o painel aberto, a consulta ocorre aproximadamente a cada 15 minutos; ao retornar ao painel, ele verifica se a atualização está vencida. Novas corridas são acrescentadas à sequência do calendário sem interromper o GP exibido. Sem conexão, conserva a última resposta válida.

O painel de F1 usa fundo preto, grafite e vermelho. Os pódios são calculados pelos resultados dos Grandes Prêmios da temporada; sprints não entram nessa contagem. Logos e mapas têm suas fontes indicadas nos assets e nos créditos.

## Painéis de jogos e resultados

Selecione **Jogos do dia** ou **Resultados recentes** na tela principal e pressione **OK**. **Voltar** retorna ao mesmo quadro do Esportes Dash.

![Jogos do dia: aba Todos em lista cronológica](docs/images/jogos-do-dia-lista.png)

![Filtros de jogos com cartões e autores dos gols](docs/images/jogos-do-dia.png)

- **Jogos do dia:** fundo preto e verde-esmeralda. A aba Todos mostra uma lista cronológica em duas colunas, com até 48 partidas por página, horários, escudos e placares/status. Os filtros A seguir, Em andamento e Encerrados mantêm seis cartões por página. Os jogos seguem a ordem de horário; horários desconhecidos ficam no final. As páginas mudam automaticamente a cada 20 segundos, sem controles de próxima página.
- **Autores dos gols:** os cartões de futebol e NHL mostram os autores e os momentos dos gols quando a fonte oferece esses dados. No futebol, inclui acréscimos, pênaltis e gols contra; na NHL, período e tempo. Assistências e cobranças de shootout não são apresentadas como gols. Mais de quatro linhas por time alternam a cada cinco segundos. Sem cobertura, informa a indisponibilidade em vez de completar com dados estimados.
- **Resultados recentes:** identidade roxa e aba **Todos** primeiro, seguida pelas datas do mais antigo para o mais novo, sem aba exclusiva para hoje. A janela de resultados é móvel de 72 horas e pode alcançar partes de quatro datas. Todos inclui também os jogos de hoje já encerrados dentro dessa janela.
- **Todos em lista:** até 48 partidas por página, distribuídas em duas colunas, em ordem de data e horário. Quando necessário, muda a página a cada 20 segundos. As abas por data usam os seis cartões com detalhes dos gols.
- **Tela principal compacta:** conserva dois confrontos por quadro e não exibe autores dos gols; eles ficam nos painéis de detalhes.

![Resultados recentes com cartões e detalhes dos gols](docs/images/resultados-recentes.png)

![Todos os resultados em lista cronológica](docs/images/resultados-lista.png)

Os novos painéis compartilham os dados e o carregador de escudos da tela principal. As consultas e o processamento de imagens ocorrem em segundo plano, com limites de concorrência e cache local. A tela principal evita redesenhos repetidos quando não há mudança; comandos do controle, imagens e dados novos continuam provocando atualização imediata. Nos detalhes, os temporizadores mantêm as transições de cinco e vinte segundos.

**Continuaremos melhorando os demais quadros do Esportes Dash**, com novos painéis de detalhes e ajustes de visualização e navegação.

## Painéis exclusivos de NBA, NFL, NHL e MLB

Selecione o quadro **NBA** ou **NFL** e pressione **OK**. No quadro compartilhado **NHL/MLB**, OK abre a liga que está visível naquele momento. **Voltar** retorna ao mesmo quadro da tela principal. A NBA usa azul e vermelho; a NFL, vermelho e azul-marinho; a NHL, prata e grafite; a MLB, azul-marinho e vermelho. Todas mantêm o fundo preto e os logos originais das ligas.

- **Visão geral:** líderes das duas conferências/ligas e dois resumos independentes com até dois confrontos por quadro. Eles alternam a cada **15 segundos**, percorrendo toda a lista antes de reiniciar. Resultados começam pelo par mais recente e seguem para os anteriores; quantidade ímpar deixa um confronto na última página. Com até dois jogos, o quadro permanece fixo. Ao retornar à Visão geral, os ciclos recomeçam.
- **Classificações:** Leste/Oeste para NBA e NHL, AFC/NFC para NFL e Americana/Nacional para MLB. As tabelas completas usam duas colunas, linhas uniformes, escudos com tamanho visual equilibrado e textos centralizados verticalmente. NBA/MLB mostram campanha e aproveitamento; NFL inclui empates como meia vitória; NHL mostra pontos e campanha V–D–OT.
- **Jogos:** na NFL, usa a semana oficial da fonte, incluindo os jogos já encerrados dessa semana. Na NBA, NHL e MLB, reúne o confronto em andamento de cada time ou seu próximo confronto, sem limitar a um dia ou a um intervalo de datas. Partidas compartilhadas são exibidas uma única vez. Os horários exibidos continuam sendo de Brasília.
- **Resultados:** semana oficial anterior na NFL; na NBA, NHL e MLB, reúne o último confronto encerrado de cada time, mesmo que tenha ocorrido em datas diferentes, sem duplicar partidas compartilhadas.
- Páginas de jogos e resultados mudam a cada 20 segundos quando necessário, sem botões de próxima página.
- Logos originais das ligas em 500 px, recorte transparente e redução com tratamento de alfa para a resolução física da TV. Os escudos compartilham o carregador de alta qualidade e o cache dos demais quadros.
- Consultas adicionais são feitas somente para a liga aberta. A semana atual da NFL e os placares de hoje são verificados a cada cinco minutos; a semana anterior da NFL é conservada por 30 minutos. Na NBA, NHL e MLB, os calendários dos times são consultados na abertura e conservados por 30 minutos; ficam em cache somente os dois últimos confrontos encerrados e até três confrontos atuais/futuros de cada time. Isso limita o processamento sem criar um recorte de datas. Os placares diários mais recentes complementam esse cache. Classificações mantêm 15 minutos. As identidades das semanas da NFL são persistidas no cache, sem inferi-las por intervalos de datas. Na MLB, durante o intervalo entre temporadas, a consulta combina a programação futura disponível com os jogos da última temporada regular e pós-temporada. Datas em outro ano mostram o ano abreviado. O cache antigo da NBA é migrado e calendários não substituem placares finais ou em andamento por um estado pré-jogo atrasado. A cobertura depende da fonte.

### Amostras da versão 1.5.0

Capturas reais da validação na TV em 26/11/2026. Os placares e as classificações retratam aquele momento; as imagens não são dados ao vivo. Clique para ampliar.

| NHL — prata e grafite | MLB — azul-marinho e vermelho |
| --- | --- |
| ![NHL: Visão geral com as duas conferências e resumos automáticos](docs/images/nhl-dashboard.png) | ![MLB: Visão geral com as duas ligas e resumos automáticos](docs/images/mlb-dashboard.png) |
| ![NHL: classificação completa do Oeste com linhas e escudos alinhados](docs/images/nhl-classificacao.png) | ![MLB: classificação completa da Nacional com linhas e escudos alinhados](docs/images/mlb-classificacao.png) |

Os dois lados da Visão geral mantêm as mesmas dimensões, margens e colunas. As classificações usam espaçamento uniforme e preservam as proporções dos escudos.

### Resumos que alternam a cada 15 segundos

Estas duas capturas da NBA mostram pares diferentes de confrontos após uma troca automática. O comportamento é compartilhado por **NBA, NFL, NHL e MLB**: até dois jogos por quadro, listas independentes e reinício somente depois de percorrer todos os confrontos.

| Antes da troca | Após a troca automática |
| --- | --- |
| ![NBA: pares de confrontos antes da rotação](docs/images/nba-resumos-inicio.png) | ![NBA: próximos pares de confrontos após a rotação de 15 segundos](docs/images/nba-resumos-15s.png) |

<details>
<summary>Ver resultados da NHL e MLB e a Visão geral atualizada da NFL</summary>

![NHL: último resultado de cada time em lista](docs/images/nhl-resultados.png)

![MLB: último resultado de cada time, incluindo a pausa entre temporadas](docs/images/mlb-resultados.png)

![NFL: Visão geral com as duas conferências e resumos da semana atual e anterior](docs/images/nfl-visao-geral.png)

</details>

![Classificação completa do Leste no painel exclusivo da NBA](docs/images/nba-classificacao.png)

![NBA: confrontos atuais de cada time](docs/images/nba-jogos.png)

![NBA: último confronto encerrado de cada time](docs/images/nba-resultados.png)

![Classificação completa da AFC no painel exclusivo da NFL](docs/images/nfl-classificacao.png)

![NFL: jogos da semana oficial atual](docs/images/nfl-jogos.png)

![NFL: resultados da semana anterior](docs/images/nfl-resultados.png)

## Compilar

Requisitos: Python 3, JDK 17+, Android SDK com `build-tools;34.0.0` e `platforms;android-34`. Defina `JAVA_HOME` e `ANDROID_HOME`:

```text
python build.py
```

O APK genérico fica em `out/Esportes-Dash.apk`. A compilação usa uma chave de desenvolvimento criada localmente em `.local/debug.keystore`. A chave e o APK ficam fora do histórico de código do Git; o APK público pronto é distribuído em Releases. Guarde sua própria chave para assinar futuras atualizações; não publique a chave.

O build padrão ignora `config.properties` e não contém cidade, coordenadas ou credenciais pessoais. Para definir padrões locais, copie `config.example.properties` para `config.properties` e compile com `python build.py --personal`. A cidade também pode ser escolhida no aplicativo.

Para preparar uma distribuição pública com chave persistente própria, use `python build.py --release`. Essa opção ignora configurações pessoais e não pode ser combinada com `--personal`. Guarde em segurança os dois arquivos locais `.local/release.keystore` e `.local/release-signing.json`; são necessários para assinar atualizações compatíveis. Não os publique.

## Compatibilidade e instalação

Android TV 8 ou superior. O layout foi validado em uma TCL com Android 11 e interface de 1280×720. Outros firmwares precisam de validação própria. O modo Original e as proteções do Free My TV foram preservados.

**Esta variante preserva o identificador Android `io.freemytv`, usado pela infraestrutura de recuperação do projeto original. Ela não é instalada lado a lado com TV-Dashboard ou Free My TV.** APKs assinados com chaves diferentes não atualizam uns aos outros. Se estiver trocando de variante e precisar desinstalar, volte primeiro para Original pelo aplicativo, guarde suas configurações e só então remova a variante anterior. Não apague nem desinstale aplicativos de sistema.

Use o [ADB oficial do Android](https://developer.android.com/tools/releases/platform-tools):

```text
adb connect ENDERECO_DA_TV:5555
adb install -r out/Esportes-Dash.apk
```

Na TV, abra Free My TV → Home Screen → Esportes Dash e autorize a depuração do próprio aplicativo quando solicitada. Original continua disponível. Leia as [instruções do Free My TV](https://github.com/simbasjungles/free-my-tv#install) antes de ativar a substituição do launcher. Em alguns firmwares TCL é necessário permitir execução em segundo plano:

```text
adb shell "appops set io.freemytv AUTO_START allow || appops set io.freemytv APP_AUTO_START allow"
```

## Fontes e créditos

- [Free My TV](https://github.com/simbasjungles/free-my-tv): código-base, troca de tela inicial e recuperação; MIT.
- [TV-Dashboard](https://github.com/ernanimarcondes/TV-Dashboard): origem desta adaptação esportiva.
- ESPN: tabelas, jogos e escudos públicos. Seus endpoints e a cobertura podem mudar.
- [Jolpica F1](https://github.com/jolpica/jolpica-f1): calendário, classificações e resultados, voltas mais rápidas e dados usados na contagem de pódios de F1.
- [Formula 1](https://www.formula1.com/): referências oficiais dos circuitos e logos. Esses materiais pertencem aos respectivos titulares e não são abrangidos pela licença MIT do código.
- [Open-Meteo](https://open-meteo.com/): clima das coordenadas configuradas pelo usuário.
- [bacinger/f1-circuits](https://github.com/bacinger/f1-circuits): geometria dos circuitos; MIT, aviso preservado nos assets.
- Inter e Rajdhani: SIL Open Font License, arquivos OFL preservados. Material Symbols: aviso de licença preservado.

Marcas, escudos e dados pertencem aos respectivos titulares. Não há afiliação com TCL, Google, ESPN, Spotify, YouTube, ligas ou equipes.

## Privacidade e desenvolvimento

O painel não usa login de YouTube ou Spotify, não mostra músicas nem consulta inscrições de contas: os botões apenas abrem aplicativos instalados. O código de recuperação e integrações opcionais herdado do Free My TV continua no projeto, sem chaves fornecidas. Consulte [PRIVACY.md](PRIVACY.md).

Antes de publicar:

```text
python tools/check_circuit_data.py
python tools/check_standings_rotation.py
python tools/check_team_logos.py
python tools/check_match_panels.py --json-jar CAMINHO/DO/json.jar
python tools/privacy_check.py
```

Os testes de jogos precisam do JDK 17+ e de um JAR [JSON-Java (org.json)](https://github.com/stleary/JSON-java) fornecido localmente; não fazem consultas de rede nem usam contas. Verificam filtros, ordem cronológica, datas brasileiras, paginação, rotações, autores/minutos, persistência e identidade dos resumos. Os exemplos em `tools/fixtures` contêm somente campos esportivos públicos.

Somente código, assets licenciados e exemplos de dados públicos são versionados. Não publique configurações locais, capturas com dados pessoais, caches, sessões, chaves ou APKs pessoais. Os prints de F1 mostram dados esportivos públicos, relógio e data. O print principal do Esportes Dash foi atualizado a pedido do autor e inclui o clima com a cidade exibida no painel. Nenhuma imagem contém contas ou credenciais.
