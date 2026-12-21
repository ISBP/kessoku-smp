package xyz.pbsi.kessoku;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;


public class EndPortal implements Listener {

    @EventHandler
    public void onEndPortalLight(PlayerInteractEvent event)
    {
        Kessoku.getInstance().getLogger().info("0");
        if(event.getClickedBlock() == null) return;
        if(!(event.getClickedBlock().getType() == Material.END_PORTAL_FRAME && event.getAction().isRightClick())) return;
        double x = event.getClickedBlock().getLocation().getBlockX();
        double y = event.getClickedBlock().getLocation().getBlockY();
        double z = event.getClickedBlock().getLocation().getBlockZ();
        World world = event.getClickedBlock().getLocation().getWorld();
        if(new Location(world, x + 4 , y, z).getBlock().getType() == Material.END_PORTAL_FRAME)
        {
            int rowOffset = -2;
            for (int i = 0; i != 5; i++) {
                if(!(new Location(world, x + 4 , y, z + rowOffset).getBlock().getType() == Material.END_PORTAL_FRAME)) {
                    rowOffset = rowOffset + 1;
                    continue;
                }
                if(scanLine(event.getClickedBlock().getLocation(), true, ScanAxis.X, rowOffset)){
                    tooClose(event);
                    Kessoku.getInstance().getLogger().info("1");
                    return;
                }
                rowOffset = rowOffset + 1;
            }
        }
        if(new Location(world, x - 4 , y, z).getBlock().getType() == Material.END_PORTAL_FRAME)
        {
            int rowOffset = -2;
            for (int i = 0; i != 5; i++) {
                if(!(new Location(world, x - 4 , y, z + rowOffset).getBlock().getType() == Material.END_PORTAL_FRAME)) {
                    rowOffset = rowOffset + 1;
                    continue;
                }
                if(scanLine(event.getClickedBlock().getLocation(), false, ScanAxis.X, rowOffset)){
                    tooClose(event);
                    Kessoku.getInstance().getLogger().info("2");
                    return;
                }
                rowOffset = rowOffset + 1;
            }
        }
        if(new Location(world, x , y, z + 4).getBlock().getType() == Material.END_PORTAL_FRAME)
        {
            int rowOffset = -2;
            for (int i = 0; i != 5; i++) {
                if(!(new Location(world, x + rowOffset , y, z + 4).getBlock().getType() == Material.END_PORTAL_FRAME)) {
                    rowOffset = rowOffset + 1;
                    continue;
                }
                if(scanLine(event.getClickedBlock().getLocation(), true, ScanAxis.Z, rowOffset)){
                    tooClose(event);
                    Kessoku.getInstance().getLogger().info("3");

                    return;
                }
                rowOffset = rowOffset + 1;
            }
        }
        if(new Location(world, x , y, z - 4).getBlock().getType() == Material.END_PORTAL_FRAME)
        {
            int rowOffset = -2;
            for (int i = 0; i != 5; i++) {
                if(!(new Location(world, x + rowOffset , y, z - 4).getBlock().getType() == Material.END_PORTAL_FRAME)) {
                    rowOffset = rowOffset + 1;
                    continue;
                }
                if(scanLine(event.getClickedBlock().getLocation(), false, ScanAxis.Z, rowOffset)){
                    tooClose(event);
                    Kessoku.getInstance().getLogger().info("4");
                    return;
                }
                rowOffset = rowOffset + 1;
            }
        }



    }


    /**
     * Scans a row of blocks to check if it's clear
     * @param location The starting location
     * @param positive Whether to scan forward or backward on the axis being scanned
     * @param axis The axis to scan on
     * @param rowOffset The row to scan on offset from the original location
     * @return Whether there's any blocks in a row being scanned
     */
    private boolean scanLine(Location location, boolean positive, ScanAxis axis, int rowOffset)
    {
        int offsetBy;
        if(positive){
            offsetBy = 1;
        }
        else{
            offsetBy = -1;
        }
        if(axis == ScanAxis.X)
        {
            Location tempLoc;
            tempLoc = location;
            tempLoc.setZ(location.getZ() + rowOffset);
            for (int i = 0; i < 3; i++) {
                tempLoc.setX(location.getX() + offsetBy);
                if(tempLoc.getBlock().getType() != Material.AIR && tempLoc.getBlock().getType() != Material.END_PORTAL_FRAME)
                {
                    return true;
                }

            }
        }
        else{
            Location tempLoc;
            tempLoc = location;
            tempLoc.setX(location.getX() + rowOffset);
            for (int i = 0; i < 3; i++) {
                tempLoc.setZ(location.getZ() + offsetBy);
                Kessoku.getInstance().getLogger().info(String.valueOf(location.getZ()));
                if(tempLoc.getBlock().getType() != Material.AIR && tempLoc.getBlock().getType() != Material.END_PORTAL_FRAME)
                    {
                        return true;
                    }
            }
        }
        return false;
    }

    private void tooClose(PlayerInteractEvent event)
    {
        if(event.getPlayer().isOp()) return;
        event.setCancelled(true);
        if(event.getHand() == EquipmentSlot.OFF_HAND) return;
        event.getPlayer().sendMessage("§8[§cAnti Dupe§8] §cAn item was detected within an §4End Portal§c!");

    }

    private enum ScanAxis{
        Z,
        X
    }
}
