# Imagens da documentacao

Duas origens moram aqui, e vale nao misturar.

## Capturas de crafting — `craft_*.png`

Doze capturas do livro de receitas do jogo, uma por receita: as tres do Nexus,
da torreta e do totem, e as nove dos livros de modulo. Sao **capturas de tela
de verdade**, tiradas jogando, e nao saem de gerador nenhum.

O nome de cada arquivo e `craft_` mais o nome do arquivo de receita
correspondente, de proposito: `craft_turret_module_frost.png` e a foto de
`data/defendtheblock/recipe/turret_module_frost.json`. Receita nova significa
captura nova com o mesmo nome, e da para conferir a lista inteira comparando as
duas pastas.

Elas aparecem nos dois READMEs — [portugues](../../README.md) e
[ingles](../../README.en.md) — e em [docs/CURSEFORGE.md](../CURSEFORGE.md). O
nome e o mesmo nas duas linguas porque imagem nao precisa de traducao.

Se uma receita mudar, tire a captura de novo: o texto em grade que acompanha
cada imagem sai dos JSONs e vai continuar certo sozinho, mas a foto nao.

## Vitrine gerada por script — `blocos_e_itens.png`

Essa **nao e captura de tela**: sao as texturas do mod ampliadas em nearest
neighbor, montadas por `tools/generate_showcase.py`. Nao edite o PNG na mao —
mexa no gerador e rode de novo:

```bash
pip install pillow
python3 tools/generate_textures.py    # se voce mexeu na arte
python3 tools/generate_showcase.py
```

O logo do CurseForge segue a mesma regra e mora em
[docs/curseforge/](../curseforge/), gerado por `tools/generate_logo.py`.
