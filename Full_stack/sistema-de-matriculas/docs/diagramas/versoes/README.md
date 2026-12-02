# Versões anteriores dos modelos

Esta pasta guarda as **versões anteriores** dos diagramas UML do projeto
(casos de uso, classes, arquitetura e sequência), conforme solicitado pelo
professor, que pede todas as versões dos modelos no repositório.

## Como versionar

Sempre que um diagrama for alterado de forma relevante, **antes de sobrescrever**
o arquivo em `docs/diagramas/`, copie a versão atual para cá com um sufixo de
versão e data. Exemplos:

```
classes-v1.puml
classes-v1.png
casos-de-uso-v1.puml
arquitetura-v1.puml
```

Assim, o arquivo em `docs/diagramas/<nome>.puml` é sempre a **versão mais recente**,
e o histórico fica preservado aqui em `versoes/`.

## Versão atual

- `v1` (versão inicial) — fontes em `docs/diagramas/*.puml` e imagens em
  `docs/diagramas/img/`. Como esta é a primeira versão, ainda não há versões
  anteriores arquivadas; os arquivos `*-v1.*` serão adicionados aqui quando a
  próxima revisão for feita.

> O histórico completo também pode ser consultado pelo `git log` dos arquivos
> em `docs/diagramas/`.
