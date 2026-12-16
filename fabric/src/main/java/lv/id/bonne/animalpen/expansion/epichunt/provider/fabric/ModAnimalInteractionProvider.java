package lv.id.bonne.animalpen.expansion.epichunt.provider.fabric;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.data.provider.AnimalInteractionProvider;
import lv.id.bonne.animalpen.expansion.epichunt.registries.ModLootTableRegistry;
import lv.id.bonne.animalpen.interaction.cooldown.CooldownEntry;
import lv.id.bonne.animalpen.interaction.ingredient.ConsumerEntry;
import lv.id.bonne.animalpen.interaction.ingredient.CustomIngredient;
import lv.id.bonne.animalpen.interaction.loot.LootEntry;
import lv.id.bonne.animalpen.interaction.model.AnimalInteraction;
import lv.id.bonne.animalpen.interaction.model.AnimalInteractionBuilder;
import lv.id.bonne.animalpen.interaction.textentry.TextEntry;
import net.epichunt.EpicHunt;
import net.epichunt.entity.ModEntities;
import net.epichunt.item.ModItem;
import net.epichunt.sound.Sounds;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;


/**
 * Animal Interaction Data Provider. Each interaction is written into its own
 * {@code animal_interactions/<entity>/<interaction>.json} file, so datapacks can override a single interaction.
 * <p>
 * Attack drops list the items of Epic Hunt's own entity loot tables ({@code epichunt:entities/<entity>}).
 */
public class ModAnimalInteractionProvider extends AnimalInteractionProvider
{
    public ModAnimalInteractionProvider(PackOutput generator,
        CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(generator, lookupProvider);
    }


    @Override
    public CompletableFuture<?> generateData(CachedOutput cache)
    {
        return this.registries.thenCompose(provider ->
        {
            List<CompletableFuture<?>> futureList = new ArrayList<>();

            this.generateEpicHunt((entityType, interactionName, interactions) ->
                futureList.add(this.generateInteractionsPerInteractionName(cache,
                    entityType,
                    interactionName,
                    interactions,
                    EpicHunt.MOD_ID)));

            return CompletableFuture.allOf(futureList.toArray(CompletableFuture[]::new));
        });
    }


    /**
     * Generates interactions for all Epic Hunt animals.
     */
    private void generateEpicHunt(InteractionWriter writer)
    {
        CustomIngredient wheat = CustomIngredient.of(Items.WHEAT);
        CustomIngredient seeds = CustomIngredient.of(Items.WHEAT_SEEDS);
        CustomIngredient fishes = CustomIngredient.of(ItemTags.FISHES);

        CustomIngredient venison = drops("minecraft:leather", "epichunt:raw_venison");
        CustomIngredient bird = drops("minecraft:feather", "epichunt:raw_bird");

        EntityType<?> entity;

        // Land animals

        entity = ModEntities.DEER_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:leather", "epichunt:raw_venison", "epichunt:medium_antlers"));
        this.ambient(writer, entity, Sounds.DEER_AMBIENT.get());

        entity = ModEntities.DOE_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, venison);
        this.ambient(writer, entity, Sounds.DEER_AMBIENT.get());

        entity = ModEntities.CARIBOU_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:leather", "epichunt:raw_venison", "epichunt:large_antlers"));
        this.ambient(writer, entity, Sounds.DEER_AMBIENT.get());

        entity = ModEntities.ROE_DEER_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:leather", "epichunt:raw_venison", "epichunt:small_antlers"));
        this.ambient(writer, entity, Sounds.DEER_AMBIENT.get());

        entity = ModEntities.YAK_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.milk(writer, entity);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:leather", "minecraft:beef", "minecraft:brown_wool", "epichunt:horn"));
        this.ambient(writer, entity, Sounds.YAK_AMBIENT.get());

        entity = ModEntities.HIGHLAND_COW_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.milk(writer, entity);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:leather", "minecraft:beef", "minecraft:brown_wool"));
        this.ambient(writer, entity, SoundEvents.COW_AMBIENT);

