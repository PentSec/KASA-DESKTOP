package l70;

import android.webkit.WebSettings;
import kotlin.Metadata;

/* JADX INFO: compiled from: WebViewUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Landroid/webkit/WebSettings;", "Lpf0/j;", "a", "libtpinappmessaging_release"}, k = 2, mv = {1, 6, 0})
public final class m {
    public static final void a(WebSettings webSettings) {
        kotlin.jvm.internal.j.h(webSettings, "<this>");
        webSettings.setAllowFileAccess(false);
        webSettings.setAllowContentAccess(false);
        webSettings.setSavePassword(false);
    }
}
