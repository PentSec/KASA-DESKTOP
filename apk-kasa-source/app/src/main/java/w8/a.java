package w8;

import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AbstractLightingEffectFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u000e"}, d2 = {"Lw8/a;", "Lw8/e;", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "effect", "", "b", "a", "", "", "Ljava/util/List;", "excludedEffectIds", "selectedEffectIds", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<String> excludedEffectIds;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<String> selectedEffectIds;

    public a(List<String> excludedEffectIds, List<String> selectedEffectIds) {
        j.h(excludedEffectIds, "excludedEffectIds");
        j.h(selectedEffectIds, "selectedEffectIds");
        this.excludedEffectIds = excludedEffectIds;
        this.selectedEffectIds = selectedEffectIds;
    }

    @Override // w8.e
    public boolean a(AbstractLightingEffect effect) {
        j.h(effect, "effect");
        return this.selectedEffectIds.contains(effect.getId());
    }

    @Override // w8.e
    public boolean b(AbstractLightingEffect effect) {
        j.h(effect, "effect");
        return this.excludedEffectIds.contains(effect.getId());
    }
}
