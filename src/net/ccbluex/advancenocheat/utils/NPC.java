package net.ccbluex.advancenocheat.utils;

import java.util.List;
import java.util.UUID;

import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.DataWatcher;
import net.minecraft.server.v1_8_R3.ItemStack;
import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutAnimation;
import net.minecraft.server.v1_8_R3.PacketPlayOutBed;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntity.PacketPlayOutEntityLook;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityHeadRotation;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityStatus;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityTeleport;
import net.minecraft.server.v1_8_R3.PacketPlayOutNamedEntitySpawn;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerInfo;
import net.minecraft.server.v1_8_R3.WorldSettings.EnumGamemode;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftChatMessage;
import org.bukkit.entity.Player;

import com.mojang.authlib.GameProfile;

public class NPC extends Reflections {
	
	private int entityID;
	private Location location;
	private GameProfile gameProfile;
	private Player player;
	
	
	public NPC(String name, Location location) {
		entityID = (int)Math.ceil(Math.random() * 1000) + 2000;
		gameProfile = new GameProfile(UUID.randomUUID(), name);
		this.location = location;
	}
	
	public NPC(String name, Location location, Player player) {
		this.entityID = (int)Math.ceil(Math.random() * 1000) + 2000;
		this.gameProfile = new GameProfile(UUID.randomUUID(), name);
		this.location = location;
		this.player = player;
	}
	
	/**
	 * @return the gameProfile
	 */
	public GameProfile getGameProfile() {
		return gameProfile;
	}
	
	/**
	 * @return the entityID
	 */
	public int getEntityID() {
		return entityID;
	}
	
	/**
	 * @return the location
	 */
	public Location getLocation() {
		return location;
	}
	
	/**
	 * @return the player
	 */
	public Player getPlayer() {
		return player;
	}
	
	public void spawn() {
		PacketPlayOutNamedEntitySpawn packetPlayOutNamedEntitySpawn = new PacketPlayOutNamedEntitySpawn();
		
		setValue(packetPlayOutNamedEntitySpawn, "a", entityID);
		setValue(packetPlayOutNamedEntitySpawn, "b", gameProfile.getId());
		setValue(packetPlayOutNamedEntitySpawn, "c", (int)MathHelper.floor(location.getX() * 32.0D));
		setValue(packetPlayOutNamedEntitySpawn, "d", (int)MathHelper.floor(location.getY() * 32.0D));
		setValue(packetPlayOutNamedEntitySpawn, "e", (int)MathHelper.floor(location.getZ() * 32.0D));
		setValue(packetPlayOutNamedEntitySpawn, "f", (byte) ((int) (location.getYaw() * 256.0F / 360.0F)));
		setValue(packetPlayOutNamedEntitySpawn, "g", (byte) ((int) (location.getPitch() * 256.0F / 360.0F)));
		setValue(packetPlayOutNamedEntitySpawn, "h", 0);
		DataWatcher dataWatcher = new DataWatcher(null);
		dataWatcher.a(6, (float)20);
		dataWatcher.a(10, (byte)127);
		setValue(packetPlayOutNamedEntitySpawn, "i", dataWatcher);
		
		PacketPlayOutPlayerInfo packetPlayOutPlayerInfo = new PacketPlayOutPlayerInfo();
		PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData = packetPlayOutPlayerInfo.new PlayerInfoData(gameProfile, 1, EnumGamemode.NOT_SET, CraftChatMessage.fromString(gameProfile.getName())[0]);
		@SuppressWarnings("unchecked")
		List<PacketPlayOutPlayerInfo.PlayerInfoData> players = (List<PacketPlayOutPlayerInfo.PlayerInfoData>) getValue(packetPlayOutPlayerInfo, "b");
		players.add(playerInfoData);
		
		setValue(packetPlayOutPlayerInfo, "a", PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER);
		setValue(packetPlayOutPlayerInfo, "b", players);
		
		this.sendPacket(packetPlayOutPlayerInfo);
		this.sendPacket(packetPlayOutNamedEntitySpawn);
	}
	
