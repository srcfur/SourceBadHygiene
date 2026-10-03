package com.srcfur.badhygiene.component;

import com.mojang.serialization.Codec;
import com.srcfur.badhygiene.BadHygieneConstants;
import com.srcfur.srclib.utility.DataComponentHelper;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public class BadHygieneDataComponents {
    public static DataComponentHelper<Boolean> Soiled = createHelper("soiled", ()->
            new DataComponentType.Builder<Boolean>()
                    .persistent(Codec.BOOL)
                    .networkSynchronized(ByteBufCodecs.BOOL)
                    .build());
    private static <T> DataComponentHelper<T> createHelper(String name, Supplier<DataComponentType<T>> supplier){
        return new DataComponentHelper<>(Identifier.fromNamespaceAndPath(BadHygieneConstants.MOD_ID, name), supplier);
    }
}
