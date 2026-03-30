package qi;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import androidx.annotation.Nullable;
import com.tplink.common.RuntimeTypeAdapterFactory;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.util.SpannableStringBuilderSerialization;
import com.tplink.hellotp.util.o;
import com.tplinkra.common.json.JsonUtils;

/* JADX INFO: compiled from: PagerDataTransferUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static RuntimeTypeAdapterFactory<si.a> f87164a = RuntimeTypeAdapterFactory.e(si.a.class).f(si.c.class).f(si.d.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static RuntimeTypeAdapterFactory<PageNavigation> f87165b = RuntimeTypeAdapterFactory.e(PageNavigation.class).f(com.tplink.hellotp.features.onboarding.common.pager.navigation.b.class);

    static {
        JsonUtils.n(f87164a);
        JsonUtils.n(f87165b);
        JsonUtils.n(SpannableStringBuilderSerialization.d());
        JsonUtils.l(SpannableStringBuilder.class, new SpannableStringBuilderSerialization.SpannableSerializer());
        JsonUtils.k(SpannableStringBuilder.class, new SpannableStringBuilderSerialization.SpannableDeserializer());
    }

    @Nullable
    public static ti.b a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (ti.b) o.c(bundle, "EXTRA_PAGE_VIEW_MODEL", ti.c.class);
    }

    public static void b(Bundle bundle, ti.b bVar) {
        o.g(bundle, "EXTRA_PAGE_VIEW_MODEL", bVar);
    }
}
