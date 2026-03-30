package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackages;", "", "page", "", "pageSize", "total", "data", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackage;", "(IIILjava/util/List;)V", "getData", "()Ljava/util/List;", "getPage", "()I", "getPageSize", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VoicePackages {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<VoicePackage> data;
    private final int page;
    private final int pageSize;
    private final int total;

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackages$Companion;", "", "()V", "createFromCloudModel", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackages;", "voicePackages", "Lcom/tplink/iot/cloud/bean/robot/VoicePackages;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final VoicePackages createFromCloudModel(com.tplink.iot.cloud.bean.robot.VoicePackages voicePackages) {
            ArrayList arrayList;
            j.h(voicePackages, "voicePackages");
            int page = voicePackages.getPage();
            int pageSize = voicePackages.getPageSize();
            int total = voicePackages.getTotal();
            List<com.tplink.iot.cloud.bean.robot.VoicePackage> data = voicePackages.getData();
            if (data != null) {
                List<com.tplink.iot.cloud.bean.robot.VoicePackage> list = data;
                arrayList = new ArrayList(s.s(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(VoicePackage.INSTANCE.createFromCloudModel((com.tplink.iot.cloud.bean.robot.VoicePackage) it.next()));
                }
            } else {
                arrayList = null;
            }
            return new VoicePackages(page, pageSize, total, arrayList);
        }

        private Companion() {
        }
    }

    public VoicePackages(int i11, int i12, int i13, List<VoicePackage> list) {
        this.page = i11;
        this.pageSize = i12;
        this.total = i13;
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoicePackages copy$default(VoicePackages voicePackages, int i11, int i12, int i13, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = voicePackages.page;
        }
        if ((i14 & 2) != 0) {
            i12 = voicePackages.pageSize;
        }
        if ((i14 & 4) != 0) {
            i13 = voicePackages.total;
        }
        if ((i14 & 8) != 0) {
            list = voicePackages.data;
        }
        return voicePackages.copy(i11, i12, i13, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public final List<VoicePackage> component4() {
        return this.data;
    }

    public final VoicePackages copy(int page, int pageSize, int total, List<VoicePackage> data) {
        return new VoicePackages(page, pageSize, total, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoicePackages)) {
            return false;
        }
        VoicePackages voicePackages = (VoicePackages) other;
        return this.page == voicePackages.page && this.pageSize == voicePackages.pageSize && this.total == voicePackages.total && j.c(this.data, voicePackages.data);
    }

    public final List<VoicePackage> getData() {
        return this.data;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.page) * 31) + Integer.hashCode(this.pageSize)) * 31) + Integer.hashCode(this.total)) * 31;
        List<VoicePackage> list = this.data;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "VoicePackages(page=" + this.page + ", pageSize=" + this.pageSize + ", total=" + this.total + ", data=" + this.data + ')';
    }
}
