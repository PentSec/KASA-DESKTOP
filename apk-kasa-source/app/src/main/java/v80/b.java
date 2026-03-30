package v80;

import cl0.f;
import cl0.o;
import cl0.s;
import com.tplink.libtpnetwork.libwss.bean.params.SkillActiveParams;
import com.tplink.libtpnetwork.libwss.bean.result.AppToAppLinkStatusResult;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: TapoAlexaApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'J&\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\bH'J\u001c\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¨\u0006\r"}, d2 = {"Lv80/b;", "", "", "url", "skillCode", "Lze0/q;", "Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult;", "b", "Lcom/tplink/libtpnetwork/libwss/bean/params/SkillActiveParams;", "skillActiveParams", "Lze0/a;", "a", "c", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b {
    @o("{url}/v1/public/auth/{skillCode}")
    ze0.a a(@s(encoded = true, value = "url") String url, @s("skillCode") String skillCode, @cl0.a SkillActiveParams skillActiveParams);

    @f("{url}/v1/public/auth/{skillCode}")
    q<AppToAppLinkStatusResult> b(@s(encoded = true, value = "url") String url, @s("skillCode") String skillCode);

    @cl0.b("{url}/v1/public/auth/{skillCode}")
    ze0.a c(@s(encoded = true, value = "url") String url, @s("skillCode") String skillCode);
}
