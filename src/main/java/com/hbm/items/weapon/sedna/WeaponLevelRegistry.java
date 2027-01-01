package com.hbm.items.weapon.sedna;

import java.util.HashMap;
import java.util.Map;

import com.hbm.inventory.RecipesCommon.ComparableStack;
import com.hbm.inventory.material.Mats;
import com.hbm.items.ItemAmmoEnums.AmmoFireExt;
import com.hbm.items.ModItems;
import com.hbm.items.weapon.sedna.factory.GunFactory.EnumAmmo;
import com.hbm.items.weapon.sedna.factory.GunFactory.EnumAmmoSecret;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class WeaponLevelRegistry {

	public static final int DEFAULT_GUN_LEVEL = 0;
	public static final int UNASSIGNED_AMMO_LEVEL = 0;

	private static final Map<Item, Integer> gunLevels = new HashMap();
	private static final Map<Item, Map<Integer, Integer>> ammoLevels = new HashMap();
    
	public static void init() {
		gunLevels.clear();
		ammoLevels.clear();
		registerGunLevels();
		registerAmmoLevels();
	}

	private static void registerGunLevels() {
        
		registerGunLevel(0,
				ModItems.gun_pepperbox);

		registerGunLevel(1,
				ModItems.gun_light_revolver, ModItems.gun_light_revolver_atlas,
				ModItems.gun_henry, ModItems.gun_henry_lincoln,
				ModItems.gun_greasegun,
				ModItems.gun_maresleg, ModItems.gun_maresleg_akimbo,
				ModItems.gun_flaregun);

		registerGunLevel(2,
				ModItems.gun_am180,
				ModItems.gun_liberator,
				ModItems.gun_congolake,
				ModItems.gun_flamer, ModItems.gun_flamer_topaz);

		registerGunLevel(3,
				ModItems.gun_heavy_revolver,
				ModItems.gun_carbine,
				ModItems.gun_uzi, ModItems.gun_uzi_akimbo,
				ModItems.gun_spas12,
				ModItems.gun_panzerschreck);

		registerGunLevel(4,
				ModItems.gun_star_f, ModItems.gun_star_f_akimbo,
				ModItems.gun_g3, ModItems.gun_g3_zebra,
				ModItems.gun_mk108,
				ModItems.gun_chemthrower);

		registerGunLevel(5,
				ModItems.gun_amat,
				ModItems.gun_m2,
				ModItems.gun_autoshotgun, ModItems.gun_autoshotgun_shredder,
				ModItems.gun_quadro);

		registerGunLevel(6,
				ModItems.gun_lag,
				ModItems.gun_minigun,
				ModItems.gun_missile_launcher,
				ModItems.gun_tesla_cannon);

		registerGunLevel(7,
				ModItems.gun_laser_pistol, ModItems.gun_laser_pistol_pew_pew,
				ModItems.gun_stg77,
				ModItems.gun_fatman,
				ModItems.gun_tau);

		registerGunLevel(8,
				ModItems.gun_lasrifle,
				// Guns that are temporarily level 8
				ModItems.gun_debug,
				ModItems.gun_double_barrel,
				ModItems.gun_double_barrel_sacred_dragon,
				ModItems.gun_autoshotgun_heretic,
				ModItems.gun_maresleg_broken,
				ModItems.gun_liberator_flame,
				ModItems.gun_autoshotgun_sexy,
				ModItems.gun_light_revolver_dani,
				ModItems.gun_aberrator,
				ModItems.gun_aberrator_eott,
				ModItems.gun_henry_counter,
				ModItems.gun_heavy_revolver_lilmac,
				ModItems.gun_heavy_revolver_protege,
				ModItems.gun_hangman,
				ModItems.gun_amat_subtlety,
				ModItems.gun_amat_penance,
				ModItems.gun_bolter,
				ModItems.gun_minigun_lacunae,
				ModItems.gun_minigun_dual,
				ModItems.gun_minigun_hell,
				ModItems.gun_mas36,
				ModItems.gun_coilgun,
				ModItems.gun_n_i_4_n_i,
				ModItems.gun_drill,
				ModItems.gun_laser_pistol_morning_glory,
				ModItems.gun_flamer_daybreaker,
				ModItems.gun_folly,
				ModItems.gun_pa_melee,
				ModItems.gun_pa_ranged,
				ModItems.gun_stinger,
				ModItems.gun_fliegerfaust,
				ModItems.gun_missile_launcher_laser,
				ModItems.gun_fireext,
				ModItems.gun_charge_thrower);
	}

	private static void registerAmmoLevels() {
        
		registerStandardAmmo(0,
				EnumAmmo.STONE, EnumAmmo.STONE_AP, EnumAmmo.STONE_IRON, EnumAmmo.STONE_SHOT,
				EnumAmmo.M357_BP, EnumAmmo.M44_BP,
				EnumAmmo.G12_BP, EnumAmmo.G12_BP_MAGNUM, EnumAmmo.G12_BP_SLUG);
		registerSpecialAmmo(0,
				new ItemStack(ModItems.ammo_debug),
				new ItemStack(ModItems.bolt, 1, Mats.MAT_STEEL.id));
        
		registerStandardAmmo(1,
				EnumAmmo.M357_SP, EnumAmmo.M357_FMJ, EnumAmmo.M357_JHP, EnumAmmo.M357_EXPRESS,
				EnumAmmo.M44_SP, EnumAmmo.M44_FMJ, EnumAmmo.M44_JHP, EnumAmmo.M44_EXPRESS,
				EnumAmmo.P22_SP, EnumAmmo.P22_FMJ, EnumAmmo.P22_JHP,
				EnumAmmo.P9_SP, EnumAmmo.P9_FMJ, EnumAmmo.P9_JHP,
				EnumAmmo.P45_SP, EnumAmmo.P45_FMJ, EnumAmmo.P45_JHP,
				EnumAmmo.R556_SP, EnumAmmo.R556_FMJ, EnumAmmo.R556_JHP,
				EnumAmmo.R762_SP, EnumAmmo.R762_FMJ, EnumAmmo.R762_JHP,
				EnumAmmo.BMG50_SP, EnumAmmo.BMG50_FMJ, EnumAmmo.BMG50_JHP,
				EnumAmmo.G12, EnumAmmo.G12_SLUG, EnumAmmo.G12_FLECHETTE,
				EnumAmmo.COIL_TUNGSTEN, EnumAmmo.CT_HOOK);
		registerSpecialAmmo(1,
				new ItemStack(ModItems.nugget_lead),
				new ItemStack(Items.flint),
				new ItemStack(Items.redstone),
				new ItemStack(ModItems.ammo_fireext, 1, AmmoFireExt.WATER.ordinal()),
				new ItemStack(ModItems.ammo_fireext, 1, AmmoFireExt.FOAM.ordinal()),
				new ItemStack(ModItems.ammo_fireext, 1, AmmoFireExt.SAND.ordinal()));
        
		registerStandardAmmo(2,
				EnumAmmo.M357_AP, EnumAmmo.M44_AP, EnumAmmo.P22_AP, EnumAmmo.P9_AP, EnumAmmo.P45_AP,
				EnumAmmo.R556_AP, EnumAmmo.R762_AP, EnumAmmo.BMG50_AP,
				EnumAmmo.P45_DU, EnumAmmo.R762_DU, EnumAmmo.BMG50_DU,
				EnumAmmo.R762_HE, EnumAmmo.BMG50_HE,
				EnumAmmo.G12_MAGNUM, EnumAmmo.G12_EXPLOSIVE, EnumAmmo.G12_PHOSPHORUS, EnumAmmo.G12_ANTHRAX,
				EnumAmmo.G10, EnumAmmo.G10_SHRAPNEL, EnumAmmo.G10_DU, EnumAmmo.G10_SLUG, EnumAmmo.G10_EXPLOSIVE,
				EnumAmmo.FLAME_DIESEL, EnumAmmo.FLAME_GAS, EnumAmmo.FLAME_NAPALM,
				EnumAmmo.CAPACITOR, EnumAmmo.CAPACITOR_OVERCHARGE, EnumAmmo.CAPACITOR_IR,
				EnumAmmo.TAU_URANIUM, EnumAmmo.COIL_FERROURANIUM);
		registerSecretAmmo(2, EnumAmmoSecret.BMG50_BLACK);
        
		registerStandardAmmo(3,
				EnumAmmo.B75, EnumAmmo.B75_INC, EnumAmmo.B75_EXP,
				EnumAmmo.CT_MORTAR, EnumAmmo.CT_MORTAR_CHARGE,
				EnumAmmo.G26_FLARE, EnumAmmo.G26_FLARE_SUPPLY, EnumAmmo.G26_FLARE_WEAPON,
				EnumAmmo.G40_HE, EnumAmmo.G40_HEAT, EnumAmmo.G40_DEMO, EnumAmmo.G40_INC, EnumAmmo.G40_PHOSPHORUS,
				EnumAmmo.ROCKET_HE, EnumAmmo.ROCKET_HEAT, EnumAmmo.ROCKET_DEMO, EnumAmmo.ROCKET_INC,
				EnumAmmo.ROCKET_PHOSPHORUS, EnumAmmo.ROCKET_MICRO,
                EnumAmmo.NUKE_HIVE,
				EnumAmmo.BMG50_SM);
        
		registerStandardAmmo(4,
				EnumAmmo.FLAME_BALEFIRE,
				EnumAmmo.NUKE_STANDARD, EnumAmmo.NUKE_DEMO, EnumAmmo.NUKE_HIGH, EnumAmmo.NUKE_TOTS);
		registerSecretAmmo(4, EnumAmmoSecret.P35_800, EnumAmmoSecret.P35_800_BL);
        
		registerStandardAmmo(5, EnumAmmo.NUKE_BALEFIRE);
		registerSecretAmmo(5,
				EnumAmmoSecret.M44_EQUESTRIAN, EnumAmmoSecret.G12_EQUESTRIAN, EnumAmmoSecret.BMG50_EQUESTRIAN);
        
		registerSecretAmmo(6, EnumAmmoSecret.FOLLY_SM, EnumAmmoSecret.FOLLY_NUKE);
	}

	private static void registerGunLevel(int level, Item... guns) {
		for(Item gun : guns) {
			if(gun == null) {
				throw new IllegalStateException("Tried to register a gun level before gun items were initialized!");
			}
			if(gunLevels.put(gun, level) != null) {
				throw new IllegalStateException("Duplicate gun level registration: " + gun.getUnlocalizedName());
			}
		}
	}

	private static void registerStandardAmmo(int level, EnumAmmo... ammos) {
		for(EnumAmmo ammo : ammos) {
			if(ammo == null) {
				throw new IllegalStateException("Tried to register a null ammunition level!");
			}
			registerAmmoLevel(new ItemStack(ModItems.ammo_standard, 1, ammo.ordinal()), level);
		}
	}

	private static void registerSecretAmmo(int level, EnumAmmoSecret... ammos) {
		for(EnumAmmoSecret ammo : ammos) {
			if(ammo == null) {
				throw new IllegalStateException("Tried to register a null secret ammunition level!");
			}
			registerAmmoLevel(new ItemStack(ModItems.ammo_secret, 1, ammo.ordinal()), level);
		}
	}

	private static void registerSpecialAmmo(int level, ItemStack... ammos) {
		for(ItemStack ammo : ammos) registerAmmoLevel(ammo, level);
	}

	private static void registerAmmoLevel(ItemStack ammo, int level) {
		if(ammo == null) {
			throw new IllegalStateException("Tried to register a null ammunition level!");
		}
		Item item = ammo.getItem();
		if(item == null) {
			throw new IllegalStateException("Tried to register an ammunition level with a null item!");
		}
		Map<Integer, Integer> levels = ammoLevels.get(item);
		if(levels == null) {
			levels = new HashMap();
			ammoLevels.put(item, levels);
		}
		if(levels.put(ammo.getItemDamage(), level) != null) {
			throw new IllegalStateException("Duplicate ammunition level registration: "
					+ item.getUnlocalizedName() + ":" + ammo.getItemDamage());
		}
	}

	public static int getGunLevel(Item gun) {
		Integer level = gunLevels.get(gun);
		return level != null ? level : DEFAULT_GUN_LEVEL;
	}

	public static int getGunLevel(ItemStack stack) {
		return stack == null ? -1 : getGunLevel(stack.getItem());
	}

	public static int getAmmoLevel(EnumAmmo ammo) {
		if(ammo == null) return UNASSIGNED_AMMO_LEVEL;
		return lookupAmmoLevel(ModItems.ammo_standard, ammo.ordinal());
	}

	public static int getAmmoLevel(EnumAmmoSecret ammo) {
		if(ammo == null) return UNASSIGNED_AMMO_LEVEL;
		return lookupAmmoLevel(ModItems.ammo_secret, ammo.ordinal());
	}

	public static int getAmmoLevel(ItemStack stack) {
		if(stack == null) return UNASSIGNED_AMMO_LEVEL;
		return lookupAmmoLevel(stack.getItem(), stack.getItemDamage());
	}

	public static int getAmmoLevel(ComparableStack ammo) {
		if(ammo == null) return UNASSIGNED_AMMO_LEVEL;
		return lookupAmmoLevel(ammo.item, ammo.meta);
	}

	private static int lookupAmmoLevel(Item item, int meta) {
		if(item == null) return UNASSIGNED_AMMO_LEVEL;
		Map<Integer, Integer> levels = ammoLevels.get(item);
		if(levels == null) return UNASSIGNED_AMMO_LEVEL;
		Integer level = levels.get(meta);
		return level != null ? level : UNASSIGNED_AMMO_LEVEL;
	}
}
