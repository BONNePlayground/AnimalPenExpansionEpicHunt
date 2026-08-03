package lv.id.bonne.animalpen.expansion.epichunt.client.fabric;


import lv.id.bonne.animalpen.expansion.epichunt.client.EpicHuntExpansionClient;
import net.fabricmc.api.ClientModInitializer;

public final class EpicHuntExpansionFabricClient implements ClientModInitializer
{
    @Override
    public void onInitializeClient()
    {
        EpicHuntExpansionClient.init();
    }
}