package u00;

import android.view.View;
import com.tplink.libbaseui.base.widget.effect.elasticscale.ElasticScaleEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u00.a;

/* JADX INFO: compiled from: VerticalElasticScaleEffectHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lu00/b;", "Lu00/a;", "", "rawFactor", "Lpf0/j;", "a", "h", "Landroid/view/View;", "view", "Lu00/a$a;", "factors", "Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect;", "elasticScaleEffect", "<init>", "(Landroid/view/View;Lu00/a$a;Lcom/tplink/libbaseui/base/widget/effect/elasticscale/ElasticScaleEffect;)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends a {
    public /* synthetic */ b(View view, a.InterfaceC0742a interfaceC0742a, ElasticScaleEffect elasticScaleEffect, int i11, f fVar) {
        this(view, interfaceC0742a, (i11 & 4) != 0 ? new ElasticScaleEffect() : elasticScaleEffect);
    }

    @Override // u00.a
    public void a(float f11) {
        if (f11 >= getMFactors().getUpperLimitFactor()) {
            getMElasticScaleEffect().j(getMView(), a.g(this, (f11 - getMFactors().getUpperLimitFactor()) / getMFactors().getMaxEffectFactor(), 0.0f, 0.0f, 6, null));
        } else if (f11 <= getMFactors().getLowerLimitFactor()) {
            getMElasticScaleEffect().e(getMView(), a.g(this, Math.abs(f11 - getMFactors().getLowerLimitFactor()) / getMFactors().getMaxEffectFactor(), 0.0f, 0.0f, 6, null));
        }
    }

    @Override // u00.a
    public void h(float f11) {
        if (f11 >= getMFactors().getUpperLimitFactor()) {
            ElasticScaleEffect.d(getMElasticScaleEffect(), getMView(), 0.0f, 0L, null, 12, null);
        } else if (f11 <= getMFactors().getLowerLimitFactor()) {
            ElasticScaleEffect.b(getMElasticScaleEffect(), getMView(), 0.0f, 0L, null, 12, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view, a.InterfaceC0742a factors, ElasticScaleEffect elasticScaleEffect) {
        super(view, factors, elasticScaleEffect);
        j.h(view, "view");
        j.h(factors, "factors");
        j.h(elasticScaleEffect, "elasticScaleEffect");
    }
}
