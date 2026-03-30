package iq;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PagerUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u001d\u0010\u0005\u001a\u00020\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "", "a", "(Ljava/lang/Class;)Ljava/lang/String;", "defaultPageTAG", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final String a(Class<? extends Fragment> cls) {
        j.h(cls, "<this>");
        return cls.getSimpleName() + ".TAG";
    }
}
