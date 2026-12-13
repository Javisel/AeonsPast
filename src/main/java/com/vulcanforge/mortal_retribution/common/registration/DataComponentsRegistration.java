package com.vulcanforge.mortal_retribution.common.registration;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.items.data.ItemData;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.vulcanforge.mortal_retribution.common.items.data.ItemData.CODEC;

public class DataComponentsRegistration {
    public static final DeferredRegister.DataComponents REGISTRAR = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, MortalRetribution.MODID);


    public static final Supplier<DataComponentType<ItemData>> ITEM_DATA = REGISTRAR.registerComponentType(
            "item_data",
            builder -> builder
                    // The codec to read/write the data to disk
                    .persistent(CODEC)
                    // The codec to read/write the data across the network
                    .networkSynchronized(ItemData.BASIC_STREAM_CODEC)
    );


}
