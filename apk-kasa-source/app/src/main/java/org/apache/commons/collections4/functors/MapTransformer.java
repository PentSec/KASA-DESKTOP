package org.apache.commons.collections4.functors;

import java.io.Serializable;
import java.util.Map;
import zg0.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class MapTransformer<I, O> implements d0<I, O>, Serializable {
    private static final long serialVersionUID = 862391807045468939L;
    private final Map<? super I, ? extends O> iMap;

    private MapTransformer(Map<? super I, ? extends O> map) {
        this.iMap = map;
    }

    public static <I, O> d0<I, O> mapTransformer(Map<? super I, ? extends O> map) {
        return map == null ? ConstantTransformer.nullTransformer() : new MapTransformer(map);
    }

    public Map<? super I, ? extends O> getMap() {
        return this.iMap;
    }

    @Override // zg0.d0
    public O transform(I i11) {
        return this.iMap.get(i11);
    }
}
