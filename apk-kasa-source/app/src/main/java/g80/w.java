package g80;

import kotlin.Metadata;

/* JADX INFO: compiled from: UtilsExtension.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000\"\u0017\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"", "Lcom/google/gson/h;", "b", "", "a", "(Ljava/lang/String;)Ljava/lang/String;", "md5", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class w {
    public static final String a(String str) {
        String strH = str != null ? ac0.a.h(str) : null;
        return strH == null ? "" : strH;
    }

    public static final com.google.gson.h b(Object obj) {
        com.google.gson.h toJsonElement = xc0.b.j(obj);
        kotlin.jvm.internal.j.g(toJsonElement, "toJsonElement");
        return toJsonElement;
    }
}
