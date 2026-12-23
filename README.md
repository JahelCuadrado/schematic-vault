# Schematic Vault

<img src="https://cdn.modrinth.com/data/cached_images/15ac844c4f8e061a97f8a44bf313552a886f02af.png" alt="Vanilla Friendly: no new blocks or items, same vanilla mechanics, just visuals and quality of life" width="720">

<img src="https://raw.githubusercontent.com/JahelCuadrado/schematic-vault/main/docs/media/browse-search.gif" alt="Browse thousands of community designs and search as you type" width="100%">

**Browse thousands of community designs and search as you type**

<br>

<img src="https://raw.githubusercontent.com/JahelCuadrado/schematic-vault/main/docs/media/preview-3d.gif" alt="Look at any design in 3D before you download it" width="100%">

**Look at any design in 3D before you download it**

<br>

<img src="https://raw.githubusercontent.com/JahelCuadrado/schematic-vault/main/docs/media/layers.gif" alt="Look inside it, layer by layer" width="100%">

**Look inside it, layer by layer**

<br>

<img src="https://raw.githubusercontent.com/JahelCuadrado/schematic-vault/main/docs/media/block-editor.gif" alt="Swap any block for another and download your own version" width="100%">

**Swap any block for another and download your own version**

<br>

<img src="https://raw.githubusercontent.com/JahelCuadrado/schematic-vault/main/docs/media/litematica.gif" alt="Place it straight away with Litematica" width="100%">

**Place it straight away with Litematica**

<br>

Thousands of community designs (farms, storage systems, autocrafters, builds) browsable right in
game, and one click to save any of them into your schematics folder, ready to load in Litematica.

No more hunting through Discord archives and download pages: search by name, author or tag, pick
a category such as Farms › Mob farms › Iron, look at it in 3D, and download.

▶ [Watch the full demo video (1:45)](https://github.com/JahelCuadrado/schematic-vault/blob/main/docs/media/demo.mp4)

## Features
- **Open it with a key:** bind "Open Schematic Vault" in Controls (no key by default).
- **The whole catalog, instantly:** the catalog is kept on your computer, so the vault opens
  straight away and only checks for new designs; it still works offline with the last catalog.
- **Search as you type:** by title, author or tag, accents ignored.
- **Categories:** farms, technical, builds, games and more, with their subcategories, in your
  language.
- **Details:** authors, size, block count, Minecraft version, license and a link to the original
  page.
- **3D preview:** look at any design in 3D with your own textures before downloading it: drag to
  turn it, right-drag to move it, scroll to zoom. Chests, signs, banners and water show as in game.
- **Layers:** in the full-screen preview, two handles show any range of layers, so you can look
  inside each floor; the materials list follows.
- **Block editor:** see every block the design uses with its count, swap any of them for another
  (oak for spruce, stairs keep their orientation) on all layers or only the ones shown, and download
  the edited copy.
- **Download:** saved into `schematics/Schematic Vault/`, where Litematica finds it by itself
  (.litematic, .schem, .schematic and .nbt). Every file is checked before it is saved.
- **Straight into Litematica:** "Load in Litematica" and "Place here" (the hologram appears where
  you stand). Litematica's menu gets a "Community schematics" button, and its schematic browser
  shows the selected file turning in 3D.
- **Lightweight:** does nothing while closed.
- **Languages:** English, Español (España), Español (México), Português (Brasil), Português (Portugal),
  Français, Deutsch, Italiano, Nederlands, Polski, Türkçe, Русский, Українська, 简体中文, 繁體中文,
  日本語 and 한국어.

## Good to know
- **Beta:** please report anything odd on GitHub.
- **Online catalog:** the list of designs and their files come from a public catalog hosted on
  Cloudflare. The mod only downloads from it; it sends nothing about you or your worlds.
- **The designs belong to their authors:** each one shows its license and a link to its original page.

## Requirements
Minecraft 26.3 or 26.4 · Fabric Loader 0.19.5+ (0.20.1+ on 26.4) · Fabric API · Java 25. Litematica (or any mod that reads
schematics) to place the designs. Mod Menu optional (settings screen).

## Settings

The gear at the end of the vault's top bar (or "Configure" in Mod Menu, if installed) opens the
settings: the catalog's address, the download folder inside `schematics/`, the 3D preview limit
(designs with more blocks, 500,000 by default, show the 3D preview only when you ask for it) and
the key that opens the vault. They are saved in `config/schematicvault.json`.

## Development

Requires JDK 25. `./gradlew runClient` · `./gradlew build` (compile, format check, JUnit) ·
`./gradlew spotlessApply`.

## License

MIT. The designs belong to their authors; each shows its license.

---

<a href="https://ko-fi.com/jahelcuadrado"><img src="https://raw.githubusercontent.com/JahelCuadrado/schematic-vault/main/docs/media/link-ko-fi.png" alt="Support me on Ko-fi" width="172"></a>
<a href="https://github.com/JahelCuadrado"><img src="https://raw.githubusercontent.com/JahelCuadrado/schematic-vault/main/docs/media/link-github.png" alt="GitHub" width="172"></a>
<a href="https://github.com/JahelCuadrado/schematic-vault/issues"><img src="https://raw.githubusercontent.com/JahelCuadrado/schematic-vault/main/docs/media/link-report-bug.png" alt="Report a bug" width="172"></a>
<a href="https://modrinth.com/user/Einstein"><img src="https://raw.githubusercontent.com/JahelCuadrado/schematic-vault/main/docs/media/link-more-mods.png" alt="More mods" width="172"></a>

## More mods by JahelCuadrado

| | |
|:-:|:--|
| <a href="https://modrinth.com/mod/ghast-glide"><img src="https://cdn.modrinth.com/data/vWgmebD2/7a9070ab014571a430a2fabcb903c11bb52b78e5.png" alt="Ghast Glide" width="64"></a> | **[Ghast Glide](https://modrinth.com/mod/ghast-glide)**<br>The Happy Ghast as it always should have been: smooth creative-style flight, even through blocks while you build. |
| <a href="https://modrinth.com/mod/shulker-toolkit"><img src="https://cdn.modrinth.com/data/Ee5CCEtH/b5e8c628a39484c37c658477d9d620ee83be5187.png" alt="Shulker Toolkit" width="64"></a> | **[Shulker Toolkit](https://modrinth.com/mod/shulker-toolkit)**<br>Live out of shulker boxes: see inside them, move items in and out, craft and refill without placing them. |
| <a href="https://modrinth.com/mod/handy-tables"><img src="https://cdn.modrinth.com/data/LMvcJYaa/b3a928a44dac22e5bc84b559b0ae18cf77edb860.png" alt="Handy Tables" width="64"></a> | **[Handy Tables](https://modrinth.com/mod/handy-tables)**<br>Open your crafting table, stonecutter, loom, anvil and more straight from your inventory. |
