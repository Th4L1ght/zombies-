package it.dungeonsdrowned;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.Level;

/** Si arrampica come un ragno se il bersaglio non e' piu' in basso. */
public class BoulderingZombie extends EarthZombie {
    public BoulderingZombie(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new WallClimberNavigation(this, level);
    }

    @Override
    public boolean onClimbable() {
        LivingEntity target = this.getTarget();
        if (this.horizontalCollision && target != null && target.getY() > this.getY() - 0.5) {
            return true;
        }
        return super.onClimbable();
    }
}
