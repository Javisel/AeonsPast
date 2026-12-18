package com.vulcanforge.mortal_retribution.common.utilities;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;

public class Utiltiies {


    public Holder<Attribute> getAttributeFromString(Identifier attribute) {




        if (BuiltInRegistries.ATTRIBUTE.containsKey(attribute)) {



            return  BuiltInRegistries.ATTRIBUTE.get(attribute).get().getDelegate();



        } else {





            MortalRetribution.LOGGER.error("{} attribute is not present!", attribute);


        return null;
        }


    }


}
