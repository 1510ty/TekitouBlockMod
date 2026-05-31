package com.mc1510ty.tekitoublockmod;

import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

@Mod(Main.MODID)
public class Main {
    public static final String MODID = "tekitoublockmod";
    private static final Logger LOGGER = LogUtils.getLogger();

    // これから増えるアイテムやブロックを登録するための「予約リスト」
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // 最強の食べ物を追加
    public static final RegistryObject<Item> super_cooked_beef = ITEMS.register("super_cooked_beef", () -> new Item(new Item.Properties()
            .food(new FoodProperties.Builder()
                    .alwaysEat()       // 満腹でも食べられる
                    .nutrition(20)     // 満腹度を20回復（MAX）
                    .saturationMod(20f) // 隠し満腹度もMAX
                    .build())));

    // あなた専用のクリエイティブタブの定義（ここにアイテムを並べていく）
    public static final RegistryObject<CreativeModeTab> MOD_TAB = CREATIVE_MODE_TABS.register("mod_tab", () -> CreativeModeTab.builder()
            .title(net.minecraft.network.chat.Component.translatable("itemGroup.tekitoublockmod_tab"))
            .icon(() -> super_cooked_beef.get().getDefaultInstance()) // タブのアイコンもこれにする
            .displayItems((parameters, output) -> {
                output.accept(super_cooked_beef.get()); // タブにこのアイテムを追加
            }).build());

    public Main(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        // 各レジストリ（予約リスト）をForgeに登録
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}