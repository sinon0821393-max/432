package com.Cell_SINON.InstantHealMod.screen;

import com.Cell_SINON.InstantHealMod.block.Electrolysis.ElectrolysisMenu;
import com.Cell_SINON.InstantHealMod.main.InstantHealMod;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class ElectrolysisScreen extends AbstractContainerScreen<ElectrolysisMenu> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation(InstantHealMod.MOD_id, "textures/gui/electrolysis_block_gui.png");

    public ElectrolysisScreen(ElectrolysisMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
    }

    @Override
    protected void init() {
        super.init();
        this.titleLabelX = 10000;
        this.inventoryLabelX = 10000;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        guiGraphics.blit(TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight);

        renderProgressArrows(guiGraphics, x, y);
        renderBubbles(guiGraphics, x, y);
    }

    // ▼▼▼ この2つのメソッドが、あなたの要望をすべて満たす最終版です ▼▼▼

    /**
     * 加工の進捗に応じて、2つの矢印を左右対称に描画するための専用メソッド
     */
    private void renderProgressArrows(GuiGraphics guiGraphics, int x, int y) {
        if(this.menu.isCrafting()) {
            int progress = this.menu.getScaledProgress();

            // ★★★ あなたのGUIテクスチャに合わせて、座標とテクスチャの切り取り位置を調整してください ★★★

            // 左側の矢印を描画
            // 例: (x + 52, y + 35) の位置に、テクスチャの (176, 0) から矢印を描画
            guiGraphics.blit(TEXTURE, x + 52, y + 35, 176, 0, progress, 17);

            // 右側の矢印を描画
            // 例: (x + 98, y + 35) の位置に、テクスチャの (176, 17) から矢印を描画 (別の絵柄を使う場合)
            guiGraphics.blit(TEXTURE, x + 98, y + 35, 176, 17, progress, 17);
        }
    }

    /**
     * 加工中に、2つの泡アニメーションを左右対称に描画するための専用メソッド
     */
    private void renderBubbles(GuiGraphics guiGraphics, int x, int y) {
        if (this.menu.isCrafting()) {
            int progress = this.menu.getProgress();

            // あなたのGUIテクスチャファイルの中で、泡の絵柄が描かれている部分の情報を定義します
            int bubbleTextureU = 176;   // (泡の絵柄のU座標)
            int bubbleTextureV = 34;   // (泡の絵柄のV座標)
            int bubbleWidth = 12;       // (泡の絵柄の幅)
            int bubbleFullHeight = 29;  // (泡の絵柄の完全な高さ)

            // 進捗をタイマーとして使い、29段階のアニメーションをループさせます
            int scrollOffset = progress % bubbleFullHeight;

            // --- 左側の泡を描画 ---
            guiGraphics.blit(
                    TEXTURE,
                    x + 34, // ★左側の泡を表示したいX座標
                    y + 30 + (bubbleFullHeight - scrollOffset),
                    bubbleTextureU,
                    bubbleTextureV + (bubbleFullHeight - scrollOffset),
                    bubbleWidth,
                    scrollOffset
            );

            // --- 右側の泡を描画 ---
            guiGraphics.blit(
                    TEXTURE,
                    x + 130, // ★右側の泡を表示したいX座標
                    y + 30 + (bubbleFullHeight - scrollOffset),
                    bubbleTextureU, // (同じ絵柄を再利用)
                    bubbleTextureV + (bubbleFullHeight - scrollOffset),
                    bubbleWidth,
                    scrollOffset
            );
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, delta);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
