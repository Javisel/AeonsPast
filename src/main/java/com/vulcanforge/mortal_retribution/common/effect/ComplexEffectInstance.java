package com.vulcanforge.mortal_retribution.common.effect;

import com.vulcanforge.mortal_retribution.common.utilities.StringKeys;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.ValueIOSerializable;

import java.util.UUID;

import static com.vulcanforge.mortal_retribution.common.utilities.StringKeys.DURATION;
import static com.vulcanforge.mortal_retribution.common.utilities.StringKeys.TICK_RATE;

public class ComplexEffectInstance implements ValueIOSerializable {

    private CompoundTag data;
    private UUID sourceUUID;

    public ComplexEffectInstance (LivingEntity applier, int durationIn) {


        sourceUUID=applier.getUUID();
        data.putInt(DURATION,durationIn);




    }

    public ComplexEffectInstance (LivingEntity applier, int durationIn, int tickrate) {


        sourceUUID=applier.getUUID();
        data.putInt(DURATION,durationIn);
        data.putInt(TICK_RATE,tickrate);



    }








    @Override
    public void serialize(ValueOutput output) {
        output.store("data", CompoundTag.CODEC, data);
        if (sourceUUID != null) {
            output.putString(StringKeys.SOURCE_UUID, sourceUUID.toString());
        }
    }

    @Override
    public void deserialize(ValueInput input) {
        this.data = input.read("data", CompoundTag.CODEC).orElse(new CompoundTag());
        this.sourceUUID = input.getString(StringKeys.SOURCE_UUID)
                .map(UUID::fromString)
                .orElse(null);
    }

    public int getDuration() {







        return data.getInt(DURATION).get();
    }

    public void setDuration(int durationIn) {



        data.putInt(DURATION,durationIn);




    }

    public UUID getSourceUUID() {


        return sourceUUID;
    }

    public int getTickRate() {



        return data.getInt("tick_rate").get();
    }




}
