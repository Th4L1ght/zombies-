package it.dungeonsdrowned;

import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.zombie.Drowned;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

/** Drowned classico con texture scura e piu' vita. Sempre adulto. */
public class DarkDrowned extends Drowned {
    public DarkDrowned(EntityType<? extends Drowned> type, Level level) {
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
            data = new Zombie.ZombieGroupData(false, false); // niente baby o chicken jockey
        }
        return super.finalizeSpawn(level, difficulty, reason, data);
    }
}