        entity = ModEntities.WISENT_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:leather", "minecraft:beef", "minecraft:brown_wool", "epichunt:horn"));
        this.ambient(writer, entity, Sounds.WISENT_AMBIENT.get());

        entity = ModEntities.GOAT_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.milk(writer, entity);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:white_wool", "minecraft:mutton"));
        this.ambient(writer, entity, SoundEvents.GOAT_AMBIENT);

        entity = ModEntities.MOOSE_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, venison);
        this.ambient(writer, entity, Sounds.MOOSE_AMBIENT.get());

        entity = ModEntities.BADGER_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:leather", "epichunt:raw_badger"));
        this.ambient(writer, entity, Sounds.BADGER_AMBIENT.get());

        entity = ModEntities.BOAR_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:leather", "minecraft:porkchop", "epichunt:tusk"));
        this.ambient(writer, entity, Sounds.BOAR_AMBIENT.get());

        // Epic Hunt has no loot table for lynxes: they drop only experience.
        entity = ModEntities.LYNX_ENTITY.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.COD, Items.SALMON));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, SoundEvents.OCELOT_AMBIENT);

        entity = ModEntities.BEAR_ENTITY.get();
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:leather", "epichunt:raw_bear", "epichunt:claw"));
        this.ambient(writer, entity, SoundEvents.POLAR_BEAR_AMBIENT);

        entity = ModEntities.BEAVER_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:brown_wool", "epichunt:raw_beaver"));
        this.ambient(writer, entity, Sounds.BEAVER_AMBIENT.get());

        entity = ModEntities.HARE_ENTITY.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.CARROT, Items.GOLDEN_CARROT, Items.DANDELION));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops("minecraft:rabbit_hide", "minecraft:rabbit", "minecraft:rabbit_foot"));
        this.ambient(writer, entity, SoundEvents.RABBIT_AMBIENT);

        // Birds that fit in an animal cage

        entity = ModEntities.DUCK_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.eggs(writer, entity, ModLootTableRegistry.DUCK_EGG, ModItem.DUCK_EGG.get());
        this.attack(writer, entity, PEN_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.DUCK_AMBIENT.get());

        entity = ModEntities.DRAKE_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.DUCK_AMBIENT.get());

        entity = ModEntities.GOOSE_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.eggs(writer, entity, ModLootTableRegistry.GOOSE_EGG, ModItem.GOOSE_EGG.get());
        this.attack(writer, entity, PEN_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.GOOSE_AMBIENT.get());

        entity = ModEntities.PHEASANT_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.eggs(writer, entity, ModLootTableRegistry.PHEASANT_EGG, ModItem.PHEASANT_EGG.get());
        this.attack(writer, entity, PEN_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.PHEASANT_AMBIENT.get());

        entity = ModEntities.QUAIL_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.eggs(writer, entity, ModLootTableRegistry.QUAIL_EGG, ModItem.QUAIL_EGG.get());
        this.attack(writer, entity, PEN_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.QUAIL_AMBIENT.get());

        entity = ModEntities.WHITE_STORK_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.STORK_AMBIENT.get());

        // Epic Hunt names the crane loot table `entities/crane`, but the mob is `common_crane`,
        // so the loot table is never used and cranes drop only experience.
        entity = ModEntities.COMMON_CRANE_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);
        this.ambient(writer, entity, Sounds.CRANE_AMBIENT.get());

        entity = ModEntities.OWL_ENTITY.get();
        this.attack(writer, entity, PEN_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.OWL_AMBIENT.get());

        entity = ModEntities.GREAT_AUK_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.RAZORBILL_AMBIENT.get());

        entity = ModEntities.RAZORBILL_ENTITY.get();
        this.feeding(writer, entity, wheat);
        this.attack(writer, entity, PEN_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.RAZORBILL_AMBIENT.get());

        // Birds that fit only in a bird catcher

        entity = ModEntities.EAGLE_ENTITY.get();
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.EAGLE_AMBIENT.get());

        entity = ModEntities.HAWK_ENTITY.get();
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.HAWK_AMBIENT.get());

        entity = ModEntities.KESTREL_ENTITY.get();
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.KESTREL_AMBIENT.get());

        entity = ModEntities.LOON_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.LOON_AMBIENT.get());

        // Epic Hunt partridges lay pheasant eggs.
        entity = ModEntities.PARTRIDGE_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.eggs(writer, entity, ModLootTableRegistry.PHEASANT_EGG, ModItem.PHEASANT_EGG.get());
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.PARTRIDGE_AMBIENT.get());

        entity = ModEntities.PIGEON_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.PIGEON_AMBIENT.get());

        entity = ModEntities.RAVEN_ENTITY.get();
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.RAVEN_AMBIENT.get());

        entity = ModEntities.NIGHTINGALE_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.NIGHTINGALE_AMBIENT1.get());

        entity = ModEntities.BULLFINCH_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, bird);
        this.ambient(writer, entity, Sounds.BULLFINCH_AMBIENT.get());

        // Water animals

        this.fish(writer, ModEntities.BASS_ENTITY.get(), ModItem.BASS_BUCKET.get(), "epichunt:raw_bass", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.CARP_ENTITY.get(), ModItem.CARP_BUCKET.get(), "epichunt:raw_carp", Items.WHEAT_SEEDS);
        this.fish(writer, ModEntities.HALIBUT_ENTITY.get(), ModItem.HALIBUT_BUCKET.get(), "epichunt:raw_halibut", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.HERRING_ENTITY.get(), ModItem.HERRING_BUCKET.get(), "epichunt:raw_herring", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.MACKEREL_ENTITY.get(), ModItem.MACKEREL_BUCKET.get(), "epichunt:raw_mackerel", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.PERCHES_ENTITY.get(), ModItem.PERCHES_BUCKET.get(), "epichunt:raw_perches", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.PIKEFISH_ENTITY.get(), ModItem.PIKEFISH_BUCKET.get(), "epichunt:raw_pikefish", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.POLLOCK_ENTITY.get(), ModItem.POLLOCK_BUCKET.get(), "epichunt:raw_pollock", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.ROACH_ENTITY.get(), ModItem.ROACH_BUCKET.get(), "epichunt:raw_roach", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.SARDINE_ENTITY.get(), ModItem.SARDINE_BUCKET.get(), "epichunt:raw_sardine", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.TROUT_ENTITY.get(), ModItem.TROUT_BUCKET.get(), "epichunt:raw_trout", Items.KELP, Items.SEAGRASS);
        this.fish(writer, ModEntities.ZANDER_ENTITY.get(), ModItem.ZANDER_BUCKET.get(), "epichunt:raw_zander", Items.KELP, Items.SEAGRASS);

        entity = ModEntities.CATFISH_ENTITY.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.KELP, Items.SEAGRASS));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, drops("epichunt:raw_catfish"));
        this.ambient(writer, entity, SoundEvents.COD_AMBIENT);

        entity = ModEntities.EEL_ENTITY.get();
        this.feeding(writer, entity, seeds);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, drops("epichunt:raw_eel", "minecraft:bone_meal"));
        this.ambient(writer, entity, SoundEvents.COD_AMBIENT);

        entity = ModEntities.STURGEON_ENTITY.get();
        this.feeding(writer, entity, CustomIngredient.of(Items.KELP, Items.SEAGRASS));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, drops("epichunt:raw_sturgeon"));
        this.ambient(writer, entity, SoundEvents.COD_AMBIENT);

        entity = ModEntities.NARWHAL_ENTITY.get();
        this.feeding(writer, entity, fishes);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, drops("epichunt:raw_whale", "epichunt:blubber"));
        this.ambient(writer, entity, Sounds.NARWHAL_AMBIENT.get());

        entity = ModEntities.WHALE_ENTITY.get();
        this.feeding(writer, entity, fishes);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, drops("epichunt:raw_whale", "epichunt:blubber"));
        this.ambient(writer, entity, Sounds.WHALE_AMBIENT.get());

        entity = ModEntities.ORCA_ENTITY.get();
        this.feeding(writer, entity, fishes);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, drops("epichunt:raw_whale", "epichunt:blubber"));
        this.ambient(writer, entity, Sounds.ORCA_AMBIENT.get());

        entity = ModEntities.SWORDFISH_ENTITY.get();
        this.feeding(writer, entity, fishes);
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, drops("epichunt:raw_swordfish"));
        this.ambient(writer, entity, SoundEvents.DOLPHIN_AMBIENT);
    }


