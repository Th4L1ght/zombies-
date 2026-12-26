package it.dungeonsdrowned;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.Level;

/** Attacca da vicino come uno zombie e da lontano lancia carne marcia. */
public class LobberZombie extends EarthZombie {
    public LobberZombie(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new ThrowGoal());
    }

    private void throwFlesh(LivingEntity target) {
        RottenFleshProjectile flesh = new RottenFleshProjectile(EarthZombies.ROTTEN_FLESH, this.level());
        flesh.setOwner(this);
        flesh.setPos(this.getX(), this.getEyeY() - 0.1, this.getZ());
        double dx = target.getX() - this.getX();
        double dy = target.getY(0.33) - flesh.getY();
        double dz = target.getZ() - this.getZ();
        flesh.shoot(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.2, dz, 1.1F, 6.0F);
        this.level().addFreshEntity(flesh);
        this.swing(InteractionHand.MAIN_HAND);
        this.playSound(SoundEvents.SNOWBALL_THROW, 1.0F, 0.6F);
    }

    /** Senza flag: lo zombie continua ad avvicinarsi mentre lancia. */
    private class ThrowGoal extends Goal {
        private int cooldown = 30;

        @Override
        public boolean canUse() {
            LivingEntity target = getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity target = getTarget();
            if (target == null || --cooldown > 0) {
                return;
            }
            double distance = distanceToSqr(target);
            // tra 4 e 16 blocchi, solo se lo vede
            if (distance > 16.0 && distance < 256.0 && getSensing().hasLineOfSight(target)) {
                throwFlesh(target);
                cooldown = 60; // 3 secondi
            }
        }
    }
}
