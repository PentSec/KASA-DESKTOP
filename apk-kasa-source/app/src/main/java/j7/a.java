package j7;

import android.app.Application;
import android.os.Trace;
import android.util.Log;
import com.tplink.common.a;
import com.tplink.common.g;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.h;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.DependencyInitializer;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTMain;
import com.tplinkra.iot.config.AppServerParams;
import com.tplinkra.tplink.appserver.AppServerFactory;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: KasaConfigUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f79903a = "a";

    /* JADX INFO: renamed from: j7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KasaConfigUtils.java */
    class C0555a implements DependencyInitializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f79904a;

        C0555a(Application application) {
            this.f79904a = application;
        }

        @Override // com.tplinkra.iot.DependencyInitializer
        public void initialize() {
            AppServerFactory.b(a.b(), qm.a.b(this.f79904a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AppServerParams b() {
        AppServerParams appServerParams = new AppServerParams();
        appServerParams.setTerminalID(h.f64140b);
        appServerParams.setOsPlatform(h.f64141c);
        appServerParams.setNetworkType(g.b(AppContext.f64084c));
        appServerParams.setLocale(com.tplink.common.h.e());
        appServerParams.setAppName(h.f64139a);
        appServerParams.setAppVersion(h.f64142d);
        appServerParams.setBrand("TPLINK");
        a.Companion companion = com.tplink.common.a.INSTANCE;
        appServerParams.setTermModel(companion.d());
        appServerParams.setTermName(companion.b());
        appServerParams.setTermMeta("1");
        return appServerParams;
    }

    public static void c(Application application) {
        try {
            IOTMain.initializer().usingConfig(d()).usingDependencyInitializer(new C0555a(application)).init();
        } catch (Exception e11) {
            Log.e(f79903a, e11.getMessage(), e11);
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_INITIALIZATION_FAILED), "SDK Configuration failed", e11);
        }
    }

    private static String d() {
        String str;
        Trace.beginSection("KasaConfigUtils#readConfiguration");
        try {
            InputStream inputStreamOpen = AppContext.f64084c.getResources().getAssets().open("sdkconfig.xml");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            str = new String(bArr, "UTF-8");
        } catch (IOException e11) {
            Log.e(f79903a, e11.getMessage(), e11);
            str = null;
        }
        Trace.endSection();
        return str;
    }
}
