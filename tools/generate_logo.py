#!/usr/bin/env python3
"""Gera o logo 400x400 do projeto no CurseForge a partir da textura do Nexus.

Rode depois de generate_textures.py:  python3 tools/generate_logo.py

O CurseForge exige proporcao 1:1 e recomenda 400x400. O logo aparece pequeno
nas listagens, entao nao leva texto: so o emblema do Nexus, grande, com um halo
que o separa do fundo tanto no tema claro quanto no escuro do site.

Por que o emblema e nao o bloco inteiro: a textura tem um bevel de luz so em
cima e a esquerda, convencao de pixel art que funciona no jogo e em 16px, mas
que ampliada 24x vira um "L" torto e parece defeito. O recorte interno
(x/y 2..13) e exatamente simetrico em torno do centro, entao e ele que sobe,
com a moldura refeita aqui como cantoneiras.

Saida em docs/curseforge/logo.png.
"""

import os
from PIL import Image

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
TEX = os.path.join(ROOT, "common", "src", "main", "resources", "assets",
                   "defendtheblock", "textures")
OUT = os.path.join(ROOT, "docs", "curseforge")

SIZE = 400
CROP = (2, 2, 14, 14)    # recorte simetrico: tira o bevel, mantem o emblema
SCALE = 24               # 12 * 24 = 288, multiplo inteiro: pixel art nao borra
EMBLEM = (CROP[2] - CROP[0]) * SCALE
MARGIN = (SIZE - EMBLEM) // 2

# A familia ciano e o emblema; todo o resto da textura e fundo do bloco e sai,
# para o halo aparecer por tras em vez de um quadrado chapado.
KEEP = {(0x0b, 0x7f, 0x8c), (0x16, 0xc8, 0xd2), (0x7e, 0xf4, 0xf7), (0xda, 0xff, 0xff)}

BG_EDGE = (11, 8, 20)    # mesmo roxo quase preto da moldura do icone do mod
BG_CENTER = (34, 28, 52)
GLOW = (22, 200, 210)    # ciano de destaque, o mesmo das vitrines
BRACKET = (90, 78, 128)

GLOW_RADIUS = 236.0
GLOW_STRENGTH = 0.42
BRACKET_LEN = 52
BRACKET_THICK = 5
BRACKET_INSET = 20


def lerp(a, b, t):
    return int(round(a + (b - a) * t))


def background():
    """Fundo com queda radial do centro para a borda, mais o halo ciano."""
    img = Image.new("RGBA", (SIZE, SIZE), (0, 0, 0, 255))
    px = img.load()
    half = SIZE / 2.0
    max_d = (half ** 2 + half ** 2) ** 0.5   # centro ate o canto, para normalizar
    for y in range(SIZE):
        dy = y + 0.5 - half
        for x in range(SIZE):
            dx = x + 0.5 - half
            d = (dx * dx + dy * dy) ** 0.5
            t = min(1.0, d / max_d)
            r = lerp(BG_CENTER[0], BG_EDGE[0], t)
            g = lerp(BG_CENTER[1], BG_EDGE[1], t)
            b = lerp(BG_CENTER[2], BG_EDGE[2], t)
            if d < GLOW_RADIUS:
                k = (1.0 - d / GLOW_RADIUS) ** 2 * GLOW_STRENGTH
                r = min(255, r + int(GLOW[0] * k))
                g = min(255, g + int(GLOW[1] * k))
                b = min(255, b + int(GLOW[2] * k))
            px[x, y] = (r, g, b, 255)
    return img


def brackets(img):
    """Cantoneiras nos quatro cantos: a moldura do bloco, refeita simetrica."""
    px = img.load()
    i = BRACKET_INSET
    far = SIZE - 1 - i
    for step in range(BRACKET_LEN):
        for t in range(BRACKET_THICK):
            for cx, cy in ((i + step, i + t), (i + t, i + step),
                           (far - step, i + t), (far - t, i + step),
                           (i + step, far - t), (i + t, far - step),
                           (far - step, far - t), (far - t, far - step)):
                px[cx, cy] = BRACKET + (255,)
    return img


def emblem():
    """Recorte central da textura, so a familia ciano, ampliado sem borrar."""
    face = Image.open(os.path.join(TEX, "block", "nexus_block.png")).convert("RGBA")
    assert face.size == (16, 16), "a textura do Nexus mudou de tamanho: %r" % (face.size,)
    img = face.crop(CROP)
    px = img.load()
    kept = 0
    for y in range(img.height):
        for x in range(img.width):
            if px[x, y][:3] in KEEP:
                kept += 1
            else:
                px[x, y] = (0, 0, 0, 0)
    assert kept, "nenhum pixel do emblema sobreviveu: a paleta do Nexus mudou"
    return img.resize((EMBLEM, EMBLEM), Image.NEAREST)


def main():
    canvas = background()
    brackets(canvas)
    canvas.alpha_composite(emblem(), (MARGIN, MARGIN))

    os.makedirs(OUT, exist_ok=True)
    path = os.path.join(OUT, "logo.png")
    canvas.convert("RGB").save(path)
    print("->", os.path.relpath(path, ROOT), "%dx%d" % canvas.size)


if __name__ == "__main__":
    main()
