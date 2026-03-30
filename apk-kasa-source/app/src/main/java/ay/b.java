package ay;

import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartActionModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lay/b;", "Lay/h;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;", "a", "Lcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;", "()Lcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;", "scheduleSetting", "<init>", "(Lcom/tplink/iot/cloud/bean/smart/common/SmartScheduleSetting;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SmartScheduleSetting scheduleSetting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(SmartScheduleSetting scheduleSetting) {
        super(null);
        j.h(scheduleSetting, "scheduleSetting");
        this.scheduleSetting = scheduleSetting;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SmartScheduleSetting getScheduleSetting() {
        return this.scheduleSetting;
    }
}
