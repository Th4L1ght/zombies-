# Dungeons Drowned (Fabric, Minecraft 26.3)

| Mob | Vita | Equipaggiamento |
|---|---|---|
| Dark Drowned | 26 | come il drowned normale |
| Pale Drowned | 30 | sempre tridente con Affilatezza I |

## Compilare
- **Sul PC:** installa JDK 25 e Gradle 9.6.0, poi in questa cartella lancia `gradle build`.
- **Senza installare nulla:** carica il contenuto di questa cartella (compresa `.github`) in un repository GitHub,
  apri Actions > build e scarica l'artefatto `mod`.

Il file da usare è `build/libs/dungeons-drowned-1.1.1.jar`. Mettilo in `mods` insieme a Fabric API
(0.161.0+26.3 o successiva per 26.3), con Fabric Loader 0.19.5+.

## Prova
`/summon dungeonsdrowned:dark_drowned` e `/summon dungeonsdrowned:pale_drowned`, oppure le uova nella scheda creativa.

## Note
- Stessi biomi, pesi e condizioni del drowned vanilla: nei fiumi ne vedrai molti.
- Solo adulti. Non compaiono nelle rovine oceaniche.
- Le texture provengono da Planet Minecraft: prima di pubblicare la mod chiedi il permesso agli autori.

## Zombie di Minecraft Earth
- **Bouldering Zombie:** zombie che si arrampica se il bersaglio è più in alto. Due braccia grosse.
- **Lobber Zombie:** lancia carne marcia (1 cuore, ogni 3 s, da 4 a 16 blocchi). Braccio destro grosso.

20 di vita, stesso bottino dello zombie, solo adulti e senza armatura. Compaiono dove compare lo zombie (peso 20).

`/summon dungeonsdrowned:bouldering_zombie` e `/summon dungeonsdrowned:lobber_zombie`
