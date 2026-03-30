package f40;

import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import com.google.gson.Gson;
import com.tplink.libtpanalytics.bean.AppUpdateParams;
import com.tplink.libtpanalytics.bean.EncryptedEventParam;
import com.tplink.libtpanalytics.bean.ExceptionParams;
import com.tplink.libtpanalytics.bean.GAParams;
import com.tplink.libtpanalytics.bean.OSUpdateParams;
import com.tplink.libtpanalytics.bean.PlaintextEventParam;
import com.tplink.libtpanalytics.bean.ScreenViewParams;
import w30.f;

/* JADX INFO: compiled from: EventFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Gson f75666a = new Gson();

    public static <T> d40.b a(b<T> bVar) {
        d40.b bVar2;
        String strB;
        bVar2 = new d40.b();
        bVar2.u(bVar.a());
        bVar2.w(PointerIconCompat.TYPE_GRABBING);
        i40.b.b(bVar2, bVar.c());
        strB = bVar.c().e().b();
        String strA = bVar.a();
        strA.hashCode();
        switch (strA) {
            case "app_exception":
                ExceptionParams exceptionParams = (ExceptionParams) bVar.b();
                EncryptedEventParam encryptedEventParam = new EncryptedEventParam();
                encryptedEventParam.setNetWorkType(bVar.c().e().i());
                if (!TextUtils.isEmpty(strB)) {
                    encryptedEventParam.setAccountId(strB);
                }
                encryptedEventParam.setScreenClass(i40.a.f().g());
                encryptedEventParam.setContent(exceptionParams.getContent());
                PlaintextEventParam plaintextEventParam = new PlaintextEventParam();
                plaintextEventParam.setSessionId(f.a().b());
                plaintextEventParam.setScreenClass(j40.b.d(i40.a.f().g()));
                plaintextEventParam.setExceptionTimeStamp(exceptionParams.getExceptionTime());
                Gson gson = f75666a;
                bVar2.s(gson.u(encryptedEventParam));
                bVar2.y(gson.u(plaintextEventParam));
                return bVar2;
            case "user_engagement":
            case "session_start":
            case "enter_foreground":
            case "enter_background":
                EncryptedEventParam encryptedEventParam2 = new EncryptedEventParam();
                encryptedEventParam2.setNetWorkType(bVar.c().e().i());
                encryptedEventParam2.setScreenClass(i40.a.f().g());
                if (!TextUtils.isEmpty(strB)) {
                    encryptedEventParam2.setAccountId(strB);
                }
                PlaintextEventParam plaintextEventParam2 = new PlaintextEventParam();
                plaintextEventParam2.setSessionId(f.a().b());
                plaintextEventParam2.setScreenClass(j40.b.d(i40.a.f().g()));
                Gson gson2 = f75666a;
                bVar2.s(gson2.u(encryptedEventParam2));
                bVar2.y(gson2.u(plaintextEventParam2));
                return bVar2;
            case "screen_view":
                ScreenViewParams screenViewParams = (ScreenViewParams) bVar.b();
                String lastScreenClass = screenViewParams.getLastScreenClass();
                EncryptedEventParam encryptedEventParam3 = new EncryptedEventParam();
                encryptedEventParam3.setNetWorkType(bVar.c().e().i());
                if (TextUtils.isEmpty(screenViewParams.getScreenClass())) {
                    encryptedEventParam3.setScreenClass(i40.a.f().g());
                } else {
                    encryptedEventParam3.setScreenClass(screenViewParams.getScreenClass());
                }
                if (!TextUtils.isEmpty(lastScreenClass)) {
                    encryptedEventParam3.setLastScreenClass(lastScreenClass);
                }
                if (!TextUtils.isEmpty(strB)) {
                    encryptedEventParam3.setAccountId(strB);
                }
                PlaintextEventParam plaintextEventParam3 = new PlaintextEventParam();
                plaintextEventParam3.setSessionId(f.a().b());
                if (TextUtils.isEmpty(screenViewParams.getScreenClass())) {
                    plaintextEventParam3.setScreenClass(j40.b.d(i40.a.f().g()));
                } else {
                    plaintextEventParam3.setScreenClass(j40.b.d(screenViewParams.getScreenClass()));
                }
                if (!TextUtils.isEmpty(lastScreenClass)) {
                    plaintextEventParam3.setLastScreenClass(j40.b.d(lastScreenClass));
                }
                Gson gson3 = f75666a;
                bVar2.s(gson3.u(encryptedEventParam3));
                bVar2.y(gson3.u(plaintextEventParam3));
                return bVar2;
            case "app_launch":
                EncryptedEventParam encryptedEventParam4 = new EncryptedEventParam();
                encryptedEventParam4.setNetWorkType(bVar.c().e().i());
                if (!TextUtils.isEmpty(strB)) {
                    encryptedEventParam4.setAccountId(strB);
                }
                PlaintextEventParam plaintextEventParam4 = new PlaintextEventParam();
                plaintextEventParam4.setSessionId(f.a().b());
                Gson gson4 = f75666a;
                bVar2.s(gson4.u(encryptedEventParam4));
                bVar2.y(gson4.u(plaintextEventParam4));
                return bVar2;
            case "app_update":
                AppUpdateParams appUpdateParams = (AppUpdateParams) bVar.b();
                EncryptedEventParam encryptedEventParam5 = new EncryptedEventParam();
                encryptedEventParam5.setNetWorkType(bVar.c().e().i());
                encryptedEventParam5.setLastVersion(appUpdateParams.getLastVersion());
                if (!TextUtils.isEmpty(strB)) {
                    encryptedEventParam5.setAccountId(strB);
                }
                PlaintextEventParam plaintextEventParam5 = new PlaintextEventParam();
                plaintextEventParam5.setSessionId(f.a().b());
                Gson gson5 = f75666a;
                bVar2.s(gson5.u(encryptedEventParam5));
                bVar2.y(gson5.u(plaintextEventParam5));
                return bVar2;
            case "os_update":
                OSUpdateParams oSUpdateParams = (OSUpdateParams) bVar.b();
                EncryptedEventParam encryptedEventParam6 = new EncryptedEventParam();
                encryptedEventParam6.setNetWorkType(bVar.c().e().i());
                encryptedEventParam6.setLastVersion(oSUpdateParams.getLastVersion());
                if (!TextUtils.isEmpty(strB)) {
                    encryptedEventParam6.setAccountId(strB);
                }
                PlaintextEventParam plaintextEventParam6 = new PlaintextEventParam();
                plaintextEventParam6.setSessionId(f.a().b());
                Gson gson6 = f75666a;
                bVar2.s(gson6.u(encryptedEventParam6));
                bVar2.y(gson6.u(plaintextEventParam6));
                return bVar2;
            case "ga_event":
                GAParams gAParams = (GAParams) bVar.b();
                String category = gAParams.getCategory();
                String action = gAParams.getAction();
                String label = gAParams.getLabel();
                String value = gAParams.getValue();
                EncryptedEventParam encryptedEventParam7 = new EncryptedEventParam();
                encryptedEventParam7.setNetWorkType(bVar.c().e().i());
                encryptedEventParam7.setScreenClass(i40.a.f().g());
                encryptedEventParam7.setCategory(category);
                encryptedEventParam7.setAction(action);
                if (!TextUtils.isEmpty(label)) {
                    encryptedEventParam7.setLabel(label);
                }
                if (!TextUtils.isEmpty(value)) {
                    encryptedEventParam7.setValue(value);
                }
                if (!TextUtils.isEmpty(strB)) {
                    encryptedEventParam7.setAccountId(strB);
                }
                PlaintextEventParam plaintextEventParam7 = new PlaintextEventParam();
                plaintextEventParam7.setSessionId(f.a().b());
                plaintextEventParam7.setScreenClass(j40.b.d(i40.a.f().g()));
                plaintextEventParam7.setCategory(j40.b.d(category));
                plaintextEventParam7.setAction(j40.b.d(action));
                Gson gson7 = f75666a;
                bVar2.s(gson7.u(encryptedEventParam7));
                bVar2.y(gson7.u(plaintextEventParam7));
                return bVar2;
            default:
                return null;
        }
    }
}
