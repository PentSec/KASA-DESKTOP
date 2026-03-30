package mq;

import android.content.Context;
import androidx.annotation.StringRes;
import com.tplink.iot.cloud.bean.smart.common.RelatedSmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl;
import io.netty.util.internal.StringUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;
import yf0.l;

/* JADX INFO: compiled from: ThingEventLogUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aS\u0010\f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\f\u0010\r\u001aS\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u0010\u0010\u0011\u001a<\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00040\t\u001a6\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\n2\b\b\u0001\u0010\b\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00040\t\u001a\u0010\u0010\u0018\u001a\u00020\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u001a\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0010\u0010\u001a\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u001a\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012\u001a\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012¨\u0006\u001e"}, d2 = {"Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "triggerLog", "", "eventText", "", "eventTriggeredTextId", "smartTriggeredEventTextId", "Lkotlin/Function1;", "Lcom/tplink/iot/cloud/bean/smart/common/RelatedSmartInfo;", "smartActionNameAccessor", "c", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lyf0/l;)Ljava/lang/String;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "thingEventLog", "b", "(Landroid/content/Context;Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lyf0/l;)Ljava/lang/String;", "", "triggerSmartList", "d", "sourceSmart", "a", "", "h", "i", "g", "list", "e", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final String a(Context context, RelatedSmartInfo sourceSmart, @StringRes int i11, l<? super RelatedSmartInfo, String> smartActionNameAccessor) {
        j.h(context, "context");
        j.h(sourceSmart, "sourceSmart");
        j.h(smartActionNameAccessor, "smartActionNameAccessor");
        String string = context.getString(i11, StringUtil.DOUBLE_QUOTE + smartActionNameAccessor.invoke(sourceSmart) + StringUtil.DOUBLE_QUOTE);
        j.g(string, "context.getString(smartT…xtId, \"\\\"${smartName}\\\"\")");
        return string;
    }

    public static final String b(Context context, ThingEventLog thingEventLog, String eventText, @StringRes Integer num, @StringRes Integer num2, l<? super RelatedSmartInfo, String> smartActionNameAccessor) {
        j.h(context, "context");
        j.h(thingEventLog, "thingEventLog");
        j.h(eventText, "eventText");
        j.h(smartActionNameAccessor, "smartActionNameAccessor");
        List<RelatedSmartInfo> triggerSmartList = thingEventLog.getTriggerSmartList();
        List<RelatedSmartInfo> list = triggerSmartList;
        if (!(list == null || list.isEmpty()) && num != null) {
            return d(context, triggerSmartList, num.intValue(), smartActionNameAccessor);
        }
        RelatedSmartInfo sourceSmart = thingEventLog.getSourceSmart();
        return (sourceSmart == null || num2 == null) ? eventText : a(context, sourceSmart, num2.intValue(), smartActionNameAccessor);
    }

    public static final String c(Context context, TriggerLog triggerLog, String eventText, @StringRes Integer num, @StringRes Integer num2, l<? super RelatedSmartInfo, String> smartActionNameAccessor) {
        j.h(context, "context");
        j.h(triggerLog, "triggerLog");
        j.h(eventText, "eventText");
        j.h(smartActionNameAccessor, "smartActionNameAccessor");
        return b(context, i(triggerLog), eventText, num, num2, smartActionNameAccessor);
    }

    public static final String d(Context context, List<? extends RelatedSmartInfo> triggerSmartList, @StringRes int i11, l<? super RelatedSmartInfo, String> smartActionNameAccessor) {
        j.h(context, "context");
        j.h(triggerSmartList, "triggerSmartList");
        j.h(smartActionNameAccessor, "smartActionNameAccessor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends RelatedSmartInfo> it = triggerSmartList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            RelatedSmartInfo next = it.next();
            String smartId = next.getSmartId();
            if (!(smartId == null || smartId.length() == 0)) {
                if (((RelatedSmartInfo) linkedHashMap.get(smartId)) == null) {
                    j.g(smartId, "smartId");
                    linkedHashMap.put(smartId, next);
                } else {
                    String smartName = next.getSmartName();
                    if (!(smartName == null || smartName.length() == 0)) {
                        j.g(smartId, "smartId");
                        linkedHashMap.put(smartId, next);
                    }
                }
            }
        }
        Collection collectionValues = linkedHashMap.values();
        j.g(collectionValues, "distinctTriggerSmartMap.values");
        List listO0 = CollectionsKt___CollectionsKt.o0(collectionValues);
        int size = listO0.size();
        if (size == 1) {
            String string = context.getString(i11, StringUtil.DOUBLE_QUOTE + smartActionNameAccessor.invoke(listO0.get(0)) + StringUtil.DOUBLE_QUOTE);
            j.g(string, "context.getString(eventT…xtId, \"\\\"${smartName}\\\"\")");
            return string;
        }
        if (size == 2) {
            String string2 = context.getString(i11, StringUtil.DOUBLE_QUOTE + smartActionNameAccessor.invoke(listO0.get(0)) + "\" " + context.getString(R.string.event_log_conj_and) + " \"" + smartActionNameAccessor.invoke(listO0.get(1)) + StringUtil.DOUBLE_QUOTE);
            j.g(string2, "context.getString(eventT…geredTextId, concatNames)");
            return string2;
        }
        int iK = r.k(listO0);
        String str = "";
        for (int i12 = 0; i12 < iK; i12++) {
            str = str + StringUtil.DOUBLE_QUOTE + smartActionNameAccessor.invoke(listO0.get(i12)) + "\", ";
        }
        String string3 = context.getString(i11, StringsKt__StringsKt.F0(str).toString() + ' ' + context.getString(R.string.event_log_conj_and) + " \"" + smartActionNameAccessor.invoke(CollectionsKt___CollectionsKt.V(listO0)) + StringUtil.DOUBLE_QUOTE);
        j.g(string3, "context.getString(eventT…geredTextId, concatNames)");
        return string3;
    }

    public static final TriggerLog e(List<? extends ThingEventLog> list) {
        j.h(list, "list");
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!ThingEventLogRepositoryImpl.INSTANCE.b(list.get(i11))) {
                return new TriggerLog(list.get(i11));
            }
        }
        return null;
    }

    public static final TriggerLog f(List<TriggerLog> list) {
        j.h(list, "list");
        for (TriggerLog triggerLog : list) {
            String eventId = triggerLog.getEventId();
            boolean z11 = false;
            if (eventId != null && t.C(eventId, "ThingEventLog.NoEvents", false, 2, null)) {
                z11 = true;
            }
            if (z11) {
                return triggerLog;
            }
        }
        return null;
    }

    public static final boolean g(TriggerLog triggerLog) {
        if (triggerLog == null) {
            return true;
        }
        String eventId = triggerLog.getEventId();
        return (eventId != null && t.C(eventId, "ThingEventLog.NoEvents", false, 2, null)) || triggerLog.getId() == -1;
    }

    public static final boolean h(ThingEventLog thingEventLog) {
        if (thingEventLog == null) {
            return false;
        }
        if (thingEventLog.getSourceSmart() == null) {
            List<RelatedSmartInfo> triggerSmartList = thingEventLog.getTriggerSmartList();
            if (triggerSmartList == null || triggerSmartList.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static final ThingEventLog i(TriggerLog triggerLog) {
        j.h(triggerLog, "triggerLog");
        ThingEventLog thingEventLog = new ThingEventLog();
        thingEventLog.setTimestamp(triggerLog.getTimestamp());
        thingEventLog.setEventId(triggerLog.getEventId());
        thingEventLog.setLogId(Integer.valueOf(triggerLog.getId()));
        thingEventLog.setName(triggerLog.getEvent());
        thingEventLog.setParams(triggerLog.getParams());
        thingEventLog.setSourceSmart(triggerLog.getSourceSmart());
        thingEventLog.setTriggerSmartList(triggerLog.getTriggerSmartList());
        return thingEventLog;
    }
}
