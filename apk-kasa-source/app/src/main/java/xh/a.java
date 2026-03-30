package xh;

import android.view.ViewGroup;
import com.tplink.hellotp.features.lightingeffects.overview.customized.f;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;

/* JADX INFO: compiled from: ColorPaintingEffectsSectionProxyView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\b"}, d2 = {"Lxh/a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/f;", "", "Y", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ViewGroup container) {
        super(container);
        j.h(container, "container");
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.f
    protected String Y() {
        String strM = M(p.text_color_painting_uppercase);
        return strM == null ? "" : strM;
    }
}
