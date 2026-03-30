package v80;

import cl0.o;
import cl0.s;
import com.tplink.libtpnetwork.libwss.bean.result.GoogleAssistantLinkInfoResult;
import ze0.q;

/* JADX INFO: compiled from: GoogleSmartHomeApi.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @o("{url}/v1/public/auth/islinked/{actionType}")
    q<GoogleAssistantLinkInfoResult> a(@s(encoded = true, value = "url") String str, @s("actionType") String str2);

    @cl0.b("{url}/v1/public/auth/unlink/{actionType}")
    ze0.a b(@s(encoded = true, value = "url") String str, @s("actionType") String str2);
}
