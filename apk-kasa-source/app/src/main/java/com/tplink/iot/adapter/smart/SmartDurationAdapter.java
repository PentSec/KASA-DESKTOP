package com.tplink.iot.adapter.smart;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkViewHolder;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: SmartDurationAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003./0B\u000f\u0012\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\b\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0007J$\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u000fR\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010\u0018R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u00061"}, d2 = {"Lcom/tplink/iot/adapter/smart/SmartDurationAdapter;", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkAdapter;", "Lcom/tplink/iot/adapter/smart/SmartDurationAdapter$b;", "Lpf0/j;", "C", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkViewHolder;", "holder", "data", "", "position", "z", "", "durations", "D", "timeInSec", "Lkotlin/Function1;", "customAction", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "g", "Z", "getCustomTimeEnabled", "()Z", "B", "(Z)V", "customTimeEnabled", "i", "I", "getCustomDefaultDuration", "()I", "setCustomDefaultDuration", "(I)V", "customDefaultDuration", "k", "getAlwaysEnabled", "setAlwaysEnabled", "alwaysEnabled", "", "o", "Ljava/util/List;", "mPresetDurations", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "p", "a", "b", "DurationType", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartDurationAdapter extends SingleCheckMarkAdapter<DurationItem> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean customTimeEnabled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int customDefaultDuration;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean alwaysEnabled;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> mPresetDurations;

    /* JADX INFO: compiled from: SmartDurationAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/adapter/smart/SmartDurationAdapter$DurationType;", "", "(Ljava/lang/String;I)V", "ALWAYS", "PRESET", "CUSTOM", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum DurationType {
        ALWAYS,
        PRESET,
        CUSTOM
    }

    /* JADX INFO: renamed from: com.tplink.iot.adapter.smart.SmartDurationAdapter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartDurationAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/adapter/smart/SmartDurationAdapter$a;", "", "Landroid/content/Context;", "context", "", "time", "", "a", "DEFAULT_DURATION_IN_SEC", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a(Context context, int time) {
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

    /* JADX INFO: renamed from: com.tplink.iot.adapter.smart.SmartDurationAdapter$b, reason: from toString */
    /* JADX INFO: compiled from: SmartDurationAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\t\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/adapter/smart/SmartDurationAdapter$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "b", "()I", "time", "Lcom/tplink/iot/adapter/smart/SmartDurationAdapter$DurationType;", "Lcom/tplink/iot/adapter/smart/SmartDurationAdapter$DurationType;", "()Lcom/tplink/iot/adapter/smart/SmartDurationAdapter$DurationType;", "itemType", "<init>", "(ILcom/tplink/iot/adapter/smart/SmartDurationAdapter$DurationType;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DurationItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int time;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final DurationType itemType;

        public DurationItem(int i11, DurationType itemType) {
            j.h(itemType, "itemType");
            this.time = i11;
            this.itemType = itemType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DurationType getItemType() {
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

    /* JADX INFO: compiled from: SmartDurationAdapter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24737a;

        static {
            int[] iArr = new int[DurationType.values().length];
            try {
                iArr[DurationType.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DurationType.PRESET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DurationType.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24737a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartDurationAdapter(Context context) {
        super(context, r.i(), -1);
        j.h(context, "context");
        this.customTimeEnabled = true;
        this.customDefaultDuration = 1;
        this.mPresetDurations = new ArrayList();
    }

    private final void C() {
        List<Integer> list = this.mPresetDurations;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new DurationItem(((Number) it.next()).intValue(), DurationType.PRESET));
        }
        List listQ0 = CollectionsKt___CollectionsKt.q0(arrayList);
        if (this.customTimeEnabled) {
            listQ0.add(new DurationItem(this.customDefaultDuration, DurationType.CUSTOM));
        }
        if (this.alwaysEnabled) {
            listQ0.add(0, new DurationItem(0, DurationType.ALWAYS));
        }
        q().clear();
        q().addAll(listQ0);
    }

    public final void A(int i11, l<? super Integer, pf0.j> customAction) {
        j.h(customAction, "customAction");
        if (!this.mPresetDurations.contains(Integer.valueOf(i11))) {
            y(r.k(q()));
            customAction.invoke(Integer.valueOf(i11));
            return;
        }
        Iterator<DurationItem> it = q().iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            }
            DurationItem next = it.next();
            if (next.getItemType() == DurationType.PRESET && next.getTime() == i11) {
                break;
            } else {
                i12++;
            }
        }
        y(i12);
    }

    public final void B(boolean z11) {
        this.customTimeEnabled = z11;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void D(List<Integer> durations) {
        j.h(durations, "durations");
        this.mPresetDurations.clear();
        this.mPresetDurations.addAll(durations);
        C();
        notifyDataSetChanged();
    }

    @Override // com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void n(SingleCheckMarkViewHolder holder, DurationItem data, int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        int i12 = c.f24737a[data.getItemType().ordinal()];
        if (i12 == 1) {
            holder.getTitleView().setText(R.string.common_always);
        } else if (i12 == 2) {
            holder.getTitleView().setText(INSTANCE.a(getMContext(), data.getTime()));
        } else {
            if (i12 != 3) {
                return;
            }
            holder.getTitleView().setText(R.string.common_custom);
        }
    }
}
