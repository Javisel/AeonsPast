package com.vulcanforge.mortal_retribution.common.registration;

import com.vulcanforge.mortal_retribution.common.items.weapons.HadesBident;
import com.vulcanforge.mortal_retribution.common.items.weapons.ZeusLightningBolt;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.vulcanforge.mortal_retribution.MortalRetribution.MODID;

public class ItemRegistration {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<ZeusLightningBolt> ZEUS_LIGHTNING_BOLT = ITEMS.register("zeus_lightning_bolt",ZeusLightningBolt::new);

    public static final DeferredItem<HadesBident> HADES_BIDENT = ITEMS.register("hades_bident", HadesBident::new);



}
