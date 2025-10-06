package com.Cell_SINON.InstantHealMod.block.Electrolysis;

import com.Cell_SINON.InstantHealMod.main.InstantHealMod;
import com.Cell_SINON.InstantHealMod.regi.InstantHealModBlocks;
import com.Cell_SINON.InstantHealMod.regi.InstantHealModMenuTypes;
import com.Cell_SINON.InstantHealMod.regi.ModTags;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import org.jetbrains.annotations.NotNull;

public class ElectrolysisMenu extends AbstractContainerMenu {
    public final ElectrolysisBlockEntity blockEntity;
    private final Level level;
    private final ContainerData data;

    // GUIのレイアウトに合わせてスロットの役割を定義
    // ★★★ あなたの新しいGUIに合わせて、5スロット構成に変更 ★★★
    // 0: 中央の自由スロット, 1,2: 電極(インゴット)スロット, 3,4: 瓶スロット
    private static final int CENTER_INPUT_SLOT = 0;
    private static final int ELECTRODE_SLOT_1 = 1;
    private static final int ELECTRODE_SLOT_2 = 2;
    private static final int BOTTLE_SLOT_1 = 3;
    private static final int BOTTLE_SLOT_2 = 4;

    public ElectrolysisMenu(int pContainerId, Inventory inv, FriendlyByteBuf extraData) {
        this(pContainerId, inv, inv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(2));
    }

    public ElectrolysisMenu(int pContainerId, Inventory inv, BlockEntity entity, ContainerData data) {
        super(InstantHealModMenuTypes.ELECTROLYSIS_MENU.get(), pContainerId);
        checkContainerSize(inv, 5); // スロット数は5
        this.blockEntity = ((ElectrolysisBlockEntity) entity);
        this.level = inv.player.level();
        this.data = data;

        addPlayerInventoryAndHotbar(inv);

        this.blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER).ifPresent(handler -> {
            // ★★★ あなたの指定した役割を持つ、3種類のカスタムスロットを配置 ★★★
            // 座標(x, y)は、あなたのGUIテクスチャに合わせて調整してください
            this.addSlot(new SlotItemHandler(handler, CENTER_INPUT_SLOT, 79, 40)); // 中央の自由スロット
            this.addSlot(new ElectrodeSlot(handler, ELECTRODE_SLOT_1, 26, 65)); // 下のインゴットスロット1
            this.addSlot(new ElectrodeSlot(handler, ELECTRODE_SLOT_2, 134, 65)); // 下のインゴットスロット2
            this.addSlot(new BottleSlot(handler, BOTTLE_SLOT_1, 49, 8));   // 上の瓶スロット1
            this.addSlot(new BottleSlot(handler, BOTTLE_SLOT_2, 107, 8));   // 上の瓶スロット2
        });

        addDataSlots(data);
    }

    // (ゲッター、isCrafting, getScaledProgress などはFermentationMenuと同様)
    public int getProgress() { return this.data.get(0); }
    public int getMaxProgress() { return this.data.get(1); }

    /**
     * 現在、加工中（進捗が進んでいる）かどうかを返す
     */
    public boolean isCrafting() {
        return data.get(0) > 0;
    }

    /**
     * 進捗を、矢印の描画用のピクセル数（横幅）に変換して返す
     */
    public int getScaledProgress() {
        int progress = this.data.get(0);
        int maxProgress = this.data.get(1);
        int progressArrowWidth = 24; // あなたのGUIテクスチャの矢印の幅
        if(maxProgress == 0) { return 0; }
        return progress * progressArrowWidth / maxProgress;
    }

    @Override
    public ItemStack quickMoveStack(Player playerIn, int pIndex) {
        // (Shiftクリックの実装は、スロットの役割が複雑なため、後で慎重に実装することをお勧めします)
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return stillValid(ContainerLevelAccess.create(this.level, this.blockEntity.getBlockPos()),
                pPlayer, InstantHealModBlocks.ELECTROLYSIS_BLOCK.get());
    }

    private void addPlayerInventoryAndHotbar(Inventory playerInventory) {
        // Player Inventory
        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
            }
        }
        // Player Hotbar
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }

    // --- ▼▼▼ あなたが要求した、3種類のカスタムスロットの完全版です ▼▼▼ ---

    /**
     * ガラス瓶を、1つだけ受け入れる、特別なスロット
     */
    private static class BottleSlot extends SlotItemHandler {
        public BottleSlot(IItemHandler itemHandler, int index, int x, int y) {
            super(itemHandler, index, x, y);
        }





        @Override public boolean mayPlace(@NotNull ItemStack stack) {
            return stack.is(Items.GLASS_BOTTLE);

        }
        @Override public int getMaxStackSize() {
            return 1;
        }
    }

    /**
     * インゴット系のアイテムを1つだけ受け入れ、耐久値がある間は取り出せなくするスロット
     */
    private static class ElectrodeSlot extends SlotItemHandler {
        public ElectrodeSlot(IItemHandler itemHandler, int index, int x, int y) { super(itemHandler, index, x, y); }

        /**
         * このスロットに「置けるアイテムの種類」を判定する
         */
        @Override
        public boolean mayPlace(@NotNull ItemStack stack) {

            return stack.is(ModTags.Items.ELECTRODES);

        }

        /**
         * このスロットに「置けるアイテムの最大数」を判定する
         */
        @Override
        public int getMaxStackSize() {
            return 1;
        }

        /**
         * プレイヤーがこのスロットからアイテムを「取り出せるか」を判定する
         */
        @Override
        public boolean mayPickup(Player playerIn) {
            // アイテムに "electrolysis.durability" というNBTタグがあり、
            // その値が0より大きい場合は、取り出しを禁止する (return false)
            if (this.hasItem() && this.getItem().hasTag()) {
                if (this.getItem().getTag().getInt("electrolysis.durability") > 0) {
                    return false;
                }
            }
            // それ以外の場合は、取り出しを許可する (return true)
            return true;
        }
    }
}
