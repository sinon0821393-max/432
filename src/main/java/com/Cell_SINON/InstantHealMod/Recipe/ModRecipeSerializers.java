package com.Cell_SINON.InstantHealMod.Recipe;

import com.Cell_SINON.InstantHealMod.main.InstantHealMod;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.Cell_SINON.InstantHealMod.Recipe.ChemicalReactionRecipe;
import org.jetbrains.annotations.Nullable;

public class ModRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, InstantHealMod.MOD_id);


    public static final RegistryObject<RecipeSerializer<ChemicalReactionRecipe>> CHEMICAL_REACTION_SERIALIZER =
            SERIALIZERS.register("reaction", ()-> ChemicalReactionRecipe.Serializer.INSTANCE);

    public static final RegistryObject<RecipeSerializer<FermentationRecipe>> FERMENTATION_SERIALIZER =
            SERIALIZERS.register("fermentation", ()-> FermentationRecipe.Serializer.INSTANCE);


    public static final RegistryObject<RecipeSerializer<DistillationRecipe>> DISTILLATION_SERIALIZER =
            SERIALIZERS.register("distillation", ()-> DistillationRecipe.Serializer.INSTANCE);

    public static final RegistryObject<RecipeSerializer<ElectrolysisRecipe >> ELECTROLYSIS_SERIALIZER =
            SERIALIZERS.register("electrolysis", ()-> ElectrolysisRecipe.Serializer.INSTANCE);

public static final RegistryObject<RecipeSerializer<PyrolysisRecipe>> PYROLYSIS_SERIALIZER =
        SERIALIZERS.register("pyrolysis", ()-> PyrolysisRecipe.Serializer.INSTANCE);


    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}
