//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.epichunt;


import java.util.function.Function;
import java.util.function.Supplier;

import lv.id.bonne.animalpen.api.AnimalPenAddon;
import lv.id.bonne.animalpen.api.AnimalPenClientRegistrar;
import lv.id.bonne.animalpen.api.AnimalPenPlugin;
import lv.id.bonne.animalpen.api.MobDisplayAnimator;
import net.epichunt.entity.ModEntities;
import net.epichunt.entity.animals.aerial.*;
import net.epichunt.entity.animals.aquatic.*;
import net.epichunt.entity.animals.fish.*;
import net.epichunt.entity.animals.*;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;


/**
 * Animal Pen addon entry point. Animal Pen finds it by the {@link AnimalPenPlugin} annotation on Forge
 * and by the {@code animal_pen} entrypoint on Fabric.
 */
@AnimalPenPlugin
public class EpicHuntAnimalPenAddon implements AnimalPenAddon
{
    @Override
    public void registerClient(AnimalPenClientRegistrar registrar)
    {
        // Birds of prey and ravens start their flying animation, so they fly in the aviary.
        aviary(registrar, ModEntities.EAGLE_ENTITY, EagleEntity.class, bird -> bird.flyAnimationState);
        aviary(registrar, ModEntities.HAWK_ENTITY, HawkEntity.class, bird -> bird.flyAnimationState);
        aviary(registrar, ModEntities.KESTREL_ENTITY, KestrelEntity.class, bird -> bird.flyAnimationState);
        aviary(registrar, ModEntities.RAVEN_ENTITY, RavenEntity.class, bird -> bird.flyAnimationState);

        // Other birds sit in the aviary.
        sitting(registrar, ModEntities.OWL_ENTITY, OwlEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.GOOSE_ENTITY, GooseEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.DUCK_ENTITY, DuckEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.DRAKE_ENTITY, DrakeEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.BULLFINCH_ENTITY, BullfinchEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.LOON_ENTITY, LoonEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.NIGHTINGALE_ENTITY, NightingaleEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.PARTRIDGE_ENTITY, PartridgeEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.PIGEON_ENTITY, PigeonEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.PHEASANT_ENTITY, PheasantEntity.class, bird -> bird.flyAnimationState);
        sitting(registrar, ModEntities.QUAIL_ENTITY, QuailEntity.class, bird -> bird.flyAnimationState);

        // Ground birds have no flying animation. They only need to be moved down onto the aviary floor.
        grounded(registrar, ModEntities.WHITE_STORK_ENTITY);
        grounded(registrar, ModEntities.COMMON_CRANE_ENTITY);
        grounded(registrar, ModEntities.GREAT_AUK_ENTITY);
        grounded(registrar, ModEntities.RAZORBILL_ENTITY);

        // Fish start their idle (swimming) animation in the aquarium.
        aquarium(registrar, ModEntities.BASS_ENTITY, BassEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.CARP_ENTITY, CarpEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.CATFISH_ENTITY, CatfishEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.EEL_ENTITY, EelEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.HALIBUT_ENTITY, HalibutEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.HERRING_ENTITY, HerringEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.MACKEREL_ENTITY, MackerelEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.PERCHES_ENTITY, PerchesEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.PIKEFISH_ENTITY, PikefishEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.POLLOCK_ENTITY, PollockEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.ROACH_ENTITY, RoachEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.SARDINE_ENTITY, SardineEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.STURGEON_ENTITY, SturgeonEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.TROUT_ENTITY, TroutEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.ZANDER_ENTITY, ZanderEntity.class, fish -> fish.idleAnimationState);
        aquarium(registrar, ModEntities.SWORDFISH_ENTITY, SwordfishEntity.class, fish -> fish.idleAnimationState);

        // Large sea mammals are moved down in the aquarium.
        aquarium(registrar, ModEntities.NARWHAL_ENTITY, NarwhalEntity.class, fish -> fish.idleAnimationState, -4 / 16f);
        aquarium(registrar, ModEntities.WHALE_ENTITY, WhaleEntity.class, fish -> fish.idleAnimationState, -6 / 16f);
        aquarium(registrar, ModEntities.ORCA_ENTITY, OrcaEntity.class, fish -> fish.idleAnimationState, -6 / 16f);
    }


    private static <T extends Mob> void aviary(AnimalPenClientRegistrar registrar,
        Supplier<? extends EntityType<?>> type,
        Class<T> mobClass,
        Function<T, AnimationState> animation)
    {
        registrar.registerAviaryAnimation(type.get(), tickUntilStarted(mobClass, animation));
    }


    /**
     * Registers a bird that sits in the aviary. The displayed bird is not ticked and its flying animation is kept
     * stopped, so the model stays in its resting pose. It is moved down onto the aviary floor: the aviary draws mobs
     * 8/16 above the block base and its floor is at 4/16, the height animal pens use.
     */
    private static <T extends Mob> void sitting(AnimalPenClientRegistrar registrar,
        Supplier<? extends EntityType<?>> type,
        Class<T> mobClass,
        Function<T, AnimationState> flyAnimation)
    {
        registrar.registerAviaryAnimation(type.get(), mob ->
        {
            if (mobClass.isInstance(mob))
            {
                flyAnimation.apply(mobClass.cast(mob)).stop();
            }
        }, SITTING_OFFSET);
    }


    /**
     * Registers a bird without a flying animation. It is shown in its resting pose on the aviary floor, like
     * {@link #sitting} birds.
     */
    private static void grounded(AnimalPenClientRegistrar registrar, Supplier<? extends EntityType<?>> type)
    {
        registrar.registerAviaryAnimation(type.get(), mob -> {}, SITTING_OFFSET);
    }


    private static <T extends Mob> void aquarium(AnimalPenClientRegistrar registrar,
        Supplier<? extends EntityType<?>> type,
        Class<T> mobClass,
        Function<T, AnimationState> animation)
    {
        aquarium(registrar, type, mobClass, animation, 0.0f);
    }


    /**
     * @param offset Vertical display offset in blocks; negative moves the mob down.
     */
    private static <T extends Mob> void aquarium(AnimalPenClientRegistrar registrar,
        Supplier<? extends EntityType<?>> type,
        Class<T> mobClass,
        Function<T, AnimationState> animation,
        float offset)
    {
        registrar.registerAquariumAnimation(type.get(), tickUntilStarted(mobClass, animation), offset);
    }


    /**
     * Moves sitting birds from the aviary's flying height down to its floor.
     */
    private static final float SITTING_OFFSET = -4 / 16f;


    /**
     * Ticks the mob until it starts the given animation. Epic Hunt mobs start their animations in their own tick.
     */
    private static <T extends Mob> MobDisplayAnimator tickUntilStarted(Class<T> mobClass,
        Function<T, AnimationState> animation)
    {
        return mob ->
        {
            if (mobClass.isInstance(mob) && !animation.apply(mobClass.cast(mob)).isStarted())
            {
                mob.tick();
            }
        };
    }
}
