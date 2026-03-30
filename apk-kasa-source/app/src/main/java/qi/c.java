package qi;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.onboarding.common.pager.adapter.AbstractPagerAdapter;
import java.util.List;
import ti.b;

/* JADX INFO: compiled from: Pager.java */
/* JADX INFO: loaded from: classes3.dex */
public interface c<T extends ti.b> {
    List<T> a(Context context);

    List<T> b();

    Fragment d(int i11, T t11);

    AbstractPagerAdapter e(Context context, FragmentManager fragmentManager, h hVar);

    Fragment f(Context context, String str);
}
