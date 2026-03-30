package com.tplink.iot.Utils;

import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.iot.Utils.f, reason: from toString */
/* JADX INFO: compiled from: CameraLiveConfigManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012$\b\u0002\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u000ej\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR3\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u000ej\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\t\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/Utils/f;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Z", "getSingleScreen", "()Z", "singleScreen", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "b", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "mapping", "<init>", "(ZLjava/util/HashMap;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
final /* data */ class CameraLiveConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean singleScreen;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final HashMap<String, Integer> mapping;

    public CameraLiveConfig() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public final HashMap<String, Integer> a() {
        return this.mapping;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraLiveConfig)) {
            return false;
        }
        CameraLiveConfig cameraLiveConfig = (CameraLiveConfig) other;
        return this.singleScreen == cameraLiveConfig.singleScreen && kotlin.jvm.internal.j.c(this.mapping, cameraLiveConfig.mapping);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z11 = this.singleScreen;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        return (r02 * 31) + this.mapping.hashCode();
    }

    public String toString() {
        return "CameraLiveConfig(singleScreen=" + this.singleScreen + ", mapping=" + this.mapping + ')';
    }

    public CameraLiveConfig(boolean z11, HashMap<String, Integer> mapping) {
        kotlin.jvm.internal.j.h(mapping, "mapping");
        this.singleScreen = z11;
        this.mapping = mapping;
    }

    public /* synthetic */ CameraLiveConfig(boolean z11, HashMap map, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? true : z11, (i11 & 2) != 0 ? new HashMap() : map);
    }
}
