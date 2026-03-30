package kq;

import com.tplink.iot.devicefeature.autodiscovery.model.DiscoveryType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: AutoDiscoveryDeviceBaseItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H&R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lkq/a;", "", "", "a", "Lcom/tplink/iot/devicefeature/autodiscovery/model/DiscoveryType;", "Lcom/tplink/iot/devicefeature/autodiscovery/model/DiscoveryType;", "b", "()Lcom/tplink/iot/devicefeature/autodiscovery/model/DiscoveryType;", "type", "<init>", "(Lcom/tplink/iot/devicefeature/autodiscovery/model/DiscoveryType;)V", "Lkq/c;", "Lkq/d;", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DiscoveryType type;

    public /* synthetic */ a(DiscoveryType discoveryType, f fVar) {
        this(discoveryType);
    }

    public abstract String a();

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DiscoveryType getType() {
        return this.type;
    }

    private a(DiscoveryType discoveryType) {
        this.type = discoveryType;
    }
}