// ---------------------------------------------------------------------
// Section: Interactions
// ---------------------------------------------------------------------


    /**
     * Bucketable fish: feeding, bucket pickup, attack and ambient sound.
     */
    private void fish(InteractionWriter writer, EntityType<?> entity, Item bucket, String rawFish, Item... food)
    {
        this.feeding(writer, entity, CustomIngredient.of(food));
        writer.write(entity, "bucket", List.of(this.generateBucketable(Items.WATER_BUCKET, bucket, 2)));
        this.attack(writer, entity, AQUARIUM_ATTACK_TOOLS, drops(rawFish, "minecraft:bone_meal"));
        this.ambient(writer, entity, SoundEvents.COD_AMBIENT);
    }


    private void feeding(InteractionWriter writer, EntityType<?> entity, CustomIngredient food)
    {
        writer.write(entity, "feeding", this.generateFood(food));
    }


    private void milk(InteractionWriter writer, EntityType<?> entity)
    {
        writer.write(entity, "milk", List.of(AnimalInteractionBuilder.create("milk").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(ModLootTableRegistry.MILK_BUCKET)).
            consume(new ConsumerEntry.Replace()).
            sound(SoundEvents.COW_MILK.getLocation()).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready", CustomIngredient.of(Items.MILK_BUCKET))).
            textLines(TextEntry.cooldown("display.animal_pen.milk_cooldown", CustomIngredient.of(Items.MILK_BUCKET))).
            build()));
    }


    private void eggs(InteractionWriter writer, EntityType<?> entity, ResourceLocation lootTable, Item egg)
    {
        writer.write(entity, "eggs", List.of(AnimalInteractionBuilder.create("eggs").
            ingredient(CustomIngredient.of(Items.BUCKET)).
            lootEntry(LootEntry.of(lootTable, 320, true)).
            cooldown(new CooldownEntry.Linear(6000, -20, 200)).
            sound(SoundEvents.CHICKEN_EGG.getLocation()).
            redstoneBit(2).
            ordering(ORDER_PRODUCE).
            textLines(TextEntry.ready("display.animal_pen.full_ready", CustomIngredient.of(egg))).
            textLines(TextEntry.cooldown("display.animal_pen.egg_cooldown", CustomIngredient.of(egg))).
            build()));
    }


    private void attack(InteractionWriter writer, EntityType<?> entity, CustomIngredient tools, CustomIngredient drops)
    {
        writer.write(entity, "attack", List.of(this.generateAttackTextDisplays(tools, drops)));
    }


    private void ambient(InteractionWriter writer, EntityType<?> entity, SoundEvent sound)
    {
        writer.write(entity, "ambient", List.of(this.generateAmbientSound(sound)));
    }


    /**
     * Items from Epic Hunt's entity loot tables, by the ids the loot tables use. Fails data generation if an item
     * does not exist, so a renamed item is noticed.
     */
    private static CustomIngredient drops(String... ids)
    {
        return CustomIngredient.of(Arrays.stream(ids).
            map(ModAnimalInteractionProvider::item).
            toArray(ItemLike[]::new));
    }


    private static Item item(String id)
    {
        ResourceLocation location = new ResourceLocation(id);

        if (!BuiltInRegistries.ITEM.containsKey(location))
        {
            throw new IllegalStateException("Unknown loot item " + id);
        }

        return BuiltInRegistries.ITEM.get(location);
    }


    private interface InteractionWriter
    {
        void write(EntityType<?> entity, String interactionName, List<AnimalInteraction> interactions);
    }
}
