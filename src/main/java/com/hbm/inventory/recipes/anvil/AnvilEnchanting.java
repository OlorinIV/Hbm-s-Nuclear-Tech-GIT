package com.hbm.inventory.recipes.anvil;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

/**
 * Enchantment combining rules for the NTM anvil.
 *
 * Enchanted books store their enchantments in "StoredEnchantments", regular items store theirs in "ench".
 * Compatibility between items and enchantments is deliberately not checked.
 */
public final class AnvilEnchanting {

	public static final int MAX_ENCHANTMENT_LEVEL = 10;

	private AnvilEnchanting() { }

	public static boolean isEnchantedBook(ItemStack stack) {
		return stack != null && stack.getItem() == Items.enchanted_book;
	}

	/**
	 * Builds the output shown in the anvil, or returns null when no result should be shown. Existing enchantments on
	 * the left item come first, new enchantments from the book are appended, matching enchantments add their levels
	 * together, the enchantment count is capped by the anvil tier, and each level is capped by both the anvil tier and
	 * a hard limit of {@value #MAX_ENCHANTMENT_LEVEL}. A left input whose counts or levels exceed those limits hides
	 * the result entirely.
	 */
	public static ItemStack getResult(ItemStack left, ItemStack right, int tier) {
		if(tier <= 0 || left == null || !isEnchantedBook(right)) {
			return null;
		}

		NBTTagList leftEnchantments = getEnchantmentList(left);
		if(leftEnchantments.tagCount() > tier) {
			return null;
		}

		NBTTagList rightEnchantments = getEnchantmentList(right);
		if(rightEnchantments.tagCount() == 0) {
			return null;
		}

		NBTTagList resultEnchantments = new NBTTagList();
		int levelLimit = Math.min(tier, MAX_ENCHANTMENT_LEVEL);

		for(int i = 0; i < leftEnchantments.tagCount(); i++) {
			NBTTagCompound enchantment = leftEnchantments.getCompoundTagAt(i);
			int level = enchantment.getShort("lvl");
			if(level > levelLimit) {
				return null;
			}
			mergeEnchantment(resultEnchantments, enchantment.getShort("id"), level, tier, levelLimit);
		}

		for(int i = 0; i < rightEnchantments.tagCount(); i++) {
			NBTTagCompound enchantment = rightEnchantments.getCompoundTagAt(i);
			mergeEnchantment(resultEnchantments, enchantment.getShort("id"), enchantment.getShort("lvl"), tier, levelLimit);
		}

		ItemStack result = left.copy();
		result.stackSize = 1;
		setEnchantmentList(result, resultEnchantments);
		return result;
	}

	private static void mergeEnchantment(NBTTagList enchantments, int id, int level, int maxCount, int maxLevel) {
		for(int i = 0; i < enchantments.tagCount(); i++) {
			NBTTagCompound existing = enchantments.getCompoundTagAt(i);
			if(existing.getShort("id") == id) {
				existing.setShort("lvl", (short)Math.min(existing.getShort("lvl") + level, maxLevel));
				return;
			}
		}

		if(enchantments.tagCount() < maxCount) {
			NBTTagCompound enchantment = new NBTTagCompound();
			enchantment.setShort("id", (short)id);
			enchantment.setShort("lvl", (short)Math.min(level, maxLevel));
			enchantments.appendTag(enchantment);
		}
	}

	private static NBTTagList getEnchantmentList(ItemStack stack) {
		if(isEnchantedBook(stack)) {
			return Items.enchanted_book.func_92110_g(stack);
		}
		NBTTagList enchantments = stack.getEnchantmentTagList();
		return enchantments == null ? new NBTTagList() : enchantments;
	}

	private static void setEnchantmentList(ItemStack stack, NBTTagList enchantments) {
		NBTTagCompound tag = stack.getTagCompound();
		if(tag == null) {
			tag = new NBTTagCompound();
			stack.setTagCompound(tag);
		}

		if(isEnchantedBook(stack)) {
			tag.setTag("StoredEnchantments", enchantments);
			// "ench" is not consulted for enchanted books and would only be stale data.
			tag.removeTag("ench");
		} else {
			tag.setTag("ench", enchantments);
		}
	}
}
