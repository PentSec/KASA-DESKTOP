package com.tplink.libtapocameranetwork.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MotionDetectionInfo;", "", "wrappers", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;)V", "config", "Lcom/tplink/libtapocameranetwork/model/MotionDetectConfig;", "regions", "", "Lcom/tplink/libtapocameranetwork/model/MotionDetectRegion;", "(Lcom/tplink/libtapocameranetwork/model/MotionDetectConfig;Ljava/util/List;)V", "getConfig", "()Lcom/tplink/libtapocameranetwork/model/MotionDetectConfig;", "getRegions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MotionDetectionInfo {
    private final MotionDetectConfig config;
    private final List<MotionDetectRegion> regions;

    public MotionDetectionInfo(MotionDetectConfig motionDetectConfig, List<MotionDetectRegion> list) {
        this.config = motionDetectConfig;
        this.regions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MotionDetectionInfo copy$default(MotionDetectionInfo motionDetectionInfo, MotionDetectConfig motionDetectConfig, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            motionDetectConfig = motionDetectionInfo.config;
        }
        if ((i11 & 2) != 0) {
            list = motionDetectionInfo.regions;
        }
        return motionDetectionInfo.copy(motionDetectConfig, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MotionDetectConfig getConfig() {
        return this.config;
    }

    public final List<MotionDetectRegion> component2() {
        return this.regions;
    }

    public final MotionDetectionInfo copy(MotionDetectConfig config, List<MotionDetectRegion> regions) {
        return new MotionDetectionInfo(config, regions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MotionDetectionInfo)) {
            return false;
        }
        MotionDetectionInfo motionDetectionInfo = (MotionDetectionInfo) other;
        return j.c(this.config, motionDetectionInfo.config) && j.c(this.regions, motionDetectionInfo.regions);
    }

    public final MotionDetectConfig getConfig() {
        return this.config;
    }

    public final List<MotionDetectRegion> getRegions() {
        return this.regions;
    }

    public int hashCode() {
        MotionDetectConfig motionDetectConfig = this.config;
        int iHashCode = (motionDetectConfig == null ? 0 : motionDetectConfig.hashCode()) * 31;
        List<MotionDetectRegion> list = this.regions;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MotionDetectionInfo(config=" + this.config + ", regions=" + this.regions + ')';
    }

    public MotionDetectionInfo(Wrappers wrappers) {
        ArrayList arrayList;
        j.h(wrappers, "wrappers");
        MotionDetectConfig motionDetectConfig = (MotionDetectConfig) Model.typeCast(wrappers, MotionDetectConfig.class);
        List list = (List) Model.typeCast(wrappers, Module.MOTION_DETECTION, Section.REGION_INFO);
        if (list != null) {
            List list2 = list;
            arrayList = new ArrayList(s.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add((MotionDetectRegion) CollectionsKt___CollectionsKt.K(((Map) it.next()).values()));
            }
        } else {
            arrayList = null;
        }
        this(motionDetectConfig, arrayList);
    }
}
