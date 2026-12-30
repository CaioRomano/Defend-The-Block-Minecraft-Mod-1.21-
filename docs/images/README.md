# Imagens da documentacao

Uma imagem so mora aqui, de proposito: **`blocos_e_itens.png`**, a vitrine dos
blocos e itens que o jogador fabrica. Ela abre a secao de crafting dos dois
READMEs — [portugues](../../README.md) e [ingles](../../README.en.md) — e e a
unica imagem que eles usam.

Ela **nao e captura de tela**: sao as texturas do mod ampliadas em nearest
neighbor, montadas por `tools/generate_showcase.py`. Entao nao edite o PNG na
mao — mexa no gerador e rode de novo:

```bash
pip install pillow
python3 tools/generate_textures.py    # se voce mexeu na arte
python3 tools/generate_showcase.py
```

O nome do arquivo e o mesmo nas duas linguas de proposito: imagem nao precisa de
traducao, e assim uma vitrine serve as duas versoes da documentacao.
