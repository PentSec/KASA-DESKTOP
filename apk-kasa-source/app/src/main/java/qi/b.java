package qi;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;

/* JADX INFO: compiled from: AbstractPager.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements c {
    @Override // qi.c
    public Fragment d(int i11, ti.b bVar) {
        return PagerStaticPageFragment.yd(bVar);
    }

    @Override // qi.c
    public Fragment f(Context context, String str) {
        return null;
    }
}
