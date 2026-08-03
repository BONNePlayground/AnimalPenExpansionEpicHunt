package lv.id.bonne.animalpen.expansion.epichunt.provider.fabric;


import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;

import lv.id.bonne.animalpen.expansion.epichunt.registries.ModLootTableRegistry;
import net.epichunt.item.ModItem;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;


public class ModLootTableProvider extends LootTableProvider
{
    public ModLootTableProvider(FabricDataOutput output)
    {
        super(output,
            Set.of(),
            List.of(new LootTableProvider.SubProviderEntry(ModGiftLootTableGenerator::new, LootContextParamSets.GIFT)));
    }


    private static class ModGiftLootTableGenerator implements LootTableSubProvider
    {
        @Override
        public void generate(BiConsumer<ResourceLocation, LootTable.Builder> consumer) {
            consumer.accept(
                ModLootTableRegistry.DUCK_EGG,
                LootTable.lootTable().withPool(LootPool.lootPool().
                    setRolls(ConstantValue.exactly(1)).
                    add(LootItem.lootTableItem(ModItem.DUCK_EGG.get())))
            );

            consumer.accept(
                ModLootTableRegistry.GOOSE_EGG,
                LootTable.lootTable().withPool(LootPool.lootPool().
                    setRolls(ConstantValue.exactly(1)).
                    add(LootItem.lootTableItem(ModItem.GOOSE_EGG.get())))
            );

            consumer.accept(
                ModLootTableRegistry.PHEASANT_EGG,
                LootTable.lootTable().withPool(LootPool.lootPool().
                    setRolls(ConstantValue.exactly(1)).
                    add(LootItem.lootTableItem(ModItem.PHEASANT_EGG.get())))
            );

            consumer.accept(
                ModLootTableRegistry.QUAIL_EGG,
                LootTable.lootTable().withPool(LootPool.lootPool().
                    setRolls(ConstantValue.exactly(1)).
                    add(LootItem.lootTableItem(ModItem.QUAIL_EGG.get())))
            );
        }
    }
}