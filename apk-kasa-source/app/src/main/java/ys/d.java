package ys;

import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;

/* JADX INFO: compiled from: ReplaceStringUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\u0007"}, d2 = {"Lys/d;", "", "", "text", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f93455a = new d();

    private d() {
    }

    public static final String a(String text) {
        if (text != null) {
            return (!(text.length() == 0) && StringsKt__StringsKt.F(text, "Kasa", false, 2, null)) ? t.y(text, "Kasa", "Tapo", false, 4, null) : text;
        }
        return text;
    }
}
