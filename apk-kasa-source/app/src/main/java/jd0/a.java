package jd0;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.RemoteViews;
import androidx.lifecycle.LiveData;
import com.google.gson.h;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.iot.cloud.bean.smart.common.SmartLogAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import ze0.q;

/* JADX INFO: compiled from: ShortcutAppWidgetHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b+\u0010,J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0014\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007J\b\u0010\u000f\u001a\u00020\u000eH\u0007J2\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J2\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u001a\u0010\u0019\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0007J\u001a\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0002J\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007J\u0014\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001f0\u001cH\u0007J\u0014\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001f0!H\u0007J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u001fH\u0007J\u001a\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0007J\u0018\u0010*\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0007¨\u0006-"}, d2 = {"Ljd0/a;", "", "Landroid/content/Context;", "context", "", "appWidgetId", "", "k", "shortcutId", "Lpf0/j;", "o", "h", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "i", "", "e", "avatar", "viewId", "Landroid/widget/RemoteViews;", "remoteViews", "l", "itemRemoteViews", "n", "Landroid/widget/ImageView;", "imageView", "m", "Landroid/graphics/drawable/Drawable;", "b", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/common/AsyncResult;", "a", "", "g", "Landroidx/lifecycle/LiveData;", "d", "c", "asyncResult", "smartId", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/RunShortCutResultBean;", "j", "Landroid/content/Intent;", "intent", "f", "<init>", "()V", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f79964a = new a();

    /* JADX INFO: renamed from: jd0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ShortcutAppWidgetHelper.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"jd0/a$a", "Lcom/google/gson/reflect/a;", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartLog;", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0561a extends com.google.gson.reflect.a<List<? extends SmartLog>> {
        C0561a() {
        }
    }

    private a() {
    }

    public static final q<AsyncResult> a(String shortcutId) {
        q<AsyncResult> qVarC = t10.c.c(shortcutId);
        j.g(qVarC, "execShortcut(shortcutId)");
        return qVarC;
    }

    private final Drawable b(Context context, String avatar) {
        Drawable drawableR = k80.a.f80703l.R(context, avatar);
        j.g(drawableR, "commonDeviceProvider.get…utByName(context, avatar)");
        return drawableR;
    }

    public static final List<SmartInfo> c() {
        List<SmartInfo> listE = t10.c.e();
        j.g(listE, "getShortcutList()");
        return listE;
    }

    public static final LiveData<List<SmartInfo>> d() {
        LiveData<List<SmartInfo>> liveDataF = t10.c.f();
        j.g(liveDataF, "getShortcutsLiveData()");
        return liveDataF;
    }

    public static final boolean e() {
        return t10.c.i();
    }

    public static final void f(Context context, Intent intent) {
        j.h(context, "context");
        j.h(intent, "intent");
        uz.a aVar = j80.b.a() ? new uz.a(context, "/main/main") : new uz.a(context, "/welcome/startup");
        aVar.a(67108864);
        aVar.b(zc0.a.translate_between_interface_bottom_in, zc0.a.translate_between_interface_bottom_out);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("com.tplink.tapo.EXTRA_FAILED_DEVICES");
        if (!(stringArrayListExtra == null || stringArrayListExtra.isEmpty())) {
            aVar.h("com.tplink.tapo.EXTRA_FAILED_DEVICES", stringArrayListExtra);
            aVar.e("com.tplink.tapo.EXTRA_SHORTCUT_NAME", intent.getStringExtra("com.tplink.tapo.EXTRA_SHORTCUT_NAME"));
        }
        aVar.j();
    }

    public static final q<List<SmartInfo>> g() {
        q<List<SmartInfo>> qVarK = t10.c.k();
        j.g(qVarK, "loadShortcutList()");
        return qVarK;
    }

    public static final void h(Context context, int i11) {
        j.h(context, "context");
        f.INSTANCE.a(context).g(i11);
    }

    public static final SmartInfo i(String shortcutId) {
        return t10.c.d(shortcutId);
    }

    public static final RunShortCutResultBean j(AsyncResult asyncResult, String smartId) {
        List<SmartLog> listI;
        Object next;
        j.h(asyncResult, "asyncResult");
        if (asyncResult.getCode() != 0) {
            return new RunShortCutResultBean(smartId, asyncResult.getCode());
        }
        h data = asyncResult.getData();
        if (data == null) {
            return new RunShortCutResultBean(smartId, 0);
        }
        try {
            com.google.gson.e eVarE = data.f().s("logs").e();
            j.g(eVarE, "data.asJsonObject.get(\"logs\").asJsonArray");
            listI = (List) xc0.b.c(eVarE, new C0561a().getType());
            if (listI == null) {
                listI = r.i();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            listI = r.i();
        }
        List<BaseALIoTDevice> value = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).Q0().getValue();
        if (value == null) {
            value = r.i();
        }
        ArrayList arrayList = new ArrayList();
        boolean z11 = true;
        for (SmartLog smartLog : listI) {
            if (smartLog.getCode() != 0) {
                SmartLogAction actionSetting = smartLog.getActionSetting();
                SmartThingAction thing = actionSetting != null ? actionSetting.getThing() : null;
                if (thing != null) {
                    Iterator<T> it = value.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (j.c(((BaseALIoTDevice) next).getDeviceId(), thing.getThingName())) {
                            break;
                        }
                    }
                    BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) next;
                    String deviceName = baseALIoTDevice != null ? baseALIoTDevice.getDeviceName() : null;
                    if (deviceName == null && (deviceName = thing.getNickname()) == null) {
                        deviceName = "";
                    }
                    arrayList.add(deviceName);
                }
                z11 = false;
            }
        }
        return z11 ? new RunShortCutResultBean(smartId, 0) : new RunShortCutResultBean(smartId, 0, arrayList);
    }

    public static final String k(Context context, int appWidgetId) {
        j.h(context, "context");
        return f.INSTANCE.a(context).e(appWidgetId);
    }

    public static final void l(Context context, String str, int i11, RemoteViews remoteViews, int i12) {
        j.h(context, "context");
        j.h(remoteViews, "remoteViews");
        remoteViews.setImageViewBitmap(i11, ed0.b.a(f79964a.b(context, str)));
    }

    public static final void m(String str, ImageView imageView) {
        j.h(imageView, "imageView");
        a aVar = f79964a;
        Context context = imageView.getContext();
        j.g(context, "imageView.context");
        imageView.setImageDrawable(aVar.b(context, str));
    }

    public static final void n(Context context, String str, int i11, RemoteViews itemRemoteViews, int i12) {
        j.h(context, "context");
        j.h(itemRemoteViews, "itemRemoteViews");
        itemRemoteViews.setImageViewBitmap(i11, ed0.b.a(f79964a.b(context, str)));
    }

    public static final void o(Context context, int i11, String shortcutId) {
        j.h(context, "context");
        j.h(shortcutId, "shortcutId");
        f.INSTANCE.a(context).d(i11, shortcutId);
    }
}
