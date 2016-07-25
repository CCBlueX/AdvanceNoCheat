/**
 * 
 */
package net.ccbluex.advancenocheat.command;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import net.ccbluex.advancenocheat.AdvanceNoCheat;
import net.ccbluex.advancenocheat.config.ANCConfiguration;
import net.ccbluex.advancenocheat.config.configs.MessageConfiguration;
import net.ccbluex.advancenocheat.database.UserDatabase;
import net.ccbluex.advancenocheat.module.Module;
import net.ccbluex.advancenocheat.utils.Format;

/**
 * @author Izuna Seikatsu
 *
 */
public class ANCCommand implements CommandExecutor, Listener {
	
	/**
	 * 
	 */
	public ANCCommand() {
		Bukkit.getPluginManager().registerEvents(this, AdvanceNoCheat.advanceNoCheat);
	}

	/* (non-Javadoc)
	 * @see org.bukkit.command.CommandExecutor#onCommand(org.bukkit.command.CommandSender, org.bukkit.command.Command, java.lang.String, java.lang.String[])
	 */
	@Override
	public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
		MessageConfiguration messageConfiguration = AdvanceNoCheat.advanceNoCheat.messageConfiguration;
		
		if(sender.hasPermission("ANC.anccommand") || sender.hasPermission("ANC.admin")) {
			if(args.length > 0) {
				if(args[0].equalsIgnoreCase("info")) {
					if(sender instanceof Player) {
						Player player = (Player) sender;
						if(args.length > 1) {
							Player player2 = Bukkit.getPlayer(args[1]);
							if(player2 != null) {
								Inventory inventory = Bukkit.createInventory(null, 54, AdvanceNoCheat.PREFIX + " | " + player2.getName());
								for(Module module : AdvanceNoCheat.advanceNoCheat.moduleManager.modules) {
									List<String> lore = new ArrayList<>();
									UserDatabase database = AdvanceNoCheat.advanceNoCheat.userDatabase;
									lore.add("Detects: " + database.getDetects(player.getUniqueId(), module));
									lore.add("Kicks: " + database.getKicks(player.getUniqueId(), module));
									inventory.addItem(createItemStack(Material.COAL_BLOCK, module.getHack(), lore));
								}
								
								for(int i = 0; i < inventory.getSize(); i++) {
									if(inventory.getItem(i) == null) {
										@SuppressWarnings("deprecation")
										ItemStack darkGlass = new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 0, (byte) 15);
										ItemMeta darkGlassMeta = darkGlass.getItemMeta();
										darkGlassMeta.setDisplayName("§f");
										darkGlass.setItemMeta(darkGlassMeta);
										inventory.setItem(i, darkGlass);
									}
								}
								player.openInventory(inventory);
								sender.sendMessage(AdvanceNoCheat.PREFIX + messageConfiguration.getMessage("OpenMenu"));
							}else
								sender.sendMessage(AdvanceNoCheat.PREFIX + messageConfiguration.getMessage("PlayerNotFound", new Format("{player}", args[1])));
						}else
							sender.sendMessage(AdvanceNoCheat.PREFIX + "/anc info <Spieler>");
					}else
						sender.sendMessage(AdvanceNoCheat.PREFIX + messageConfiguration.getMessage("YouMustBeAPlayer"));
					return true;
				}
				
				if(args[0].equalsIgnoreCase("modules")) {
					if(sender instanceof Player) {
						Player player = (Player) sender;
						player.openInventory(getModuleMenu());
						sender.sendMessage(AdvanceNoCheat.PREFIX + messageConfiguration.getMessage("OpenMenu"));
					}else
						sender.sendMessage(AdvanceNoCheat.PREFIX + messageConfiguration.getMessage("YouMustBeAPlayer"));
					return true;
				}
				
				if(args[0].equalsIgnoreCase("reload")) {
					sender.sendMessage(AdvanceNoCheat.PREFIX + messageConfiguration.getMessage("StartReloadingConfigs"));
					AdvanceNoCheat.advanceNoCheat.settingsConfiguration.reload();
					sender.sendMessage(AdvanceNoCheat.PREFIX + messageConfiguration.getMessage("StopReloadingConfigs"));
					return true;
				}
				
			}
			
