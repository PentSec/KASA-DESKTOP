package pq;

import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterBindFabric;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MatterBindPlatformItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lpq/a;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterBindFabric;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterBindFabric;", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterBindFabric;", "bindFabric", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "vendorDisplayName", "<init>", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterBindFabric;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MatterBindFabric bindFabric;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String vendorDisplayName;

    public a(MatterBindFabric bindFabric, String vendorDisplayName) {
        j.h(bindFabric, "bindFabric");
        j.h(vendorDisplayName, "vendorDisplayName");
        this.bindFabric = bindFabric;
        this.vendorDisplayName = vendorDisplayName;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final MatterBindFabric getBindFabric() {
        return this.bindFabric;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getVendorDisplayName() {
        return this.vendorDisplayName;
    }
}
