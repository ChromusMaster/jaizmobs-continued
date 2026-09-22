package jaiz.jaizmod.entity.sniffer_mixins;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;

public class SnifferTargetGoal<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
    public SnifferTargetGoal(Mob mob, Class<T> targetClass, boolean checkVisibility) {
        super(mob, targetClass, checkVisibility);
    }

    @Override
    public boolean canUse() {
        return ((SnifferMixinAccessor) this.mob).isBull() && super.canUse();
    }
}
