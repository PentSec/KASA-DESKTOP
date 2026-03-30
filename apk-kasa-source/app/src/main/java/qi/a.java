package qi;

import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.features.onboarding.common.pager.adapter.AbstractPagerAdapter;
import com.tplink.hellotp.features.onboarding.common.pager.adapter.DefaultPagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AbstractOnboardingPager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016J\u001a\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0017R$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lqi/a;", "Lqi/b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fm", "Lqi/h;", "parentViewInterface", "Lcom/tplink/hellotp/features/onboarding/common/pager/adapter/AbstractPagerAdapter;", "e", "", "Lti/b;", "a", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "g", "()Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "setKasaUserFormFactors", "(Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;)V", "kasaUserFormFactors", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private KasaUserFormFactors kasaUserFormFactors;

    @Override // qi.c
    @CallSuper
    public List<? extends ti.b> a(Context context) {
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) x7.i.u().h().get(KasaUserFormFactors.class);
        this.kasaUserFormFactors = kasaUserFormFactors;
        if (kasaUserFormFactors != null) {
            kasaUserFormFactors.init();
        }
        return new ArrayList();
    }

    @Override // qi.c
    public AbstractPagerAdapter e(Context context, FragmentManager fm2, h<?> parentViewInterface) {
        j.h(context, "context");
        j.h(fm2, "fm");
        j.h(parentViewInterface, "parentViewInterface");
        return new DefaultPagerAdapter(context, fm2, this, parentViewInterface);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    protected final KasaUserFormFactors getKasaUserFormFactors() {
        return this.kasaUserFormFactors;
    }
}
