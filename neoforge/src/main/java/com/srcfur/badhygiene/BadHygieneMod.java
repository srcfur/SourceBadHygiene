package com.srcfur.badhygiene;


import com.srcfur.badhygiene.attribute.BadHygieneNFAttributes;
import com.srcfur.badhygiene.block.entity.BadHygieneBlockEntities;
import com.srcfur.badhygiene.block.entity.SepticFurnaceBlockEntity;
import com.srcfur.badhygiene.effect.BadHygieneNFEffects;
import com.srcfur.badhygiene.energy.NeoEnergyAdapter;
import com.srcfur.srclib.utility.BlockEntityHelper;
import com.srcfur.srclib.utility.GenericHelper;
import com.srcfur.srclib.utility.NeoforgeHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.players.PlayerList;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(BadHygieneConstants.MOD_ID)
public class BadHygieneMod {
    public BadHygieneMod(IEventBus eventBus) {

        // This method is invoked by the NeoForge mod loader when it is ready
        // to load your mod. You can access NeoForge and Common code in this
        // project.

        // Use NeoForge to bootstrap the Common mod.
        BadHygieneConstants.LOG.info("Hello NeoForge world!");

        BadHygieneCommon.init();
        eventBus.register(this);

        eventBus.register(BadHygieneNFAttributes.class);
        eventBus.register(BadHygieneNFEffects.class);

        NeoForge.EVENT_BUS.addListener(BadHygieneMod::ServerTick);
    }

    @SubscribeEvent
    public void RegistrationBridge(RegisterEvent event){
        event.register(BuiltInRegistries.BLOCK.key(),
                _->{
                    BadHygieneCommon.register();
                    GenericHelper.registerClass(BadHygieneBlockEntities.class, BlockEntityHelper.class, NeoforgeHelper::registerBlockEntity);
                });
    }
    @SubscribeEvent
    public void RegisterCapabilities(RegisterCapabilitiesEvent event){
        event.registerBlockEntity(Capabilities.Energy.BLOCK, BadHygieneBlockEntities.SepticFurnace.getType(), (be, side)->{
            var storage = be.energyStorage;
            return storage == null ? null : new NeoEnergyAdapter(storage);
        });
    }
    public static void ServerTick(ServerTickEvent.Pre event){
        PlayerList players = event.getServer().getPlayerList();
        for(int i = 0; i < players.getPlayerCount(); i++){
            BadHygieneCommon.API.serverTick(players.getPlayers().get(i));
        }
    }
}