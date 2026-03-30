package z0;

import kotlin.Metadata;

/* JADX INFO: compiled from: BaseExpandNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lz0/a;", "Lz0/b;", "", "a", "Z", "b", "()Z", "c", "(Z)V", "isExpanded", "<init>", "()V", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
public abstract class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean isExpanded = true;

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final void c(boolean z11) {
        this.isExpanded = z11;
    }
}
