package eq;

import com.tplink.iot.dailysummary.network.bean.common.SummaryImage;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: renamed from: eq.a, reason: from toString */
/* JADX INFO: compiled from: SummaryItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \u00032\u00020\u0001:\u0001!Bu\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0004\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010*\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010,\u001a\u00020\t\u0012\b\b\u0002\u0010-\u001a\u00020\t\u0012\b\b\u0002\u00100\u001a\u00020.¢\u0006\u0004\b1\u00102J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tJ\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0016\u001a\u00020\u0002J\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\tJ\u0006\u0010\u0019\u001a\u00020\u0004J\u0006\u0010\u001a\u001a\u00020\u0004J\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0004J\u0006\u0010\u001e\u001a\u00020\tJ\u0006\u0010\u001f\u001a\u00020\u0002J\u000e\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0000J\b\u0010\"\u001a\u00020\u0002H\u0016R\u0016\u0010$\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010#R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0018\u0010)\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010%R\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0016\u0010\u000f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010+R\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0016\u0010,\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0016\u0010-\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010+R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010/¨\u00063"}, d2 = {"Leq/a;", "", "", "l", "", "h", "i", "()Ljava/lang/Integer;", "g", "", "q", "editable", "Lpf0/j;", "t", "p", "deletable", "s", "o", "choosed", "r", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryImage;", "k", "d", "f", "c", "b", "m", "j", "newStatus", "u", "n", "e", "updateSummaryItem", "a", "toString", "Ljava/lang/String;", "date", "I", "status", "uuid", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryImage;", "thumbnail", "momentsNum", "Z", "allStrategy", "isEncrypt", "", "J", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/tplink/iot/dailysummary/network/bean/common/SummaryImage;IZZZZZJ)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private String date;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private int status;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String uuid;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private SummaryImage thumbnail;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private int momentsNum;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean editable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean deletable;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean choosed;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean allStrategy;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isEncrypt;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long duration;

    public SummaryItem(String date, int i11, String str, SummaryImage summaryImage, int i12, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, long j11) {
        j.h(date, "date");
        this.date = date;
        this.status = i11;
        this.uuid = str;
        this.thumbnail = summaryImage;
        this.momentsNum = i12;
        this.editable = z11;
        this.deletable = z12;
        this.choosed = z13;
        this.allStrategy = z14;
        this.isEncrypt = z15;
        this.duration = j11;
    }

    public final void a(SummaryItem updateSummaryItem) {
        j.h(updateSummaryItem, "updateSummaryItem");
        this.date = updateSummaryItem.date;
        this.status = updateSummaryItem.status;
        this.uuid = updateSummaryItem.uuid;
        this.thumbnail = updateSummaryItem.thumbnail;
        this.momentsNum = updateSummaryItem.momentsNum;
        this.editable = updateSummaryItem.editable;
        this.deletable = updateSummaryItem.deletable;
        this.choosed = updateSummaryItem.choosed;
        this.allStrategy = updateSummaryItem.allStrategy;
        this.isEncrypt = updateSummaryItem.isEncrypt;
        this.duration = updateSummaryItem.duration;
    }

    public final int b() {
        return (this.status != 1 || this.editable) ? 8 : 0;
    }

    public final boolean c() {
        int i11 = this.status;
        return (i11 == 0 || i11 == -5) && !this.editable;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    public final String e() {
        long j11 = this.duration;
        p pVar = p.f81172a;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j11 / ((long) 60000)), Long.valueOf((j11 / ((long) 1000)) % ((long) 60))}, 2));
        j.g(str, "format(format, *args)");
        return str;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getMomentsNum() {
        return this.momentsNum;
    }

    public final Integer g() {
        int i11 = this.status;
        if (i11 == -4) {
            return Integer.valueOf(R.string.daily_summary_status_none_info);
        }
        if (i11 == -3) {
            return Integer.valueOf(R.string.daily_summary_status_expired_info);
        }
        if (i11 != -2) {
            return null;
        }
        return Integer.valueOf(R.string.daily_summary_status_clip_not_enough_info);
    }

    public final int h() {
        int i11 = this.status;
        return (i11 == 2 || i11 == 100) ? 8 : 0;
    }

    public final Integer i() {
        int i11 = this.status;
        if (i11 != -8 && i11 != -7 && i11 != -6) {
            if (i11 == -5 || i11 == 0) {
                return Integer.valueOf(R.string.daily_summary_status_creatable_info);
            }
            if (i11 == 1) {
                return Integer.valueOf(R.string.daily_summary_status_creating_info);
            }
            if (i11 != 200) {
                return g();
            }
        }
        return Integer.valueOf(R.string.daily_summary_status_none_info);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final SummaryImage getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    public final int m() {
        return (this.status != 2 || this.editable) ? 8 : 0;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getAllStrategy() {
        return this.allStrategy;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getChoosed() {
        return this.choosed;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getDeletable() {
        return this.deletable;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getEditable() {
        return this.editable;
    }

    public final void r(boolean z11) {
        this.choosed = z11;
    }

    public final void s(boolean z11) {
        this.deletable = z11;
    }

    public final void t(boolean z11) {
        this.editable = z11;
    }

    public String toString() {
        return "SummaryItem(date='" + this.date + "', status=" + this.status + ", thumbnail=" + this.thumbnail + ", momentsNum=" + this.momentsNum + ", editable=" + this.editable + ", choosed=" + this.choosed + ", allStrategy=" + this.allStrategy + ')';
    }

    public final void u(int i11) {
        this.status = i11;
    }

    public /* synthetic */ SummaryItem(String str, int i11, String str2, SummaryImage summaryImage, int i12, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, long j11, int i13, f fVar) {
        this(str, i11, (i13 & 4) != 0 ? null : str2, (i13 & 8) != 0 ? null : summaryImage, (i13 & 16) != 0 ? 0 : i12, (i13 & 32) != 0 ? false : z11, (i13 & 64) != 0 ? false : z12, (i13 & 128) != 0 ? false : z13, (i13 & 256) != 0 ? false : z14, (i13 & 512) != 0 ? false : z15, (i13 & 1024) != 0 ? 0L : j11);
    }
}