			sender.sendMessage(AdvanceNoCheat.PREFIX + "/anc <info/modules/reload>");
		}else
			sender.sendMessage(AdvanceNoCheat.PREFIX + messageConfiguration.getMessage("NoPermissions"));
		return true;
	}
	
	@EventHandler
	public void onInvClick(InventoryClickEvent e) {
		Inventory inventory = e.getInventory();
		HumanEntity humanEntity = e.getWhoClicked();
		if(inventory.getName().startsWith(AdvanceNoCheat.PREFIX))
			e.setCancelled(true);
		
		if(inventory.getName().equalsIgnoreCase(AdvanceNoCheat.PREFIX + " | MODULES")) {
			if(e.getCurrentItem() == null)
				return;
			String displayName = e.getCurrentItem().getItemMeta().getDisplayName();
			if(displayName == null)
				return;
			Module module = AdvanceNoCheat.advanceNoCheat.moduleManager.getModule(displayName);
			if(module == null)
				return;
			Inventory ModuleConfigurationMenu = Bukkit.createInventory(null, InventoryType.HOPPER, AdvanceNoCheat.PREFIX + " | MODULE CONFIGURATION");
			
			ItemStack moduleItemStack = new ItemStack(Material.NAME_TAG);
			ItemMeta moduleItemMeta = moduleItemStack.getItemMeta();
			moduleItemMeta.setDisplayName(module.getName());
			moduleItemStack.setItemMeta(moduleItemMeta);
			ModuleConfigurationMenu.setItem(0, moduleItemStack);
			
			
			ItemStack toggleButtonItemStack = new ItemStack(Material.STONE_BUTTON);
			ItemMeta toggleButtonItemMeta = toggleButtonItemStack.getItemMeta();
			toggleButtonItemMeta.setDisplayName((module.isToggled() ? "§a" : "§c") + "Toggle");
			toggleButtonItemStack.setItemMeta(toggleButtonItemMeta);
			ModuleConfigurationMenu.setItem(2, toggleButtonItemStack);
			
			ItemStack backButtonItemStack = new ItemStack(Material.SLIME_BALL);
			ItemMeta backButtonItemMeta = backButtonItemStack.getItemMeta();
			backButtonItemMeta.setDisplayName("§cBack");
			backButtonItemStack.setItemMeta(backButtonItemMeta);
			ModuleConfigurationMenu.setItem(4, backButtonItemStack);
			
			for(int i = 0; i < ModuleConfigurationMenu.getSize(); i++) {
				if(ModuleConfigurationMenu.getItem(i) == null) {
					@SuppressWarnings("deprecation")
					ItemStack darkGlass = new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 0, (byte) 15);
					ItemMeta darkGlassMeta = darkGlass.getItemMeta();
					darkGlassMeta.setDisplayName("§f");
					darkGlass.setItemMeta(darkGlassMeta);
					ModuleConfigurationMenu.setItem(i, darkGlass);
				}
			}
			
			humanEntity.openInventory(ModuleConfigurationMenu);
		}
		
		if(inventory.getName().equalsIgnoreCase(AdvanceNoCheat.PREFIX + " | MODULE CONFIGURATION")) {
			if(e.getInventory().getItem(0) == null)
				return;
			String moduleName = e.getInventory().getItem(0).getItemMeta().getDisplayName();
			if(moduleName == null)
				return;
			Module module = AdvanceNoCheat.advanceNoCheat.moduleManager.getModule(moduleName);
			if(module == null)
				return;
			
			if(e.getCurrentItem() == null)
				return;
			
			ItemStack clickedItem = e.getCurrentItem();
			if(e.getSlot() == 2) {
				ANCConfiguration configuration = AdvanceNoCheat.advanceNoCheat.settingsConfiguration;
				configuration.getConfiguration().set("modules." + module.getName() + ".toggled", !module.isToggled());
				configuration.save();
				ItemMeta itemMeta = clickedItem.getItemMeta();
				itemMeta.setDisplayName((module.isToggled() ? "§a" : "§c") + "Toggle");
				clickedItem.setItemMeta(itemMeta);
				inventory.setItem(e.getSlot(), clickedItem);
			}
			
			if(e.getSlot() == 4) {
				humanEntity.openInventory(getModuleMenu());
			}
		}
	}
	
	private Inventory getModuleMenu() {
		Inventory inventory = Bukkit.createInventory(null, 54, AdvanceNoCheat.PREFIX + " | MODULES");
		for(Module module : AdvanceNoCheat.advanceNoCheat.moduleManager.modules) {
			List<String> lore = new ArrayList<>();
			lore.add("Toggled: " + module.isToggled());
			lore.add("Working: " + module.isWorking());
			inventory.addItem(createItemStack(module.isToggled() && module.isWorking() ? Material.GLOWSTONE_DUST : Material.SULPHUR, module.getHack(), lore));
		}
		
		for(int i = 0; i < inventory.getSize(); i++) {
			if(inventory.getItem(i) == null) {
				@SuppressWarnings("deprecation")
				ItemStack darkGlass = new ItemStack(Material.STAINED_GLASS_PANE, 1, (short) 0, (byte) 15);
				ItemMeta darkGlassMeta = darkGlass.getItemMeta();
				darkGlassMeta.setDisplayName("§f");
				darkGlass.setItemMeta(darkGlassMeta);
				inventory.setItem(i, darkGlass);
			}
		}
		return inventory;
	}
	
	private ItemStack createItemStack(Material material, String displayName, List<String> lore) {
		ItemStack itemStack = new ItemStack(material);
		ItemMeta itemMeta = itemStack.getItemMeta();
		itemMeta.setDisplayName(displayName);
		itemMeta.setLore(lore);
		itemStack.setItemMeta(itemMeta);
		return itemStack;
	}
}