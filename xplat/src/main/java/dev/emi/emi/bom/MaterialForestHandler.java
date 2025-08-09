package dev.emi.emi.bom;

import dev.emi.emi.api.recipe.EmiCraftingRecipe;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.stack.EmiIngredient;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MaterialForestHandler {
    public EmiRecipe compoundRecipe;
    public List<Long> forestBatches = new ArrayList<>();

    public MaterialForestHandler() {
    }

    public void addTreeToForest(EmiRecipe recipe) {
        if (compoundRecipe == null) {
            createCompoundRecipe(recipe);
        } else {
            updateCompoundRecipe(recipe);
        }

        BoM.tree = new MaterialTree(compoundRecipe);
        updateTreeAmount();
    }

    public void createCompoundRecipe(EmiRecipe recipe) {
        compoundRecipe = new EmiCraftingRecipe(getOutputAsInput(recipe),
                recipe.getOutputs().getFirst(),
                Identifier.of("your_mod_id:custom_recipe_group"));
        forestBatches.add(1L);
    }

    public void updateCompoundRecipe(EmiRecipe recipe) {
        EmiIngredient newOutput = recipe.getOutputs().getFirst();
        boolean exists = false;
        for (EmiIngredient input : compoundRecipe.getInputs()) {
            if (input.equals(newOutput)) {
                exists = true;
                break;
            }
        }
        if (!exists) {
            compoundRecipe.getInputs().add(newOutput);
            forestBatches.add(1L);
        }
    }

    public void updateTreeAmount() {
        for (int i = 0; i < compoundRecipe.getInputs().size(); i++) {
            BoM.tree.goal.children.get(i).amount = forestBatches.get(i);
        }
    }

    public void removeTree(MaterialNode node) {
        for (int i = 0; i < compoundRecipe.getInputs().size(); i++) {
        EmiIngredient input = compoundRecipe.getInputs().get(i);
        if (input.equals(node.ingredient)) {
            compoundRecipe.getInputs().remove(i);
            forestBatches.remove(i);
            break;
            }
        }
        BoM.tree = new MaterialTree(compoundRecipe);
        updateTreeAmount();
    }

    private List<EmiIngredient> getOutputAsInput(EmiRecipe recipe) {
        return new ArrayList<>(Collections.singletonList(recipe.getOutputs().getFirst()));
    }
}
