package hz;

import com.google.firebase.messaging.Constants;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: hz.b, reason: from toString */
/* JADX INFO: compiled from: OneDayItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010$\u001a\u00020\u0004\u0012\b\b\u0002\u0010(\u001a\u00020\b\u0012\b\b\u0002\u0010*\u001a\u00020\u0004\u0012\b\b\u0002\u0010,\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0015\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0018\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\r\u001a\u0004\b\f\u0010\u000f\"\u0004\b\u0017\u0010\u0011R$\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010(\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010\u0011R\"\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b)\u0010#R\"\u0010,\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b\u0016\u0010!\"\u0004\b+\u0010#¨\u0006/"}, d2 = {"Lhz/b;", "", "Lcom/tplink/libbaseui/base/widget/calendar/a;", "oneDayInfo", "", "i", "", "toString", "", "hashCode", "other", "equals", "a", "I", "b", "()I", "setDayOfWeek", "(I)V", "dayOfWeek", "e", "setMonthOfYear", "monthOfYear", "c", "setDayOfMonth", "dayOfMonth", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", Constants.ScionAnalytics.PARAM_LABEL, "Z", "h", "()Z", "k", "(Z)V", "isMarked", "f", "g", "setYear", "year", "l", "select", "j", PreviewAudio.AUDIO_ENABLE, "<init>", "(IIILjava/lang/String;ZIZZ)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class OneDayItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private int dayOfWeek;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private int monthOfYear;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private int dayOfMonth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private String label;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isMarked;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private int year;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean select;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean enable;

    public OneDayItem(int i11, int i12, int i13, String str, boolean z11, int i14, boolean z12, boolean z13) {
        this.dayOfWeek = i11;
        this.monthOfYear = i12;
        this.dayOfMonth = i13;
        this.label = str;
        this.isMarked = z11;
        this.year = i14;
        this.select = z12;
        this.enable = z13;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDayOfWeek() {
        return this.dayOfWeek;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMonthOfYear() {
        return this.monthOfYear;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneDayItem)) {
            return false;
        }
        OneDayItem oneDayItem = (OneDayItem) other;
        return this.dayOfWeek == oneDayItem.dayOfWeek && this.monthOfYear == oneDayItem.monthOfYear && this.dayOfMonth == oneDayItem.dayOfMonth && j.c(this.label, oneDayItem.label) && this.isMarked == oneDayItem.isMarked && this.year == oneDayItem.year && this.select == oneDayItem.select && this.enable == oneDayItem.enable;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getSelect() {
        return this.select;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsMarked() {
        return this.isMarked;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.dayOfWeek) * 31) + Integer.hashCode(this.monthOfYear)) * 31) + Integer.hashCode(this.dayOfMonth)) * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z11 = this.isMarked;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int iHashCode3 = (((iHashCode2 + r12) * 31) + Integer.hashCode(this.year)) * 31;
        boolean z12 = this.select;
        ?? r13 = z12;
        if (z12) {
            r13 = 1;
        }
        int i11 = (iHashCode3 + r13) * 31;
        boolean z13 = this.enable;
        return i11 + (z13 ? 1 : z13);
    }

    public final boolean i(com.tplink.libbaseui.base.widget.calendar.a oneDayInfo) {
        j.h(oneDayInfo, "oneDayInfo");
        return oneDayInfo.e() == this.year && oneDayInfo.d() == this.monthOfYear + 1 && oneDayInfo.c() == this.dayOfMonth;
    }

    public final void j(boolean z11) {
        this.enable = z11;
    }

    public final void k(boolean z11) {
        this.isMarked = z11;
    }

    public final void l(boolean z11) {
        this.select = z11;
    }

    public String toString() {
        return "OneDayItem(dayOfWeek=" + this.dayOfWeek + ", monthOfYear=" + this.monthOfYear + ", dayOfMonth=" + this.dayOfMonth + ", label=" + this.label + ", isMarked=" + this.isMarked + ", year=" + this.year + ", select=" + this.select + ", enable=" + this.enable + ')';
    }

    public /* synthetic */ OneDayItem(int i11, int i12, int i13, String str, boolean z11, int i14, boolean z12, boolean z13, int i15, f fVar) {
        this((i15 & 1) != 0 ? 1 : i11, (i15 & 2) != 0 ? 1 : i12, (i15 & 4) != 0 ? 1 : i13, str, (i15 & 16) != 0 ? false : z11, (i15 & 32) != 0 ? 2022 : i14, (i15 & 64) != 0 ? false : z12, (i15 & 128) != 0 ? true : z13);
    }
}
