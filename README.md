# CENA — atualizações para Android

[Ver e baixar a versão mais recente](https://github.com/helbermoura2/cena-downloads/releases/latest)

## O que é este repositório

Este repositório é só a distribuição do **CENA IA** para Android. Aqui ficam as releases publicadas, o fluxo de build e publicação e o Worker da Cloudflare usado pelo app. O código-fonte do aplicativo não está aqui.

O código-fonte do CENA IA vive no repositório privado **helbermoura2/teclado-br**, numa revisão fixada (pinada) para cada release. Na versão atual, 0.28.40, a revisão é `b844028d02c3fef1b97ec2cdfa6eb4b1cf360d21`. O código de desenvolvimento e a chave de assinatura permanecem privados.

## Instalação e atualização

A edição oficial **CENA IA** é a que antes se chamava **CENA IA Novo**. Instale sobre essa edição para atualizar e preservar os dados e as permissões.

O pacote da edição anterior **CENA IA** é uma edição antiga, descontinuada e incompatível para instalação sobre a atual. Não misture os dois.

## Estrutura

- `releases/latest` — APK público mais recente e suas notas.
- `.github/workflows/cena-build-public.yml` — build, verificações, assinatura e publicação automática da release.
- `.github/cena-build-trigger.txt` — gatilho do build; o arquivo registra a versão e a revisão da fonte usada.
- `cloudflare-worker/` — Worker da Cloudflare que acompanha esta distribuição.
- `CHANGELOG.md` — histórico resumido das versões publicadas.
