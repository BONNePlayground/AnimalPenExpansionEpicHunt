package lv.id.bonne.animalpen.expansion.epichunt.client.forge;


import lv.id.bonne.animalpen.expansion.epichunt.EpicHuntExpansion;
import lv.id.bonne.animalpen.expansion.epichunt.client.EpicHuntExpansionClient;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;


@Mod.EventBusSubscriber(modid = EpicHuntExpansion.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class AnimalPenForgeClient
{
    @SubscribeEvent
    public static void init(FMLClientSetupEvent event)
    {
        EpicHuntExpansionClient.init();
    }
}