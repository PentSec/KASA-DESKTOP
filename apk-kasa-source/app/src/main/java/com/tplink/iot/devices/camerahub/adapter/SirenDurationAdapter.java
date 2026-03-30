package com.tplink.iot.devices.camerahub.adapter;

import android.content.Context;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkViewHolder;
import com.tplink.kasa_android.R;
import eg0.d;
import eg0.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.m;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: SirenDurationAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0013\u0014\u0015B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\"\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter;", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkAdapter;", "Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter$b;", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkViewHolder;", "holder", "data", "", "position", "Lpf0/j;", "B", "timeInSec", "Lkotlin/Function1;", "customAction", "C", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "g", "a", "b", "SirenDurationType", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SirenDurationAdapter extends SingleCheckMarkAdapter<DurationItem> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<Integer> f39619i = CollectionsKt___CollectionsKt.o0(new d(0, 9));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<Integer> f39620k = CollectionsKt___CollectionsKt.o0(g.h(new d(0, 59), 1));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Integer[] f39621o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final List<DurationItem> f39622p;

    /* JADX INFO: compiled from: SirenDurationAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter$SirenDurationType;", "", "(Ljava/lang/String;I)V", "PRESET", "CUSTOM", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SirenDurationType {
        PRESET,
        CUSTOM
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.camerahub.adapter.SirenDurationAdapter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SirenDurationAdapter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter$a;", "", "Landroid/content/Context;", "context", "", "time", "", "c", "", "DURATION_MIN_LIST", "Ljava/util/List;", "a", "()Ljava/util/List;", "DURATION_SEC_LIST", "b", "MIN_DURATION_IN_SEC", "I", "", "Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter$b;", "mDurationItemList", "", "presetDurations", "[Ljava/lang/Integer;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final List<Integer> a() {
            return SirenDurationAdapter.f39619i;
        }

        public final List<Integer> b() {
            return SirenDurationAdapter.f39620k;
        }

        public final String c(Context context, int time) {
            j.h(context, "context");
            int i11 = time / 60;
            int i12 = time % 60;
            if (i11 == 0) {
                String string = i12 == 1 ? context.getString(R.string.time_second, Integer.valueOf(i12)) : context.getString(R.string.time_seconds, Integer.valueOf(i12));
                j.g(string, "{\n                    if…      }\n                }");
                return string;
            }
            if (i12 == 0) {
                String string2 = i11 == 1 ? context.getString(R.string.time_minute, Integer.valueOf(i11)) : context.getString(R.string.time_minutes, Integer.valueOf(i11));
                j.g(string2, "{\n                    if…      }\n                }");
                return string2;
            }
            String string3 = context.getString(R.string.time_min_sec, Integer.valueOf(i11), Integer.valueOf(i12));
            j.g(string3, "{\n                    co…n, sec)\n                }");
            return string3;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.camerahub.adapter.SirenDurationAdapter$b, reason: from toString */
    /* JADX INFO: compiled from: SirenDurationAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\t\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "b", "()I", "time", "Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter$SirenDurationType;", "Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter$SirenDurationType;", "()Lcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter$SirenDurationType;", "itemType", "<init>", "(ILcom/tplink/iot/devices/camerahub/adapter/SirenDurationAdapter$SirenDurationType;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DurationItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int time;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final SirenDurationType itemType;

        public DurationItem(int i11, SirenDurationType itemType) {
            j.h(itemType, "itemType");
            this.time = i11;
            this.itemType = itemType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SirenDurationType getItemType() {
            return this.itemType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getTime() {
            return this.time;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DurationItem)) {
                return false;
            }
            DurationItem durationItem = (DurationItem) other;
            return this.time == durationItem.time && this.itemType == durationItem.itemType;
        }

        public int hashCode() {
            return (Integer.hashCode(this.time) * 31) + this.itemType.hashCode();
        }

        public String toString() {
            return "DurationItem(time=" + this.time + ", itemType=" + this.itemType + ')';
        }
    }

    /* JADX INFO: compiled from: SirenDurationAdapter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39625a;

        static {
            int[] iArr = new int[SirenDurationType.values().length];
            try {
                iArr[SirenDurationType.PRESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SirenDurationType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f39625a = iArr;
        }
    }

    static {
        Integer[] numArr = {5, 10, 30, 60, 300, 600};
        f39621o = numArr;
        ArrayList arrayList = new ArrayList(numArr.length);
        for (Integer num : numArr) {
            arrayList.add(new DurationItem(num.intValue(), SirenDurationType.PRESET));
        }
        List<DurationItem> listQ0 = CollectionsKt___CollectionsKt.q0(arrayList);
        listQ0.add(new DurationItem(300, SirenDurationType.CUSTOM));
        f39622p = listQ0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SirenDurationAdapter(Context context) {
        super(context, f39622p, 2);
        j.h(context, "context");
    }

    @Override // com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void n(SingleCheckMarkViewHolder holder, DurationItem data, int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        int i12 = c.f39625a[data.getItemType().ordinal()];
        if (i12 == 1) {
            holder.getTitleView().setText(INSTANCE.c(getMContext(), data.getTime()));
        } else {
            if (i12 != 2) {
                return;
            }
            holder.getTitleView().setText(R.string.common_custom);
        }
    }

    public final void C(int i11, l<? super Integer, pf0.j> customAction) {
        j.h(customAction, "customAction");
        if (!m.o(f39621o, Integer.valueOf(i11))) {
            y(r.k(f39622p));
            customAction.invoke(Integer.valueOf(i11));
            return;
        }
        Iterator<DurationItem> it = f39622p.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            }
            DurationItem next = it.next();
            if (next.getItemType() == SirenDurationType.PRESET && next.getTime() == i11) {
                break;
            } else {
                i12++;
            }
        }
        y(i12);
    }
}
