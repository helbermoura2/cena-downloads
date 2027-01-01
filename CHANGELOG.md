# Changelog — CENA IA

Histórico das versões publicadas neste repositório de distribuição.

## 0.28.59

- BERTimbau brasileiro nos Semelhantes: o CENA entende o pedido livre em português pelo significado, mesmo sem a palavra exata na sinopse em inglês, e ordena as sugestões também pela proximidade de significado com o título e com o pedido. Modelo destilado no aparelho, sem custo e sem internet para essa parte.
- Fonte: revisão `509bc5fe00c6db9f069fc5749c6cedfe23691d61` de `helbermoura2/teclado-br`.

## 0.28.58

- Correção da Alberta do CENA no aparelho: a política de segurança bloqueava o clipe e a voz embutidos e o reprodutor exigia toque, então ela ficava parada no cartaz e sem voz. Agora o clipe em loop toca sozinho, a voz dela toca no botão e o story em vídeo grava com ela se mexendo.
- Fonte: revisão `bd6d288f55412a2cb9fe0f2feeaaada4a7aab79b` de `helbermoura2/teclado-br`.

## 0.28.57

- Alberta do CENA viva de verdade: clipe aprovado em loop suave na tela inicial e no Refinar, falas trocando, voz oficial dela no botão Ouvir a Alberta, memória do que você assistiu e quer assistir, apresentação da primeira escolha no Refinar e presença dela nos stories em imagem e em vídeo, sem trocar de cara.
- Fonte: revisão `d09793e230ea7cbea4e6b257cbb657b23ceb801a` de `helbermoura2/teclado-br`.

## 0.28.56

- Alberta do CENA viva de verdade: recorte transparente animado por malha corporal, pés plantados, quadril mudando de peso, peito respirando, cabeça inclinando, braço do controle gesticulando e cabelo com atraso. Nada de foto deslizando.
- Fonte: revisão `5e66e0d4db24c5683b819e3a22594ddc4b3f9729` de `helbermoura2/teclado-br`.

## 0.28.55

- Alberta do CENA viva na tela inicial e no Refinar, de short e jaqueta roxa sem manga, animada de verdade enquanto na tela: respiração, peso, balanço e falas trocando.
- Fonte: revisão `4000a31bf65580657d00e2b5e9be5390ccc75dcc` de `helbermoura2/teclado-br`.

## 0.28.54

- Refinar não zera mais quando Sugestões têm um título: temas humanos e pool reserva garantem pelo menos seis escolhas específicas sem repetir.
- Ficha Assistido ganha botão Não assisti, desfazendo para Quero assistir.
- Fonte: revisão `526dc34498234629fb73339336d95155838ed6e4` de `helbermoura2/teclado-br`.

## 0.28.53

- Refinar usa a Alberta como IA principal, com o Gemini só de reserva.
- Fonte: revisão `dd41da8d85f511e0497afec0c5458c6ab0d80641` de `helbermoura2/teclado-br`.

## 0.28.52

- Escolhas do Gemini completam o piso de seis sem repetir as Sugestões do CENA: pool de candidatos ampliado e complementação com novas tentativas quando a resposta vem curta ou com item inválido.
- Fonte: revisão `a11e9c55d68abb9740d43090a11415ed5ad3503a` de `helbermoura2/teclado-br`.

## 0.28.51

- Cada Sugestão do CENA com motivo próprio (tema, gêneros e trecho real da sinopse), nunca a mesma frase genérica repetida.
- Gemini complementa só com títulos novos, sem repetir os das Sugestões do CENA, completando o piso de seis.
- Botão direto "+ Quero assistir" nas duas listas, com estado Na sua lista/Já assistiu.
- Fonte: revisão `b2b7dc3e475c4b8d2d9a1bf1a66b886ca9300b61` de `helbermoura2/teclado-br`.

## 0.28.50

