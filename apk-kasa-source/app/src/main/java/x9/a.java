package x9;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: VideoClassificationListPickerViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001c\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001e"}, d2 = {"Lx9/a;", "Lun/b;", "Lx9/b;", "", "getId", "getName", "", "c", "selected", "Lpf0/j;", "b", "d", "h", "a", "Lx9/b;", "i", "()Lx9/b;", "setModel", "(Lx9/b;)V", "model", "Z", "k", "()Z", "m", "(Z)V", "isRowSelected", "j", "l", "isRowSelectable", "<init>", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements un.b<VideoClassificationModel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private VideoClassificationModel model;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isRowSelected;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isRowSelectable;

    public a(VideoClassificationModel model) {
        j.h(model, "model");
        this.model = model;
        this.isRowSelectable = true;
    }

    @Override // un.b
    public void b(boolean z11) {
        this.isRowSelected = z11;
    }

    @Override // un.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsRowSelected() {
        return this.isRowSelected;
    }

    @Override // un.b
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsRowSelectable() {
        return this.isRowSelectable;
    }

    @Override // un.b
    public String getId() {
        return this.model.getEventName();
    }

    @Override // un.b
    public String getName() {
        return this.model.getDisplayString();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public VideoClassificationModel getModel() {
        return this.model;
    }

    public final VideoClassificationModel i() {
        return this.model;
    }

    public final boolean j() {
        return this.isRowSelectable;
    }

    public final boolean k() {
        return this.isRowSelected;
    }

    public final void l(boolean z11) {
        this.isRowSelectable = z11;
    }

    public final void m(boolean z11) {
        this.isRowSelected = z11;
    }
}
