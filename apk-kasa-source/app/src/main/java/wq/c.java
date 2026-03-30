package wq;

import android.app.Activity;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.iot.r;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplinkra.db.android.model.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DimmerPlugUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¨\u0006\u0014"}, d2 = {"Lwq/c;", "", "", Device.DEVICE_MODEL, "", "e", "", "c", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "d", "Landroid/app/Activity;", "activity", "Lwq/c$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "f", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f92253a = new c();

    /* JADX INFO: compiled from: DimmerPlugUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lwq/c$a;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();
    }

    private c() {
    }

    public static final List<String> c(String deviceModel) {
        if (j.c(r.h(deviceModel), "P135")) {
            List<String> p135AvatarValues = EnumIoTAvatarType.getP135AvatarValues();
            j.g(p135AvatarValues, "getP135AvatarValues()");
            return p135AvatarValues;
        }
        List<String> p135AvatarValues2 = EnumIoTAvatarType.getP135AvatarValues();
        j.g(p135AvatarValues2, "getP135AvatarValues()");
        return p135AvatarValues2;
    }

    public static final boolean e(String deviceModel) {
        return yc0.c.q(deviceModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(TPLongMaterialDialogV2 mQuitDialog, a aVar, View view) {
        j.h(mQuitDialog, "$mQuitDialog");
        mQuitDialog.dismiss();
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(TPLongMaterialDialogV2 mQuitDialog, View view) {
        j.h(mQuitDialog, "$mQuitDialog");
        mQuitDialog.dismiss();
    }

    public final boolean d(BaseALIoTDevice baseALIoTDevice) {
        return e(baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }

    public final void f(Activity activity, final a aVar) {
        if (activity == null) {
            return;
        }
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        builder.g(activity.getString(R.string.p135_connect_lamps_dialog_content)).l(R.string.action_exit, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: wq.a
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                c.g(tPLongMaterialDialogV2Create, aVar, view);
            }
        }).i(R.string.common_cancel, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: wq.b
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                c.h(tPLongMaterialDialogV2Create, view);
            }
        }).d(0, 0).setCancelable(true).c(true).create();
        if (tPLongMaterialDialogV2Create.isShowing()) {
            return;
        }
        tPLongMaterialDialogV2Create.show();
    }
}
