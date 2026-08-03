package lv.id.bonne.animalpen.expansion.epichunt.provider.fabric;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import lv.id.bonne.animalpen.AnimalPen;
import lv.id.bonne.animalpen.data.provider.AnimalInteractionProvider;
import lv.id.bonne.animalpen.expansion.epichunt.registries.ModLootTableRegistry;
import lv.id.bonne.animalpen.interaction.cooldown.CooldownEntry;
import lv.id.bonne.animalpen.interaction.ingredient.ConsumerEntry;
import lv.id.bonne.animalpen.interaction.ingredient.CustomIngredient;
import lv.id.bonne.animalpen.interaction.loot.LootEntry;
import lv.id.bonne.animalpen.interaction.model.AnimalInteractionBuilder;
import lv.id.bonne.animalpen.interaction.textentry.TextEntry;
import net.epichunt.EpicHunt;
import net.epichunt.entity.ModEntities;
import net.epichunt.item.ModItem;
import net.epichunt.sound.Sounds;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;


/**
 * Animal Interaction Data Provider.
 */
public class ModAnimalInteractionProvider extends AnimalInteractionProvider
{
    public ModAnimalInteractionProvider(PackOutput generator,
        CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(generator, lookupProvider);
        this.registry = lookupProvider;
    }


    @Override
    public CompletableFuture<?> generateData(CachedOutput cache)
    {
        return this.registry.thenCompose(provider ->
        {
            List<CompletableFuture<?>> futureList = new ArrayList<>();

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.DEER_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.DEER_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.DOE_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.DEER_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.CARIBOU_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.DEER_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.ROE_DEER_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.DEER_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.YAK_ENTITY.get(),
                Stream.concat(
                    this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                        Stream.of(AnimalInteractionBuilder.create("milk").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ModLootTableRegistry.MILK_BUCKET)).
                            consume(new ConsumerEntry.Replace()).sound(SoundEvents.COW_MILK.getLocation()).
                            redstoneBit(2).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(Items.MILK_BUCKET))).
                            textLines(TextEntry.cooldown("display.animal_pen.milk_cooldown",
                                CustomIngredient.of(Items.MILK_BUCKET))).build(),
                    this.generateAmbientSound(Sounds.YAK_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.HIGHLAND_COW_ENTITY.get(),
                Stream.concat(
                    this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("milk").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ModLootTableRegistry.MILK_BUCKET)).
                            consume(new ConsumerEntry.Replace()).sound(SoundEvents.COW_MILK.getLocation()).
                            redstoneBit(2).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(Items.MILK_BUCKET))).
                            textLines(TextEntry.cooldown("display.animal_pen.milk_cooldown",
                                CustomIngredient.of(Items.MILK_BUCKET))).build(),
                        this.generateAmbientSound(SoundEvents.COW_AMBIENT))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.WISENT_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.WISENT_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.GOAT_ENTITY.get(),
                Stream.concat(
                    this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(AnimalInteractionBuilder.create("milk").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ModLootTableRegistry.MILK_BUCKET)).
                            consume(new ConsumerEntry.Replace()).sound(SoundEvents.COW_MILK.getLocation()).
                            redstoneBit(2).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(Items.MILK_BUCKET))).
                            textLines(TextEntry.cooldown("display.animal_pen.milk_cooldown",
                                CustomIngredient.of(Items.MILK_BUCKET))).build(),
                        this.generateAmbientSound(SoundEvents.GOAT_AMBIENT))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.MOOSE_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.MOOSE_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.BADGER_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.BADGER_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.BOAR_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.BOAR_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.LYNX_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.COD, Items.SALMON)).stream(),
                    Stream.of(this.generateAmbientSound(SoundEvents.OCELOT_AMBIENT))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.BEAR_ENTITY.get(),
                List.of(this.generateAmbientSound(SoundEvents.POLAR_BEAR_AMBIENT)),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.BEAVER_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.BEAVER_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.HARE_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.CARROT, Items.GOLDEN_CARROT, Items.DANDELION)).stream(),
                    Stream.of(this.generateAmbientSound(SoundEvents.RABBIT_AMBIENT))).toList(),
                EpicHunt.MOD_ID));

            // Flying

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.DUCK_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(
                        AnimalInteractionBuilder.create("eggs").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ModLootTableRegistry.DUCK_EGG, 320, true)).
                            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
                            sound(SoundEvents.CHICKEN_EGG.getLocation()).
                            redstoneBit(2).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(ModItem.DUCK_EGG.get()))).
                            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                                CustomIngredient.of(ModItem.DUCK_EGG.get()))).build(),
                        this.generateAmbientSound(Sounds.DUCK_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.DRAKE_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.DUCK_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.GOOSE_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(
                        AnimalInteractionBuilder.create("eggs").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ModLootTableRegistry.GOOSE_EGG, 320, true)).
                            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
                            sound(SoundEvents.CHICKEN_EGG.getLocation()).
                            redstoneBit(2).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(ModItem.GOOSE_EGG.get()))).
                            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                                CustomIngredient.of(ModItem.GOOSE_EGG.get()))).build(),
                        this.generateAmbientSound(Sounds.GOOSE_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.PHEASANT_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(
                        AnimalInteractionBuilder.create("eggs").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ModLootTableRegistry.PHEASANT_EGG, 320, true)).
                            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
                            sound(SoundEvents.CHICKEN_EGG.getLocation()).
                            redstoneBit(2).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(ModItem.PHEASANT_EGG.get()))).
                            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                                CustomIngredient.of(ModItem.PHEASANT_EGG.get()))).build(),
                        this.generateAmbientSound(Sounds.PHEASANT_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.QUAIL_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(
                        AnimalInteractionBuilder.create("eggs").
                            ingredient(CustomIngredient.of(Items.BUCKET)).
                            lootEntry(LootEntry.of(ModLootTableRegistry.QUAIL_EGG, 320, true)).
                            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
                            sound(SoundEvents.CHICKEN_EGG.getLocation()).
                            redstoneBit(2).
                            textLines(TextEntry.ready("display.animal_pen.full_ready",
                                CustomIngredient.of(ModItem.QUAIL_EGG.get()))).
                            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown",
                                CustomIngredient.of(ModItem.QUAIL_EGG.get()))).build(),
                        this.generateAmbientSound(Sounds.QUAIL_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.WHITE_STORK_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.STORK_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.COMMON_CRANE_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.CRANE_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.OWL_ENTITY.get(),
                List.of(this.generateAmbientSound(Sounds.OWL_AMBIENT.get())),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.GREAT_AUK_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.RAZORBILL_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.RAZORBILL_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.RAZORBILL_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.EAGLE_ENTITY.get(),
                List.of(this.generateAmbientSound(Sounds.EAGLE_AMBIENT.get())),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.HAWK_ENTITY.get(),
                List.of(this.generateAmbientSound(Sounds.HAWK_AMBIENT.get())),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.KESTREL_ENTITY.get(),
                List.of(this.generateAmbientSound(Sounds.KESTREL_AMBIENT.get())),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.LOON_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.LOON_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.PARTRIDGE_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.PARTRIDGE_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.PIGEON_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.PIGEON_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.RAVEN_ENTITY.get(),
                List.of(this.generateAmbientSound(Sounds.RAVEN_AMBIENT.get())),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.NIGHTINGALE_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.NIGHTINGALE_AMBIENT1.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.BULLFINCH_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.BULLFINCH_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            // Aquatic Mobs

            futureList.add(this.generateFish(cache,
                ModEntities.BASS_ENTITY.get(),
                ModItem.BASS_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateFish(cache,
                ModEntities.CARP_ENTITY.get(),
                ModItem.CARP_BUCKET.get(),
                Items.WHEAT_SEEDS));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.CATFISH_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.KELP, Items.SEAGRASS)).stream(),
                    Stream.of(this.generateAmbientSound(SoundEvents.COD_AMBIENT))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.EEL_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.WHEAT_SEEDS)).stream(),
                    Stream.of(this.generateAmbientSound(SoundEvents.COD_AMBIENT))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateFish(cache,
                ModEntities.HALIBUT_ENTITY.get(),
                ModItem.HALIBUT_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateFish(cache,
                ModEntities.HERRING_ENTITY.get(),
                ModItem.HERRING_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateFish(cache,
                ModEntities.MACKEREL_ENTITY.get(),
                ModItem.MACKEREL_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateFish(cache,
                ModEntities.PERCHES_ENTITY.get(),
                ModItem.PERCHES_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateFish(cache,
                ModEntities.PIKEFISH_ENTITY.get(),
                ModItem.PIKEFISH_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateFish(cache,
                ModEntities.POLLOCK_ENTITY.get(),
                ModItem.POLLOCK_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateFish(cache,
                ModEntities.ROACH_ENTITY.get(),
                ModItem.ROACH_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateFish(cache,
                ModEntities.SARDINE_ENTITY.get(),
                ModItem.SARDINE_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.STURGEON_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(Items.KELP, Items.SEAGRASS)).stream(),
                    Stream.of(this.generateAmbientSound(SoundEvents.COD_AMBIENT))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateFish(cache,
                ModEntities.TROUT_ENTITY.get(),
                ModItem.TROUT_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));

            futureList.add(this.generateFish(cache,
                ModEntities.ZANDER_ENTITY.get(),
                ModItem.ZANDER_BUCKET.get(),
                Items.KELP, Items.SEAGRASS));


            futureList.add(this.generateWithInteractions(cache,
                ModEntities.NARWHAL_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FISHES)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.NARWHAL_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.WHALE_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FISHES)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.WHALE_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.ORCA_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FISHES)).stream(),
                    Stream.of(this.generateAmbientSound(Sounds.ORCA_AMBIENT.get()))).toList(),
                EpicHunt.MOD_ID));

            futureList.add(this.generateWithInteractions(cache,
                ModEntities.SWORDFISH_ENTITY.get(),
                Stream.concat(this.generateFood(CustomIngredient.of(ItemTags.FISHES)).stream(),
                    Stream.of(this.generateAmbientSound(SoundEvents.DOLPHIN_AMBIENT))).toList(),
                EpicHunt.MOD_ID));

            return CompletableFuture.allOf(futureList.toArray(CompletableFuture[]::new));
        });
    }


    private CompletableFuture<?> generateFish(CachedOutput cache,
        EntityType<?> entityType,
        Item bucket,
        Item... food)
    {
        return this.generateWithInteractions(cache,
            entityType,
            Stream.concat(this.generateFood(CustomIngredient.of(food)).stream(),
                Stream.of(this.generateBucketable(Items.WATER_BUCKET, bucket, 2),
                    this.generateAmbientSound(SoundEvents.COD_AMBIENT))).toList(),
            EpicHunt.MOD_ID);
    }



    private final CompletableFuture<HolderLookup.Provider> registry;
}