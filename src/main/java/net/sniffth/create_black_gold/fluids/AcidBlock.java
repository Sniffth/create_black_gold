package net.sniffth.create_black_gold.fluids;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.sniffth.create_black_gold.AllDamageTypes;

public class AcidBlock extends LiquidBlock {
    public AcidBlock(FlowingFluid fluid, Properties properties) {
        super(fluid, properties);
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        super.entityInside(state, level, pos, entity);
        if (level.getGameTime() % 5 == 0) {
            if (entity instanceof LivingEntity livingEntity) {
                boolean hasFullCarbonArmor =
                        livingEntity.getItemBySlot(EquipmentSlot.HEAD).is(Items.LEATHER_HELMET) &&
                        livingEntity.getItemBySlot(EquipmentSlot.BODY).is(Items.LEATHER_CHESTPLATE) &&
                        livingEntity.getItemBySlot(EquipmentSlot.LEGS).is(Items.LEATHER_LEGGINGS) &&
                        livingEntity.getItemBySlot(EquipmentSlot.FEET).is(Items.LEATHER_BOOTS);

                if (!hasFullCarbonArmor) {
                    DamageSource acidDamageSource = new DamageSource(
                            level.registryAccess()
                                    .registryOrThrow(Registries.DAMAGE_TYPE)
                                    .getHolderOrThrow(AllDamageTypes.ACID));
                    livingEntity.hurt(acidDamageSource, 2.0f);
                }
            }
        }
    }
}
