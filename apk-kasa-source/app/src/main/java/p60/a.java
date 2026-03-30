package p60;

import cl0.o;
import cl0.s;
import com.tplink.libtpgoogleassistant.bean.params.AuthCodeParams;
import com.tplink.libtpgoogleassistant.bean.result.AuthCodeResult;
import com.tplink.libtpgoogleassistant.bean.result.AuthResult;
import ze0.q;

/* JADX INFO: compiled from: OAuthApi.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @o("{url}/oauth2/api/getAuthCode")
    q<AuthResult<AuthCodeResult>> a(@s(encoded = true, value = "url") String str, @cl0.a AuthCodeParams authCodeParams);
}
