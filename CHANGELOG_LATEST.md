# Version 1.1

Update to Animal Pens 2.6.0. Requires Animal Pens 2.6.0.

- Every animal shows what it drops when attacked, or that it is protected.
- Interactions are ordered like vanilla animals: feeding, products, attack, ambient sound.
- Each interaction is in its own file (`animal_interactions/<entity>/<interaction>.json`), so datapacks can override a single interaction.
- Mob animations in aviaries and aquariums are registered through the Animal Pen addon API.
- Partridges lay pheasant eggs, like they do in Epic Hunt.
- Owls, geese, ducks, drakes, bullfinches, loons, nightingales, partridges, pigeons, pheasants, quails, white storks, common cranes, great auks and razorbills sit on the aviary floor instead of flying.
- Pheasants, quails, white storks, common cranes, great auks and razorbills can also be kept in an aviary, not only in an animal pen.
- Whales and orcas are moved down by 6/16 of a block and narwhals by 4/16 in the aquarium.
- Added a dev-only `/epichunt_debug build|clear` command that places every Epic Hunt animal in its pen, aquarium or aviary. It is not included in the released jar.
