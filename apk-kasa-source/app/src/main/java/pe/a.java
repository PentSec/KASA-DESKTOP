package pe;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import un.b;

/* JADX INFO: compiled from: FadeRateItemViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0018"}, d2 = {"Lpe/a;", "Lun/b;", "", "", "getId", "getName", "", "c", "selected", "Lpf0/j;", "b", "d", "h", "()Ljava/lang/Integer;", "a", "I", "fadeRate", "Ljava/lang/String;", AppMeasurementSdk.ConditionalUserProperty.NAME, "Z", "isSelected", "isSelectable", "<init>", "(ILjava/lang/String;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements b<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int fadeRate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isSelected;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isSelectable;

    public a(int i11, String name) {
        j.h(name, "name");
        this.fadeRate = i11;
        this.name = name;
        this.isSelectable = true;
    }

    @Override // un.b
    public void b(boolean z11) {
        this.isSelected = z11;
    }

    @Override // un.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsSelected() {
        return this.isSelected;
    }

    @Override // un.b
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsSelectable() {
        return this.isSelectable;
    }

    @Override // un.b
    public String getId() {
        return "";
    }

    @Override // un.b
    public String getName() {
        return this.name;
    }

    public Integer h() {
        return Integer.valueOf(this.fadeRate);
    }
}
