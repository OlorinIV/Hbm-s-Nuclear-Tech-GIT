package com.hbm.blocks.machine.albion;

import java.util.List;

import com.hbm.blocks.BlockDummyable;
import com.hbm.blocks.ITooltipProvider;
import com.hbm.inventory.fluid.FluidType;
import com.hbm.items.machine.IItemFluidIdentifier;
import com.hbm.items.machine.ItemFluidIDMulti;
import com.hbm.lib.RefStrings;
import com.hbm.main.MainRegistry;
import com.hbm.tileentity.TileEntityProxyCombo;
import com.hbm.tileentity.machine.albion.TileEntityPASource;

import cpw.mods.fml.common.network.internal.FMLNetworkHandler;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

public class BlockPASource extends BlockDummyable implements ITooltipProvider {

	public BlockPASource() {
		super(Material.iron);
		this.setCreativeTab(MainRegistry.machineTab);
		this.setBlockTextureName(RefStrings.MODID + ":block_steel");
	}

	@Override
	public TileEntity createNewTileEntity(World world, int meta) {
		if(meta >= 12) return new TileEntityPASource();
		if(meta >= 6) return new TileEntityProxyCombo().inventory().power().fluid();
		return null;
	}

	@Override
	public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int side, float hitX, float hitY, float hitZ) {
        
        if (!world.isRemote) {
            
            int[] pos = this.findCore(world, x, y, z);
            if (pos==null) return false;
            
            if (player.isSneaking()) {
                TileEntityPASource pa = (TileEntityPASource) world.getTileEntity(pos[0], pos[1], pos[2]);
                
                if (pa != null) {
                    if (player.getHeldItem() != null && player.getHeldItem().getItem() instanceof IItemFluidIdentifier) {
                        FluidType type = ((IItemFluidIdentifier) player.getHeldItem().getItem()).getType(world, pos[0], pos[1], pos[2], player.getHeldItem());
                        
                        if (pa.setCoolantRC(type)) {
                            pa.markDirty();
                            ItemFluidIDMulti.chatOnChangeType(player, "chat.pa_source.abbr", type);
                        }
                        return true;
                    }
                }
            } else {
                FMLNetworkHandler.openGui(player, MainRegistry.instance, side, world, pos[0], pos[1], pos[2]);
            }
            
        }
        return true;
    }

	@Override public int[] getDimensions() { return new int[] {1, 1, 1, 1, 4, 4}; }
	@Override public int getOffset() { return 0; }
	@Override public int getHeightOffset() { return 1; }
	@Override
	public int[][] getAllPorts(ForgeDirection dir) {
		return rotatePorts(new int[][] {
			{4, 0, 0, ForgeDirection.EAST.ordinal()},
			{0, 0, 1, ForgeDirection.SOUTH.ordinal()},
			{2, 0, 1, ForgeDirection.SOUTH.ordinal()},
			{-2, 0, 1, ForgeDirection.SOUTH.ordinal()},
			{0, 0, -1, ForgeDirection.NORTH.ordinal()},
			{2, 0, -1, ForgeDirection.NORTH.ordinal()},
			{-2, 0, -1, ForgeDirection.NORTH.ordinal()},
			{0, -1, 0, ForgeDirection.DOWN.ordinal()},
			{2, -1, 0, ForgeDirection.DOWN.ordinal()},
			{-2, -1, 0, ForgeDirection.DOWN.ordinal()}
		}, dir);
	}
	@Override
	public double[][] getAABBExtras() {
		return new double[][] {
			{0.9, 0.1, -0.4, 0.4, -4.5, -4.5}
		};
	}
	@Override
	public void fillSpace(World world, int x, int y, int z, ForgeDirection dir, int o) {
		super.fillSpace(world, x, y, z, dir, o);

		for(int[] offset : getAllPorts(dir)) {
			this.makeExtra(world, x + offset[0], y + offset[1], z + offset[2]);
		}
	}

	@Override
	public void addInformation(ItemStack stack, EntityPlayer player, List list, boolean ext) {
		addStandardInfo(stack, player, list, ext);
	}
}
