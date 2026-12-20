package net.xanthian.vsas.entity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import net.xanthian.vsas.items.ArmorStands;
import net.xanthian.vsas.util.Ids;

import java.util.Objects;

/** Its item and breaking particles are swapped in ArmorStandMixin, as vanilla has those hard-coded. */
public class VariantArmorStandEntity extends ArmorStand {

    private final String wood;

    public VariantArmorStandEntity(EntityType<? extends VariantArmorStandEntity> entityType, Level world, String wood) {
        super(entityType, world);
        this.wood = wood;
    }

    public String getWood() {
        return this.wood;
    }

    public Item getItem() {
        return ArmorStands.byWood(this.wood);
    }

    public Block getPlanks() {
        return Objects.requireNonNull(ForgeRegistries.BLOCKS.getValue(Ids.parse(this.wood + "_planks")), this.wood);
    }

    @Override
    public ResourceLocation getLootTable() {
        return EntityType.ARMOR_STAND.getDefaultLootTable();
    }

    @Override
    public ItemStack getPickResult() {
        return new ItemStack(this.getItem());
    }
}
