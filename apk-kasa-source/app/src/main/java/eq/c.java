package eq;

import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummarySetting.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0012B/\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0012\u001a\u00020\u0000J\b\u0010\u0013\u001a\u00020\u0002H\u0016R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u001c"}, d2 = {"Leq/c;", "", "", "deviceId", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryConfig;", "i", "", "b", CurrentSmartMode.AUTO_MODE, "Lpf0/j;", "g", "d", "", "c", "e", "f", "notify", "h", "a", "toString", "Z", "mAutoCreate", "mCreateAll", "mNotify", "Ljava/lang/String;", "mTimezone", "<init>", "(ZZZLjava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mAutoCreate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean mRotationAll;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean mNotify;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mTimezone;

    /* JADX INFO: renamed from: eq.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SummarySetting.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Leq/c$a;", "", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryConfig;", "summaryConfig", "Leq/c;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final c a(SummaryConfig summaryConfig) {
            j.h(summaryConfig, "summaryConfig");
            boolean zIsAuto = summaryConfig.isAuto();
            boolean zC = j.c("basic", summaryConfig.getStrategy());
            boolean zIsNotify = summaryConfig.isNotify();
            String timezone = summaryConfig.getTimezone();
            j.g(timezone, "summaryConfig.timezone");
            return new c(zIsAuto, zC, zIsNotify, timezone);
        }

        private Companion() {
        }
    }

    public c() {
        this(false, false, false, null, 15, null);
    }

    public final c a() {
        return new c(this.mAutoCreate, this.mRotationAll, this.mNotify, this.mTimezone);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getMAutoCreate() {
        return this.mAutoCreate;
    }

    public final int c() {
        return this.mAutoCreate ? R.string.daily_summary_auto_create_on_info : R.string.daily_summary_auto_create_off_info;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getMRotationAll() {
        return this.mRotationAll;
    }

    public final int e() {
        return this.mNotify ? R.string.daily_summary_notify_on_info : R.string.daily_summary_notify_off_info;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getMNotify() {
        return this.mNotify;
    }

    public final void g(boolean z11) {
        this.mAutoCreate = z11;
    }

    public final void h(boolean z11) {
        this.mNotify = z11;
    }

    public final SummaryConfig i(String deviceId) {
        j.h(deviceId, "deviceId");
        SummaryConfig summaryConfig = new SummaryConfig();
        summaryConfig.setDeviceId(deviceId);
        summaryConfig.setAuto(this.mAutoCreate);
        summaryConfig.setStrategy(this.mRotationAll ? "basic" : SummaryConfig.STRATEGE_SMART);
        summaryConfig.setTimezone(this.mTimezone);
        summaryConfig.setNotify(this.mNotify);
        return summaryConfig;
    }

    public String toString() {
        return "SummarySetting \n ( mAutoRotation=" + this.mAutoCreate + ", mRotationAll=" + this.mRotationAll + ", mNotify = " + this.mNotify + ", mTimezone = " + this.mTimezone + " )";
    }

    public c(boolean z11, boolean z12, boolean z13, String mTimezone) {
        j.h(mTimezone, "mTimezone");
        this.mAutoCreate = z11;
        this.mRotationAll = z12;
        this.mNotify = z13;
        this.mTimezone = mTimezone;
    }

    public /* synthetic */ c(boolean z11, boolean z12, boolean z13, String str, int i11, f fVar) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? false : z13, (i11 & 8) != 0 ? "" : str);
    }
}
