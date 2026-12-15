package com.vulcanforge.mortal_retribution.common.entities;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;

import java.util.ArrayList;

import static com.vulcanforge.mortal_retribution.common.utilities.StringKeys.BASE;

public class EntityEngine {


    public static void initEntity(LivingEntity entity) {


        MobData data = MobDataLoader.getByEntity(entity);


        if (data == null) {

         //   MortalRetribution.LOGGER.error("{} has no entity data profile!", entity.getType().toString());
            return;
        } else {
            //TODO proper leveling
            int level = 1;

            for (EntityStatData statData : data.statData()) {


                String function = statData.function();

                if (function.equalsIgnoreCase(BASE)) {

                    Holder<Attribute> attributeHolder = null;


                    if (BuiltInRegistries.ATTRIBUTE.containsKey(statData.attribute())) {


                        attributeHolder = BuiltInRegistries.ATTRIBUTE.get(statData.attribute()).get().getDelegate();


                    } else {


                        MortalRetribution.LOGGER.error("{} attribute is not present!", statData.attribute());


                    }

                    double calculatedvalue = statData.value() + (statData.scaling() * level);

                    if (entity.getAttribute(attributeHolder) == null) {


                        ArrayList<AttributeInstance.Packed> atts = new ArrayList<>();

                        atts.add(new AttributeInstance.Packed(attributeHolder, calculatedvalue, new ArrayList<>()));

                        if (atts.getFirst() == null) {

                            System.out.println("Null first atts of  " + attributeHolder.getRegisteredName());



                        }
                        entity.getAttributes().apply(atts);


                    } else {

                        entity.getAttribute(attributeHolder).setBaseValue(calculatedvalue);



                    }


                }


            }

            entity.setHealth(entity.getMaxHealth());

        }


    }


}
