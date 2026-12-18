//
// Created by BONNe
// Copyright add(NaturalistEntityTypes.2025
//


package lv.id.bonne.animalpen.expansion.epichunt.provider.fabric;


import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.registries.AnimalPenTags;
import net.epichunt.entity.ModEntities;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;


public class ModEntityTypeTagsProvider extends FabricTagProvider.EntityTypeTagProvider
{
    public ModEntityTypeTagsProvider(FabricDataOutput output,
        CompletableFuture<HolderLookup.Provider> completableFuture)
    {
        super(output, completableFuture);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        this.tag(AnimalPenTags.ANIMAL_CAGE_PICKABLE).
            add(ModEntities.DEER_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.DOE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.CARIBOU_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.ROE_DEER_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.YAK_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.HIGHLAND_COW_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.WISENT_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.GOAT_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.MOOSE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.BADGER_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.BOAR_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.LYNX_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.BEAR_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.BEAVER_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.HARE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.DUCK_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.DRAKE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.GOOSE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.PHEASANT_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.QUAIL_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.WHITE_STORK_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.COMMON_CRANE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.OWL_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.GREAT_AUK_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.RAZORBILL_ENTITY.get().builtInRegistryHolder().key());

        this.tag(AnimalPenTags.BIRD_CATCHER_PICKABLE).
            add(ModEntities.DUCK_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.DRAKE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.GOOSE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.EAGLE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.HAWK_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.KESTREL_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.LOON_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.PARTRIDGE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.PIGEON_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.RAVEN_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.OWL_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.NIGHTINGALE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.BULLFINCH_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.PHEASANT_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.QUAIL_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.WHITE_STORK_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.COMMON_CRANE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.GREAT_AUK_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.RAZORBILL_ENTITY.get().builtInRegistryHolder().key());

        this.tag(AnimalPenTags.WATER_MOB_CONTAINER_PICKABLE).
            add(ModEntities.BASS_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.CARP_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.CATFISH_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.EEL_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.HALIBUT_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.HERRING_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.MACKEREL_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.PERCHES_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.PIKEFISH_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.POLLOCK_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.ROACH_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.SARDINE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.STURGEON_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.TROUT_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.ZANDER_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.NARWHAL_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.WHALE_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.ORCA_ENTITY.get().builtInRegistryHolder().key()).
            add(ModEntities.SWORDFISH_ENTITY.get().builtInRegistryHolder().key());
    }
}
