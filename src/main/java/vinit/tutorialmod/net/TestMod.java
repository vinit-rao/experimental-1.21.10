package vinit.tutorialmod.net;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import vinit.tutorialmod.net.item.TntBowItem;

public class TestMod implements ModInitializer {
	public static final String MOD_ID = "testmod";

	public static final ResourceKey<Item> TNT_BOW_KEY = ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, "tnt_bow"));

	public static final Item TNT_BOW = new TntBowItem(new Item.Properties().setId(TNT_BOW_KEY).durability(384));

	@Override
	public void onInitialize() {
		Registry.register(BuiltInRegistries.ITEM, TNT_BOW_KEY, TNT_BOW);
		System.out.println("TestMod is initializing!");
	}
}