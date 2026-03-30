package gd0;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.appwidget.MainAppWidgetProvider;
import com.tplink.hellotp.appwidget.scenes.single.SingleSceneWidgetProvider;
import com.tplink.iot.cloud.bean.common.AsyncResult;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import com.tplink.libwidgetui.enumerate.EnumActionState;
import df0.g;
import df0.l;
import java.util.ArrayList;
import java.util.List;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: MultiShortcutsAppWidgetController.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f76572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tplink.libwidgetui.multishortcutswidget.a f76573b = new com.tplink.libwidgetui.multishortcutswidget.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f76574c;

    public e(Context context, boolean z11) {
        this.f76572a = context;
        this.f76574c = z11;
    }

    private void f(@Nullable final String str, final int i11, final String str2) {
        if (!TextUtils.isEmpty(str)) {
            jd0.a.a(str).q0(new l() { // from class: gd0.a
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f76563a.l((Throwable) obj);
                }
            }).G(new g() { // from class: gd0.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f76564a.m(str, i11, str2, (AsyncResult) obj);
                }
            }).E(new g() { // from class: gd0.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f76568a.n(str, i11, (Throwable) obj);
                }
            }).L0();
        } else {
            ed0.d.a("execShortcutActual", "shortcutId empty");
            o(str, i11, EnumActionState.SUCCESS);
        }
    }

    private TCAccountRepository g() {
        return (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
    }

    private Intent h(int i11, EnumActionState enumActionState) {
        String packageName = this.f76572a.getPackageName();
        Intent intent = this.f76574c ? new Intent(this.f76572a, (Class<?>) SingleSceneWidgetProvider.class) : new Intent(this.f76572a, (Class<?>) MainAppWidgetProvider.class);
        intent.setAction("com.tplink.tapo.ACTION_STATE_UPDATE");
        intent.putExtra("com.tplink.tapo.EXTRA_ACTION_STATE", enumActionState.getValue());
        intent.putExtra("appWidgetId", i11);
        intent.setPackage(packageName);
        return intent;
    }

    private TPIoTClientManager i() {
        return (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void m(AsyncResult asyncResult, String str, int i11, String str2) {
        RunShortCutResultBean runShortCutResultBeanJ = jd0.a.j(asyncResult, str);
        if (runShortCutResultBeanJ.getCode() == 404) {
            o(str, i11, EnumActionState.FAILURE);
            return;
        }
        if (!runShortCutResultBeanJ.isSuccess()) {
            o(str, i11, EnumActionState.FAILURE);
            return;
        }
        List<String> failedDeviceNames = runShortCutResultBeanJ.getFailedDeviceNames();
        if (failedDeviceNames == null || failedDeviceNames.isEmpty()) {
            o(str, i11, EnumActionState.SUCCESS);
        } else {
            p(i11, str2, failedDeviceNames);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t k(Throwable th2, Boolean bool) throws Exception {
        return q.L(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ ze0.t l(final java.lang.Throwable r5) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.tplink.cloud.define.CloudException
            r1 = 1
            if (r0 == 0) goto L14
            r0 = r5
            com.tplink.cloud.define.CloudException r0 = (com.tplink.cloud.define.CloudException) r0
            int r0 = r0.getErrCode()
            boolean r0 = r10.a.b(r0)
            if (r0 == 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = 0
        L15:
            boolean r2 = r5 instanceof com.tplink.iot.cloud.exception.IoTCloudException
            if (r2 == 0) goto L2b
            r2 = r5
            com.tplink.iot.cloud.exception.IoTCloudException r2 = (com.tplink.iot.cloud.exception.IoTCloudException) r2
            int r3 = r2.getCode()
            com.google.gson.h r2 = r2.getData()
            boolean r2 = cq.a.b(r3, r2)
            if (r2 == 0) goto L2b
            goto L2c
        L2b:
            r1 = r0
        L2c:
            if (r1 == 0) goto L4b
            com.tplink.libcloud.repository.TCAccountRepository r0 = r4.g()
            r0.S()
            com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager r0 = r4.i()
            m10.a r1 = com.tplink.libbaseui.base.core.h.b()
            ze0.q r0 = r0.B0(r1)
            gd0.d r1 = new gd0.d
            r1.<init>()
            ze0.q r5 = r0.P(r1)
            return r5
        L4b:
            ze0.q r5 = ze0.q.L(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gd0.e.l(java.lang.Throwable):ze0.t");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(String str, int i11, Throwable th2) throws Exception {
        o(str, i11, EnumActionState.FAILURE);
        ed0.d.a("execShortcutActual fail", th2.getMessage());
    }

    private void o(String str, int i11, EnumActionState enumActionState) {
        if (!this.f76574c) {
            this.f76573b.e(str, i11, enumActionState);
        }
        this.f76572a.sendBroadcast(h(i11, enumActionState));
    }

    private void p(int i11, String str, List<String> list) {
        Intent intentH = h(i11, EnumActionState.FAILURE);
        intentH.putStringArrayListExtra("com.tplink.tapo.EXTRA_FAILED_DEVICES", new ArrayList<>(list));
        intentH.putExtra("com.tplink.tapo.EXTRA_SHORTCUT_NAME", str);
        this.f76572a.sendBroadcast(intentH);
    }

    public void e(@Nullable String str, int i11, String str2) {
        f(str, i11, str2);
    }
}
