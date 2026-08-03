//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.epichunt.registries;


import lv.id.bonne.animalpen.AnimalPen;
import net.epichunt.EpicHunt;
import net.minecraft.resources.ResourceLocation;


public class ModLootTableRegistry
{
    public static final ResourceLocation DUCK_EGG = ResourceLocation.tryBuild(EpicHunt.MOD_ID, "animal_interactions/bucket/duck_egg");

    public static final ResourceLocation MILK_BUCKET = AnimalPen.resourceOf("animal_interactions/bucket/milk_bucket");

    public static final ResourceLocation GOOSE_EGG = ResourceLocation.tryBuild(EpicHunt.MOD_ID, "animal_interactions/bucket/goose_egg");

    public static final ResourceLocation PHEASANT_EGG = ResourceLocation.tryBuild(EpicHunt.MOD_ID, "animal_interactions/bucket/pheasant_egg");

    public static final ResourceLocation QUAIL_EGG = ResourceLocation.tryBuild(EpicHunt.MOD_ID, "animal_interactions/bucket/quail_egg");
}
