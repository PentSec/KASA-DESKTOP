package x50;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: METValidator.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f92496a;

    public b(@NonNull String str) {
        this.f92496a = str;
    }

    @NonNull
    public String a() {
        return this.f92496a;
    }

    public abstract boolean b(@NonNull CharSequence charSequence, boolean z11);
}
