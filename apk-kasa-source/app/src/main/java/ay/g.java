package ay;

import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartActionModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000eR<\u0010\u0014\u001a*\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00100\u000fj\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lay/g;", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "Lpf0/j;", "a", "", "Lay/h;", "b", "", "Ljava/lang/String;", "getThingName", "()Ljava/lang/String;", "thingName", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "c", "Ljava/util/LinkedHashMap;", "mGroupedTriggersMap", "<init>", "(Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String thingName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private SmartThingTrigger thingTrigger;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LinkedHashMap<String, List<SmartThingTrigger>> mGroupedTriggersMap;

    public g(String thingName) {
        j.h(thingName, "thingName");
        this.thingName = thingName;
        this.mGroupedTriggersMap = new LinkedHashMap<>();
    }

    public final void a(SmartThingTrigger thingTrigger) {
        j.h(thingTrigger, "thingTrigger");
        if (j.c(thingTrigger.getThingName(), this.thingName)) {
            String thingTriggerId = thingTrigger.getThingTriggerId();
            if (thingTriggerId == null || thingTriggerId.length() == 0) {
                this.thingTrigger = thingTrigger;
                return;
            }
            LinkedHashMap<String, List<SmartThingTrigger>> linkedHashMap = this.mGroupedTriggersMap;
            j.g(thingTriggerId, "thingTriggerId");
            List<SmartThingTrigger> arrayList = linkedHashMap.get(thingTriggerId);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(thingTriggerId, arrayList);
            }
            arrayList.add(thingTrigger);
        }
    }

    public final List<h> b() {
        SmartThingTrigger smartThingTrigger = this.thingTrigger;
        if (smartThingTrigger != null) {
            j.e(smartThingTrigger);
            return q.d(new f(smartThingTrigger));
        }
        LinkedHashMap<String, List<SmartThingTrigger>> linkedHashMap = this.mGroupedTriggersMap;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry<String, List<SmartThingTrigger>> entry : linkedHashMap.entrySet()) {
            arrayList.add(new e(this.thingName, entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }
}
