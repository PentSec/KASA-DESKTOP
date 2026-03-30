package com.tplinkra.common.pii;

import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class MaskSerializationStrategy implements PIISerializationStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f72446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f72447b;

    public static final class MaskSerializationStrategyBuilder {
        private MaskSerializationStrategyBuilder() {
        }
    }

    public Integer getFirst() {
        return Integer.valueOf(Utils.J(this.f72446a, 0));
    }

    public Integer getLast() {
        return Integer.valueOf(Utils.J(this.f72447b, 0));
    }
}
