package it.dungeonsdrowned;

import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

/** Base: zombie normale, sempre adulto e senza armatura (il modello ha braccia su misura). */
public class EarthZombie extends Zombie {
    public EarthZombie(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    @Override
    public void setBaby(boolean baby) {
        super.setBaby(false);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        EntitySpawnReason reason, SpawnGroupData data) {
        if (data == null) {
            data = new Zombie.ZombieGroupData(false, false);
        }
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data);
        this.setCanPickUpLoot(false);
        for (net.minecraft.world.entity.EquipmentSlot slot : net.minecraft.world.entity.EquipmentSlot.values()) {
            if (slot.isArmor()) {
                this.setItemSlot(slot, net.minecraft.world.item.ItemStack.EMPTY);
            }
        }
        return result;
    }
}
