package lv.id.bonne.animalpen.expansion.epichunt.forge;

import lv.id.bonne.animalpen.expansion.epichunt.EpicHuntExpansion;
import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(EpicHuntExpansion.MOD_ID)
public final class EpicHuntExpansionForge
{
    public EpicHuntExpansionForge() {
        // Submit our event bus to let Architectury API register our content on the right time.
        EventBuses.registerModEventBus(EpicHuntExpansion.MOD_ID, FMLJavaModLoadingContext.get().getModEventBus());

        // Run our common setup.
        EpicHuntExpansion.init();
    }
}
