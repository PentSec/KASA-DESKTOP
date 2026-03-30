package com.tplink.libbaseui.tapoiot.provider;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;

/* JADX INFO: compiled from: ITapoIoTUiProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u001c\u0010\u000e\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH&J\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000fH&J\u001c\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH&¨\u0006\u0015"}, d2 = {"Lcom/tplink/libbaseui/tapoiot/provider/ITapoIoTUiProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Landroid/content/Context;", "context", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Landroid/widget/ImageView;", "imageView", "Lpf0/j;", "O", "Landroid/app/Activity;", "activity", "", Device.DEVICE_MODEL, "u", "", "selectMode", "k", "deviceType", "", ExifInterface.GPS_DIRECTION_TRUE, "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface ITapoIoTUiProvider extends IProvider {

    /* JADX INFO: compiled from: ITapoIoTUiProvider.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static void a(ITapoIoTUiProvider iTapoIoTUiProvider, Context context) {
            qb0.a.b("ITapoIoTUiProvider init");
        }
    }

    void O(Context context, BaseALIoTDevice baseALIoTDevice, ImageView imageView);

    int T(String deviceType, String deviceModel);

    void k(Activity activity, boolean z11);

    void u(Activity activity, String str);
}
