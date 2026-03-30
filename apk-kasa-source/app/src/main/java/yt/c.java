package yt;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.w;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.tapoiot.provider.ITapoIoTUiProvider;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TapoIoTUiProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Route(path = "/TapoIoTUi/common")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001c\u0010\u000e\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u001c\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0017"}, d2 = {"Lyt/c;", "Lcom/tplink/libbaseui/tapoiot/provider/ITapoIoTUiProvider;", "Landroid/content/Context;", "context", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Landroid/widget/ImageView;", "imageView", "Lpf0/j;", "O", "Landroid/app/Activity;", "activity", "", Device.DEVICE_MODEL, "u", "", "selectMode", "k", "deviceType", "", ExifInterface.GPS_DIRECTION_TRUE, "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c implements ITapoIoTUiProvider {
    @Override // com.tplink.libbaseui.tapoiot.provider.ITapoIoTUiProvider
    public void O(Context context, BaseALIoTDevice baseALIoTDevice, ImageView imageView) {
        j.h(context, "context");
        j.h(imageView, "imageView");
        q.t(context, baseALIoTDevice, imageView);
    }

    @Override // com.tplink.libbaseui.tapoiot.provider.ITapoIoTUiProvider
    public int T(String deviceType, String deviceModel) {
        return w.n(deviceType, deviceModel, true);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        ITapoIoTUiProvider.a.a(this, context);
    }

    @Override // com.tplink.libbaseui.tapoiot.provider.ITapoIoTUiProvider
    public void k(Activity activity, boolean z11) {
        if (activity == null || !(activity instanceof MainActivity)) {
            return;
        }
        ((MainActivity) activity).bi(!z11);
    }

    @Override // com.tplink.libbaseui.tapoiot.provider.ITapoIoTUiProvider
    public void u(Activity activity, String str) {
        ns.a.a(activity, str);
    }
}
