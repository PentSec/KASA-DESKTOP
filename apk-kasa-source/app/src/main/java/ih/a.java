package ih;

import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.featuretutorial.page.FeatureTutorialStaticPageFragment;
import java.util.List;

/* JADX INFO: compiled from: AbstractOnboardingFeatureTutorial.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends qi.a implements b {
    @Override // ih.b
    public boolean c(int i11) {
        List listB = b();
        return (listB == null || listB.isEmpty() || i11 != listB.size() - 1) ? false : true;
    }

    @Override // qi.b, qi.c
    public Fragment d(int i11, ti.b bVar) {
        return FeatureTutorialStaticPageFragment.yd(bVar);
    }
}
