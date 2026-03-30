package ay;

import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartActionModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lay/e;", "Lay/h;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "thingName", "b", "thingTriggerId", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "c", "Ljava/util/List;", "()Ljava/util/List;", "thingTriggers", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String thingName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String thingTriggerId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<SmartThingTrigger> thingTriggers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(String thingName, String thingTriggerId, List<? extends SmartThingTrigger> thingTriggers) {
        super(null);
        j.h(thingName, "thingName");
        j.h(thingTriggerId, "thingTriggerId");
        j.h(thingTriggers, "thingTriggers");
        this.thingName = thingName;
        this.thingTriggerId = thingTriggerId;
        this.thingTriggers = thingTriggers;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getThingName() {
        return this.thingName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getThingTriggerId() {
        return this.thingTriggerId;
    }

    public final List<SmartThingTrigger> c() {
        return this.thingTriggers;
    }
}
