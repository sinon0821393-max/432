package com.Cell_SINON.InstantHealMod.Recipe;

import com.Cell_SINON.InstantHealMod.main.InstantHealMod;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.StackedContents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import javax.annotation.Nullable;

public class FermentationRecipe implements Recipe<SimpleContainer> {



    private final ResourceLocation id;
    private final NonNullList<Ingredient> inputItems;
    private final NonNullList<ItemStack> outputItems;

    public FermentationRecipe(NonNullList<Ingredient> ingredients, NonNullList<ItemStack> outputs, ResourceLocation id) {
        this.id = id;
        this.inputItems = ingredients;
        this.outputItems = outputs;
    }

    @Override
    public boolean matches(SimpleContainer pContainer, Level pLevel) {
        if (pLevel.isClientSide()) {
            return false;
        }

        // RecipeMatcherを使用して、順不同で材料が一致するかをチェック
        StackedContents stackedcontents = new StackedContents();
        int i = 0;

        for(int j = 0; j < pContainer.getContainerSize(); ++j) {
            ItemStack itemstack = pContainer.getItem(j);
            if (!itemstack.isEmpty()) {
                ++i;
                stackedcontents.accountStack(itemstack, 1);
            }
        }

        // コンテナ内のアイテム数とレシピの材料数が一致し、
        // かつ、すべての材料がコンテナ内に存在するかを判定
        return i == this.inputItems.size() && stackedcontents.canCraft(this, null);
    }


    public NonNullList<ItemStack> getResults() {
        // 安全のため、ItemStackのコピーを新しいリストに入れて返す
        NonNullList<ItemStack> copiedOutputs = NonNullList.create();
        for(ItemStack stack : this.outputItems) {
            copiedOutputs.add(stack.copy());
        }
        return copiedOutputs;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return this.inputItems;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess p_267052_) {
        return outputItems.get(0).copy();
    }

    @Override
    public ItemStack assemble(SimpleContainer pContainer, RegistryAccess pRegistryAccess) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int p_43999_, int p_44000_) {
        return true;
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return Type.INSTANCE;
    }

    public static class Type implements RecipeType<FermentationRecipe> {
        private Type() {

        }
        public static final Type INSTANCE = new Type();
        public static final String ID = "fermentation";
    }

    public static class Serializer implements RecipeSerializer<FermentationRecipe> {
        public static final Serializer INSTANCE = new Serializer();

        public static final ResourceLocation ID = new ResourceLocation(InstantHealMod.MOD_id, "fermentation");

        @Override
        public FermentationRecipe fromJson(ResourceLocation pRecipeId, JsonObject pSerializedRecipe) {
            JsonArray ingredientsJson = GsonHelper.getAsJsonArray(pSerializedRecipe, "ingredients");
            NonNullList<Ingredient> inputs = NonNullList.create();
            for (JsonElement element : ingredientsJson) {
                inputs.add(Ingredient.fromJson(element));
            }


            JsonArray resultsJson = GsonHelper.getAsJsonArray(pSerializedRecipe, "results");
            NonNullList<ItemStack> outputs = NonNullList.create();
            for (JsonElement element : resultsJson) {
                outputs.add(ShapedRecipe.itemStackFromJson(element.getAsJsonObject()));
            }

            return new FermentationRecipe(inputs, outputs, pRecipeId);
        }

        @Override
        public @Nullable FermentationRecipe fromNetwork(ResourceLocation pRecipeId, FriendlyByteBuf pBuffer) {
            // ▼▼▼▼▼ 修正箇所 ▼▼▼▼▼
            int inputCount = pBuffer.readVarInt();
            NonNullList<Ingredient> inputs = NonNullList.withSize(inputCount, Ingredient.EMPTY);
            for(int i = 0; i < inputs.size(); i++) {
                inputs.set(i, Ingredient.fromNetwork(pBuffer));
            }

            int outputCount = pBuffer.readVarInt();
            NonNullList<ItemStack> outputs = NonNullList.withSize(outputCount, ItemStack.EMPTY);
            for(int i = 0; i < outputs.size(); i++) {
                outputs.set(i, pBuffer.readItem());
            }
            // ▲▲▲▲▲ 修正箇所 ▲▲▲▲▲


            return new FermentationRecipe(inputs, outputs, pRecipeId);
        }

        @Override
        public void toNetwork(FriendlyByteBuf pBuffer, FermentationRecipe pRecipe) {
            pBuffer.writeVarInt(pRecipe.inputItems.size());
            for (Ingredient ing : pRecipe.getIngredients()) {
                ing.toNetwork(pBuffer);
            }
            // ▼▼▼▼▼ 修正（追記）箇所 ▼▼▼▼▼
            pBuffer.writeVarInt(pRecipe.outputItems.size());
            for (ItemStack stack : pRecipe.getResults()) {
                pBuffer.writeItem(stack);
            }
            // ▲▲▲▲▲ 修正（追記）箇所 ▲▲▲▲▲
        }

        }
}
