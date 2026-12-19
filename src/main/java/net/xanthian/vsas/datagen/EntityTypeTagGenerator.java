package net.xanthian.vsas.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.xanthian.vsas.Initialise;
import net.xanthian.vsas.entity.EntityInit;

import java.util.concurrent.CompletableFuture;

public class EntityTypeTagGenerator extends EntityTypeTagsProvider {
    public EntityTypeTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture, ExistingFileHelper fileHelper) {
        super(output, completableFuture, Initialise.MOD_ID, fileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {

        tag(EntityTypeTags.ARROWS)
                .add(EntityInit.ACACIA_ARROW)
                .add(EntityInit.BAMBOO_ARROW)
                .add(EntityInit.BIRCH_ARROW)
                .add(EntityInit.CHERRY_ARROW)
                .add(EntityInit.CRIMSON_ARROW)
                .add(EntityInit.DARK_OAK_ARROW)
                .add(EntityInit.JUNGLE_ARROW)
                .add(EntityInit.MANGROVE_ARROW)
                .add(EntityInit.OAK_ARROW)
                .add(EntityInit.WARPED_ARROW);
    }
}
