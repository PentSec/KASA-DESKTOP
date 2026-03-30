package w8;

import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import com.tplinkra.lightingeffects.model.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CustomPredefinedEffectFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\u000f"}, d2 = {"Lw8/c;", "Lw8/a;", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "effect", "", "b", "", "", "c", "Ljava/util/List;", "excludedEffectIds", "d", "selectedEffectIds", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<String> excludedEffectIds;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<String> selectedEffectIds;

    public /* synthetic */ c(List list, List list2, int i11, f fVar) {
        this((i11 & 1) != 0 ? r.i() : list, (i11 & 2) != 0 ? r.i() : list2);
    }

    @Override // w8.a, w8.e
    public boolean b(AbstractLightingEffect effect) {
        j.h(effect, "effect");
        return effect.getType() == Type.STATIC || super.b(effect);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(List<String> excludedEffectIds, List<String> selectedEffectIds) {
        super(excludedEffectIds, selectedEffectIds);
        j.h(excludedEffectIds, "excludedEffectIds");
        j.h(selectedEffectIds, "selectedEffectIds");
        this.excludedEffectIds = excludedEffectIds;
        this.selectedEffectIds = selectedEffectIds;
    }
}
