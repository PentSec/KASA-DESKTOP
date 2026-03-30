package dv;

import android.app.Activity;
import android.text.TextUtils;
import com.tplink.iot.cloud.bean.share.result.ShareDeviceResult;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import s7.b;

/* JADX INFO: compiled from: DeviceShareUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static String a(Activity activity, String str) {
        int iD = d(str);
        if (str == null || EnumDeviceType.TAPO_CAMERA != EnumDeviceType.fromType(str)) {
            return activity.getString(R.string.share_device_share_device_limit_new, iD + "");
        }
        return activity.getString(R.string.share_device_share_device_limit_camera, iD + "");
    }

    public static String b(Activity activity, List<BaseALIoTDevice> list) {
        boolean z11 = false;
        boolean z12 = false;
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (baseALIoTDevice.getDeviceType() == null || !baseALIoTDevice.isTapoCamera()) {
                z12 = true;
            } else {
                z11 = true;
            }
        }
        int iD = d(null);
        int iD2 = d(EnumDeviceType.TAPO_CAMERA.getDeviceType());
        if (z11 && z12) {
            return activity.getString(R.string.share_device_share_devices_cameras_follow_limit, iD2 + "", iD + "");
        }
        if (z11) {
            return activity.getString(R.string.share_device_share_cameras_follow_limit, iD2 + "");
        }
        return activity.getString(R.string.share_device_share_devices_follow_limit, iD + "");
    }

    public static String c(TCDeviceUserInfoBean tCDeviceUserInfoBean) {
        if (!TextUtils.isEmpty(tCDeviceUserInfoBean.getNickname())) {
            return tCDeviceUserInfoBean.getNickname();
        }
        String cloudUserName = tCDeviceUserInfoBean.getCloudUserName();
        if (TextUtils.isEmpty(cloudUserName)) {
            return "";
        }
        int iIndexOf = cloudUserName.indexOf("@");
        return iIndexOf == -1 ? cloudUserName : cloudUserName.substring(0, iIndexOf);
    }

    public static int d(String str) {
        return ((TCDeviceRepository) b.a(u10.a.g(), TCDeviceRepository.class)).H(str);
    }

    public static String e(ShareDeviceResult shareDeviceResult) {
        int iIndexOf;
        if (shareDeviceResult == null) {
            return "";
        }
        if (!TextUtils.isEmpty(shareDeviceResult.getOwnerNickname())) {
            return shareDeviceResult.getOwnerNickname();
        }
        String ownerUsername = shareDeviceResult.getOwnerUsername();
        return (TextUtils.isEmpty(ownerUsername) || (iIndexOf = ownerUsername.indexOf("@")) == -1) ? "" : ownerUsername.substring(0, iIndexOf);
    }
}