	public void destroy() {
		PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(new int[] {entityID});
		
		PacketPlayOutPlayerInfo packetPlayOutPlayerInfo = new PacketPlayOutPlayerInfo();
		PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData = packetPlayOutPlayerInfo.new PlayerInfoData(gameProfile, 1, EnumGamemode.NOT_SET, CraftChatMessage.fromString(gameProfile.getName())[0]);
		@SuppressWarnings("unchecked")
		List<PacketPlayOutPlayerInfo.PlayerInfoData> players = (List<PacketPlayOutPlayerInfo.PlayerInfoData>) getValue(packetPlayOutPlayerInfo, "b");
		players.add(playerInfoData);
		
		setValue(packetPlayOutPlayerInfo, "a", PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER);
		setValue(packetPlayOutPlayerInfo, "b", players);
		
		this.sendPacket(packetPlayOutPlayerInfo);
		this.sendPacket(packetPlayOutEntityDestroy);
	}
	
	public void teleport(Location location) {
		PacketPlayOutEntityTeleport packet = new PacketPlayOutEntityTeleport();
		setValue(packet, "a", entityID);
		setValue(packet, "b", getFixLocation(location.getX()));
		setValue(packet, "c", getFixLocation(location.getY()));
		setValue(packet, "d", getFixLocation(location.getZ()));
		setValue(packet, "e", getFixRotation(location.getYaw()));
		setValue(packet, "f", getFixRotation(location.getPitch()));

		sendPacket(packet);
		headRotation(location.getYaw(), location.getPitch());
		this.location = location.clone();
	}
	
	public void headRotation(float yaw,float pitch) {
		PacketPlayOutEntityLook packet = new PacketPlayOutEntityLook(entityID, getFixRotation(yaw), getFixRotation(pitch), true);
		PacketPlayOutEntityHeadRotation packetHead = new PacketPlayOutEntityHeadRotation();
		setValue(packetHead, "a", entityID);
		setValue(packetHead, "b", getFixRotation(yaw));

		sendPacket(packet);
		sendPacket(packetHead);
	}
	
	public void animation(int animation) {
		PacketPlayOutAnimation packet = new PacketPlayOutAnimation();
		setValue(packet, "a", entityID);
		setValue(packet, "b", (byte)animation);
		sendPacket(packet);
	}
	
	public void status(int status) {
		PacketPlayOutEntityStatus packet = new PacketPlayOutEntityStatus();
		setValue(packet, "a", entityID);
		setValue(packet, "b", (byte) status);
		sendPacket(packet);
	}
	
	public void equip(int slot, ItemStack itemstack) {
		PacketPlayOutEntityEquipment packet = new PacketPlayOutEntityEquipment();
		setValue(packet, "a", entityID);
		setValue(packet, "b", slot);
		setValue(packet, "c", itemstack);
		sendPacket(packet);
	}
	
	@SuppressWarnings("deprecation")
	public void sleep(boolean state) {
		if(state) {
			Location bedLocation = new Location(location.getWorld(), 1, 1, 1);
			PacketPlayOutBed packet = new PacketPlayOutBed();
			setValue(packet, "a", entityID);
			setValue(packet, "b", new BlockPosition(bedLocation.getX(), bedLocation.getY(), bedLocation.getZ()));
			
			for(Player pl : Bukkit.getOnlinePlayers())
				pl.sendBlockChange(bedLocation, Material.BED_BLOCK, (byte)0);

			sendPacket(packet);
			teleport(location.clone().add(0,0.3,0));
		}else{
			animation(2);
			teleport(location.clone().subtract(0,0.3,0));
		}
	}
	
	public int getFixLocation(double pos) {
		return (int)MathHelper.floor(pos * 32.0D);
	}
	
	public byte getFixRotation(float rotation) {
		return (byte) ((int) (rotation * 256.0F / 360.0F));
	}
	
	/**
	 * Send a packet
	 */
	@Override
	public void sendPacket(Packet<?> packet) {
		if(player == null)
			for(Player player : Bukkit.getOnlinePlayers())
				sendPacket(packet, player);
		else
			sendPacket(packet, player);
	}
}