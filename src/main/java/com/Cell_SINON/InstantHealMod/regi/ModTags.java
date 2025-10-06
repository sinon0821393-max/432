package com.Cell_SINON.InstantHealMod.regi;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {

        // "forge:ingots" タグへの参照を、あらかじめ作成して保持しておく
        public static final TagKey<Item> ELECTRODES = create("instanthealmod", "electrodes");

        // --- プライベートヘルパーメソッド ---
        private static TagKey<Item> create(String namespace, String path) {
            return ItemTags.create(new ResourceLocation(namespace, path));
        }
    }

    // (もし将来、ブロックのタグを使いたくなったら、ここに public static class Blocks { ... } を追加する)
}
