package lv.id.bonne.animalpen.expansion.epichunt.client;


import lv.id.bonne.animalpen.registries.AnimalPenMobAnimationsRegistry;
import net.epichunt.entity.ModEntities;
import net.epichunt.entity.animals.*;
import net.epichunt.entity.animals.aerial.*;
import net.epichunt.entity.animals.aquatic.*;
import net.epichunt.entity.animals.fish.*;


public final class EpicHuntExpansionClient
{

    public static void init() {
        // Write common init code here.

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.DUCK_ENTITY.get(),
            mob -> {
                if (mob instanceof DuckEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.DRAKE_ENTITY.get(),
            mob -> {
                if (mob instanceof DrakeEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.GOOSE_ENTITY.get(),
            mob -> {
                if (mob instanceof GooseEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.EAGLE_ENTITY.get(),
            mob -> {
                if (mob instanceof EagleEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.HAWK_ENTITY.get(),
            mob -> {
                if (mob instanceof HawkEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.KESTREL_ENTITY.get(),
            mob -> {
                if (mob instanceof KestrelEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.LOON_ENTITY.get(),
            mob -> {
                if (mob instanceof LoonEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.PARTRIDGE_ENTITY.get(),
            mob -> {
                if (mob instanceof PartridgeEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.PIGEON_ENTITY.get(),
            mob -> {
                if (mob instanceof PigeonEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.RAVEN_ENTITY.get(),
            mob -> {
                if (mob instanceof RavenEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.OWL_ENTITY.get(),
            mob -> {
                if (mob instanceof OwlEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.NIGHTINGALE_ENTITY.get(),
            mob -> {
                if (mob instanceof NightingaleEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AVIARY_ANIMATIONS.put(ModEntities.BULLFINCH_ENTITY.get(),
            mob -> {
                if (mob instanceof BullfinchEntity bird)
                {
                    if (!bird.flyAnimationState.isStarted())
                    {
                        bird.tick();
                    }
                }
            });


        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.BASS_ENTITY.get(),
            mob -> {
                if (mob instanceof BassEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.CARP_ENTITY.get(),
            mob -> {
                if (mob instanceof CarpEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.CATFISH_ENTITY.get(),
            mob -> {
                if (mob instanceof CatfishEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.EEL_ENTITY.get(),
            mob -> {
                if (mob instanceof EelEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.HALIBUT_ENTITY.get(),
            mob -> {
                if (mob instanceof HalibutEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.HERRING_ENTITY.get(),
            mob -> {
                if (mob instanceof HerringEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.MACKEREL_ENTITY.get(),
            mob -> {
                if (mob instanceof MackerelEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.PERCHES_ENTITY.get(),
            mob -> {
                if (mob instanceof PerchesEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.PIKEFISH_ENTITY.get(),
            mob -> {
                if (mob instanceof PikefishEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.POLLOCK_ENTITY.get(),
            mob -> {
                if (mob instanceof PollockEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.ROACH_ENTITY.get(),
            mob -> {
                if (mob instanceof RoachEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.SARDINE_ENTITY.get(),
            mob -> {
                if (mob instanceof SardineEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.STURGEON_ENTITY.get(),
            mob -> {
                if (mob instanceof SturgeonEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.TROUT_ENTITY.get(),
            mob -> {
                if (mob instanceof TroutEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.ZANDER_ENTITY.get(),
            mob -> {
                if (mob instanceof ZanderEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.NARWHAL_ENTITY.get(),
            mob -> {
                if (mob instanceof NarwhalEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.WHALE_ENTITY.get(),
            mob -> {
                if (mob instanceof WhaleEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.ORCA_ENTITY.get(),
            mob -> {
                if (mob instanceof OrcaEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });

        AnimalPenMobAnimationsRegistry.AQUARIUM_ANIMATIONS.put(ModEntities.SWORDFISH_ENTITY.get(),
            mob -> {
                if (mob instanceof SwordfishEntity fish)
                {
                    if (!fish.idleAnimationState.isStarted())
                    {
                        fish.tick();
                    }
                }
            });
    }
}
