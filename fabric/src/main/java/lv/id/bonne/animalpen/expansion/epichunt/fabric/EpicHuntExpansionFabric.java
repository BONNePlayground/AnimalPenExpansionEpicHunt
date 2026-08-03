package lv.id.bonne.animalpen.expansion.epichunt.fabric;

import lv.id.bonne.animalpen.expansion.epichunt.EpicHuntExpansion;
import net.fabricmc.api.ModInitializer;

public final class EpicHuntExpansionFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        // Run our common setup.
        EpicHuntExpansion.init();
    }
}
