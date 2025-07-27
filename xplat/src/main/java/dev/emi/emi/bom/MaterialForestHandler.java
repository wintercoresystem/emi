package dev.emi.emi.bom;

import dev.emi.emi.EmiPort;
import dev.emi.emi.api.recipe.EmiCraftingRecipe;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MaterialForestHandler {
    public EmiRecipe compoundRecipe;

    public MaterialForestHandler() {
    }

    public void addTreeToForest(EmiRecipe recipe) {
        if (compoundRecipe == null) {
            createCompoundRecipe(BoM.tree.goal.recipe);
            updateCompoundRecipe(recipe);
        } else {
            updateCompoundRecipe(recipe);
        }

        BoM.tree = new MaterialTree(compoundRecipe);
    }

    public void createCompoundRecipe(EmiRecipe recipe) {

        compoundRecipe = new EmiCraftingRecipe(getOutputAsInput(recipe),
                recipe.getOutputs().getFirst(), // make it custom (air?)
                Identifier.of("your_mod_id:custom_recipe_group"));
    }

    public void updateCompoundRecipe(EmiRecipe recipe) {
        compoundRecipe.getInputs().addAll(getOutputAsInput(recipe));
    }

    private List<EmiIngredient> getOutputAsInput(EmiRecipe recipe) {
        return new ArrayList<>(Collections.singletonList(recipe.getOutputs().getFirst()));
    }
}