- Gemini com piso de seis escolhas: o Worker no ar ainda pedia "até cinco" e devolveu só duas; o app completa a seleção entre os candidatos restantes respeitando o teto de 20 por consulta.
- "Escolhas do Gemini" em lista separada das "Sugestões do CENA", sem completar nem misturar com o catálogo local.
- Fonte: revisão `16d03750ee14824b5ee4923f6fce824d99a5db3e` de `helbermoura2/teclado-br`.

## 0.28.49

- Republicação dos cartões de sugestão inteiros: a release 0.28.48 saiu com o APK da 0.28.47 renomeado (workflow pinando a fonte antiga) e o atualizador recusou por versionCode igual. Esta versão entrega o conteúdo de verdade e separa os motivos de recusa do atualizador.
- Fonte: revisão `5a2bd8ee63b58853008f66128daa851fa3261447` de `helbermoura2/teclado-br`.

## 0.28.48

- Nota: esta release saiu com o APK da 0.28.47 renomeado; substituída pela 0.28.49.

- Cartões de sugestão inteiros no Semelhantes, Descobrir e Para você.
- Fonte: revisão `f11a81bb17f9bb364449bc2da47b354b00ad9fa2` de `helbermoura2/teclado-br`.

## 0.28.47

- Fonte: revisão `033d2c45c288c5b0b25fe7319ec38d3117e4988d` de `helbermoura2/teclado-br`.

## 0.28.46

- Fonte: revisão `95578f62eb2cef6316be3821b613319db6a6b5fd` de `helbermoura2/teclado-br`.

## 0.28.45

- Fonte: revisão `dae0086e20ddde4c028ee2bd198c6411c9c58460` de `helbermoura2/teclado-br`.

## 0.28.44

- Fonte: revisão `aa657e1de57bd320453bd5783052ec8496029f65` de `helbermoura2/teclado-br`.

## 0.28.43

- Fonte: revisão `cfa8d0b558b32d83c97509582a54eefd2061e5b2` de `helbermoura2/teclado-br`.

## 0.28.42

- Leva 1 do premium VIP: acabamento e base segura; build release assinado com shrink (não-debuggable), atualização com progresso e retomada, logo sem decode duplicado e CSP mais fechada (`form-action 'self'`).
- Fonte: revisão `7edcf343658151234ad2da684b62e2792d136bda` de `helbermoura2/teclado-br`.

## 0.28.37

- O logo voltou a ser animado: o triângulo do cabeçalho e o emblema da Home exibem o loop contínuo com a fumaça roxa, como antes. A imagem parada aparece só quando o aparelho pede movimento reduzido nas acessibilidades. Nada mais mudou em relação à 0.28.36.
- Fonte: revisão `50f99fa7e55234ea83083f2c4d8ee24049043403` de `helbermoura2/teclado-br`.

## 0.28.36

- Rodada 1 visual: primário lavanda único com contraste aprovado, alvos de toque de 44px e piso tipográfico de 11px.
- Botões mostram o trabalho dentro deles (analisando, buscando, salvando, gerando a imagem do Story); grades carregam com skeleton violeta; indicador da navegação inferior desliza entre as abas.
- Limpeza: README da fonte atualizado, AGENTS.md do CENA e notas da versão.
- Fonte: revisão `a22ef75c01893b9dfca67836b077884020dbbdd3` de `helbermoura2/teclado-br`.

## 0.28.35

- Cartão de trailer na sinopse e texto mais legível; busca pelo título e ano quando o catálogo não traz vídeo ou o trailer sai do ar.
- Fonte: revisão `798a70928b44c5e089d4fab43a22a6912b08c959` de `helbermoura2/teclado-br`.

## 0.28.34

- 100 melhores filmes e séries no Descobrir, por nota IMDb via Cinemeta.
- Botão Ver trailer na sinopse, que abre o trailer no YouTube — ou uma busca pelo trailer oficial quando não houver.
- Fonte: revisão `fc8931bf30396a60b3773325455d323d7d2e4a6a` de `helbermoura2/teclado-br`.

## 0.28.33

- Logos transparentes no cabeçalho e no cartão da Home.
- Fonte: revisão `cdffd95036d58ce9b4d5945703b6f2b65a50505f` de `helbermoura2/teclado-br`.
