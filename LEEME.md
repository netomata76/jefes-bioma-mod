# Jefes de Bioma (Forge 1.20.1)

## Compilar (necesitas JDK 17 e internet)
1. Descarga el **MDK** de Forge 1.20.1 en https://files.minecraftforge.net y descomprímelo.
2. Borra su carpeta `src` y copia encima todo el contenido de este zip (reemplaza los archivos).
3. En esa carpeta ejecuta `gradlew build` (Windows) o `./gradlew build` (Mac/Linux). La primera vez tarda.
4. Copia `build/libs/jefesbioma-1.20.1-1.3.0.jar` a `.minecraft/mods`.

Otra opción: sube el contenido a un repositorio de GitHub (incluida la carpeta `.github`) y descarga el jar desde la pestaña Actions.

## Jugar
- Tótem de Invocación: 4 lingotes de oro en cruz y una esmeralda al centro. Úsalo y aparece el jefe del bioma donde estás.
- En creativo hay una pestaña con el tótem y los 64 huevos.
- Con menos de media vida, el jefe usa sus habilidades más seguido.

## Jefes
| Bioma | Jefe | Vida | Daño |
|---|---|---|---|
| plains | Espantapájaros de las Llanuras | 200 | 8 |
| sunflower_plains | Espantapájaros Girasol | 220 | 8 |
| snowy_plains | Espantapájaros Blanco | 240 | 9 |
| ice_spikes | Coloso de Hielo | 320 | 10 |
| desert | Faraón Eterno | 300 | 10 |
| swamp | Araña Madre del Pantano | 240 | 8 |
| mangrove_swamp | Raíz Devoradora | 280 | 9 |
| forest | Guardián del Bosque | 260 | 9 |
| flower_forest | Reina de las Flores | 220 | 8 |
| birch_forest | Espectro de Abedul | 220 | 9 |
| dark_forest | Señor de las Sombras | 340 | 11 |
| old_growth_birch_forest | Anciano Abedul | 300 | 9 |
| old_growth_pine_taiga | Oso Ancestral | 320 | 11 |
| old_growth_spruce_taiga | Titán del Abeto | 340 | 10 |
| taiga | Alfa de la Manada | 240 | 10 |
| snowy_taiga | Lobo Invernal | 260 | 10 |
| savanna | Bestia Solar | 260 | 11 |
| savanna_plateau | Chamán de la Meseta | 260 | 9 |
| windswept_hills | Señor del Vendaval | 280 | 9 |
| windswept_gravelly_hills | Gólem de Grava | 340 | 11 |
| windswept_forest | Espíritu del Ventarrón | 260 | 9 |
| windswept_savanna | Jinete de la Tormenta | 280 | 10 |
| jungle | Serpiente Primordial | 340 | 12 |
| sparse_jungle | Serpiente Jaguar | 240 | 11 |
| bamboo_jungle | Serpiente de Bambú | 280 | 10 |
| badlands | Minotauro de Terracota | 320 | 12 |
| eroded_badlands | Titán Erosionado | 340 | 11 |
| wooded_badlands | Forajido Fantasma | 260 | 10 |
| meadow | Pastor Espantapájaros | 220 | 8 |
| cherry_grove | Samurái del Cerezo | 300 | 12 |
| grove | Bestia de la Arboleda | 320 | 11 |
| snowy_slopes | Señor de la Avalancha | 300 | 10 |
| frozen_peaks | Dragón de Escarcha Caído | 380 | 12 |
| jagged_peaks | Gigante de las Cumbres | 380 | 13 |
| stony_peaks | Rey de Piedra | 360 | 12 |
| river | Serpiente del Río | 220 | 8 |
| frozen_river | Serpiente Congelada | 260 | 9 |
| beach | Capitán Náufrago | 240 | 9 |
| snowy_beach | Bestia Vikinga | 280 | 11 |
| stony_shore | Cangrejo Acorazado | 340 | 10 |
| warm_ocean | Emperatriz Coral | 280 | 9 |
| lukewarm_ocean | Príncipe de las Mareas | 280 | 10 |
| deep_lukewarm_ocean | Leviatán Tibio | 380 | 12 |
| ocean | Kraken de Poseidón | 300 | 10 |
| deep_ocean | Kraken | 420 | 12 |
| cold_ocean | Serpiente de Aguas Frías | 320 | 10 |
| deep_cold_ocean | Guardián Abisal | 400 | 12 |
| frozen_ocean | Rey del Iceberg | 360 | 11 |
| deep_frozen_ocean | Titán Sumergido | 420 | 13 |
| mushroom_fields | Araña del Micelio | 300 | 9 |
| dripstone_caves | Coloso Estalactita | 340 | 11 |
| lush_caves | Dríade Subterránea | 260 | 9 |
| deep_dark | Devorador del Silencio | 600 | 16 |
| nether_wastes | Tirano Infernal | 400 | 13 |
| warped_forest | Oráculo Distorsionado | 360 | 11 |
| crimson_forest | Caudillo Carmesí | 420 | 14 |
| soul_sand_valley | Segador de Almas | 400 | 12 |
| basalt_deltas | Gólem de Magma | 460 | 13 |
| the_end | Dragón Heraldo del Fin | 500 | 14 |
| end_highlands | Arconte del Fin | 440 | 13 |
| end_midlands | Centinela Púrpura | 420 | 12 |
| small_end_islands | Errante de las Islas | 380 | 12 |
| end_barrens | Coleccionista del Yermo | 420 | 13 |
| the_void | Demonio del Vacío | 700 | 18 |

## Armas y mazmorras
- Cada jefe ataca con su propia arma y la suelta al morir.
- Las mazmorras aparecen rara vez en zonas nuevas del mundo. Al acercarte al núcleo salen dos oleadas de secuaces y después el jefe.
- Llave de Mazmorra (lingotes de oro y hierro): úsala en el suelo y levanta una mazmorra al norte. Sustituye los bloques que haya ahí.
- Comando para probar: `/place feature jefesbioma:dungeon`

## Versión 1.2
- Jefes con más vida, armadura y daño; tercera fase por debajo del 25 % de vida.
- Mazmorra de 3 pisos (29x29). Cada piso superado abre la escalera y da cofres; el jefe está arriba.
- Las armas de jefe traen Furia del Bioma III: más daño, golpe en área y algo de curación.
