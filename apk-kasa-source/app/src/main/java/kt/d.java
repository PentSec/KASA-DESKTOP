package kt;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.model.about.DeviceInfo;
import com.tplink.iot.model.about.FaqsParamBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentExtraInfoBean;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: FeedbackUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static String a() {
        return x00.a.a();
    }

    private static FaqsParamBean b(Context context, String str) {
        String nickName;
        String cloudUserName;
        String str2;
        String str3;
        TCAccountBean tCAccountBeanE = u10.a.g().e();
        String strB = g0.b(context);
        String str4 = new SimpleDateFormat("yyyyMMdd").format((Date) new Timestamp(System.currentTimeMillis()));
        String strA = g0.a(context);
        String strD = g0.d(context);
        String lowerCase = vz.b.f91870a.toLowerCase();
        String str5 = "";
        if (tCAccountBeanE != null) {
            cloudUserName = tCAccountBeanE.getCloudUserName() == null ? "" : tCAccountBeanE.getCloudUserName();
            nickName = tCAccountBeanE.getNickName() == null ? "" : tCAccountBeanE.getNickName();
        } else {
            nickName = "";
            cloudUserName = nickName;
        }
        String str6 = Build.BRAND;
        if (str6 != null && (str2 = Build.MODEL) != null && (str3 = Build.DEVICE) != null) {
            str5 = str6 + SSLClient.WHITE_SPACE + str2 + "(" + str3 + ")";
        }
        FaqsParamBean faqsParamBean = new FaqsParamBean();
        faqsParamBean.setModeltype("Tapo");
        faqsParamBean.setArea(strB);
        faqsParamBean.setTimeStamp(str4);
        faqsParamBean.setCountry(strA);
        faqsParamBean.setAppVersion(strD);
        faqsParamBean.setMobileOsVersion(lowerCase);
        faqsParamBean.setId(cloudUserName);
        faqsParamBean.setName(nickName);
        faqsParamBean.setMobileType(str5);
        faqsParamBean.setTotalProductType(str);
        return faqsParamBean;
    }

    public static String c(Context context, List<BaseALIoTDevice> list, String str) {
        FaqsParamBean faqsParamBeanB = b(context, str);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice != null && !TextUtils.isEmpty(baseALIoTDevice.getDeviceModel())) {
                    DeviceInfo deviceInfo = new DeviceInfo();
                    deviceInfo.setMac(xc0.d.a(baseALIoTDevice.getDeviceMac()));
                    deviceInfo.setHardwareVersion(baseALIoTDevice.getDeviceHwVer());
                    deviceInfo.setFirmwareVersion(baseALIoTDevice.getDeviceFwVer());
                    deviceInfo.setProductModel(baseALIoTDevice.getDeviceModel());
                    deviceInfo.setProductType(baseALIoTDevice.getDeviceType());
                    arrayList.add(deviceInfo);
                }
            }
        }
        faqsParamBeanB.setDeviceInfoList(arrayList);
        return new Gson().u(faqsParamBeanB);
    }

    public static String d(Context context) {
        return e(context, null);
    }

    public static String e(Context context, QuickSetupComponentExtraInfoBean quickSetupComponentExtraInfoBean) {
        FaqsParamBean faqsParamBeanB = b(context, "");
        ArrayList arrayList = new ArrayList();
        if (quickSetupComponentExtraInfoBean != null && !TextUtils.isEmpty(quickSetupComponentExtraInfoBean.getDeviceModel())) {
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.setMac("");
            deviceInfo.setHardwareVersion("");
            deviceInfo.setFirmwareVersion("");
            deviceInfo.setProductModel(quickSetupComponentExtraInfoBean.getDeviceModel());
            arrayList.add(deviceInfo);
        }
        faqsParamBeanB.setDeviceInfoList(arrayList);
        return new Gson().u(faqsParamBeanB);
    }

    public static String f(String str) {
        return "https://www.tapo.com/app/#/support-center/?productType=" + str + a();
    }

    public static String g() {
        return x00.a.b();
    }

    public static String h() {
        return "https://www.tapo.com/app/user-improvement-program/" + g() + MqttTopic.TOPIC_LEVEL_SEPARATOR;
    }
}
