package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;

/* JADX INFO: loaded from: classes6.dex */
public enum ExpansionStrategy {
    REPEAT,
    STRETCH;

    public static final class ExpansionStrategyDeserializer implements g<ExpansionStrategy> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public ExpansionStrategy deserialize(h hVar, java.lang.reflect.Type type, f fVar) throws JsonParseException {
            try {
                return ExpansionStrategy.valueOf(hVar.j().toUpperCase());
            } catch (Exception e11) {
                throw new IllegalArgumentException(e11);
            }
        }
    }
}
