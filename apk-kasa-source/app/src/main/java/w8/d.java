package w8;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lw8/d;", "Lw8/a;", "", "", "excludedEffectIds", "selectedEffectIds", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends a {
    public /* synthetic */ d(List list, List list2, int i11, f fVar) {
        this((i11 & 1) != 0 ? r.i() : list, (i11 & 2) != 0 ? r.i() : list2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(List<String> excludedEffectIds, List<String> selectedEffectIds) {
        super(excludedEffectIds, selectedEffectIds);
        j.h(excludedEffectIds, "excludedEffectIds");
        j.h(selectedEffectIds, "selectedEffectIds");
    }
}
