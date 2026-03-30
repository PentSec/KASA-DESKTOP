package yc0;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.lang.e;

/* JADX INFO: compiled from: AppConstant.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f93207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f93208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f93209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f93210d;

    static {
        ArrayList arrayList = new ArrayList();
        EnumDeviceType enumDeviceType = EnumDeviceType.KASA_PLUG;
        EnumDeviceType enumDeviceType2 = EnumDeviceType.KASA_BULB;
        EnumDeviceType enumDeviceType3 = EnumDeviceType.KASA_CAMERA;
        EnumDeviceType enumDeviceType4 = EnumDeviceType.KASA_HUB;
        EnumDeviceType enumDeviceType5 = EnumDeviceType.TAPO_REMODEL_KASA_HUB;
        EnumDeviceType enumDeviceType6 = EnumDeviceType.TAPO_REMODEL_KASA_ENERGY;
        EnumDeviceType enumDeviceType7 = EnumDeviceType.TAPO_REMODEL_KASA_PLUG;
        EnumDeviceType enumDeviceType8 = EnumDeviceType.TAPO_REMODEL_KASA_SWITCH;
        EnumDeviceType enumDeviceType9 = EnumDeviceType.TAPO_SENSOR;
        arrayList.addAll(Arrays.asList(enumDeviceType.getDeviceType(), enumDeviceType2.getDeviceType(), enumDeviceType3.getDeviceType(), enumDeviceType4.getDeviceType(), EnumDeviceType.KASA_RANGE_EXTENDER.getDeviceType(), EnumDeviceType.KASA_RE_PLUG.getDeviceType(), EnumDeviceType.KASA_SMART_ROUTER.getDeviceType(), enumDeviceType5.getDeviceType(), enumDeviceType6.getDeviceType(), enumDeviceType7.getDeviceType(), enumDeviceType8.getDeviceType(), enumDeviceType9.getDeviceType()));
        f93207a = (String[]) arrayList.toArray(new String[0]);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(Arrays.asList(enumDeviceType5.getDeviceType(), enumDeviceType6.getDeviceType(), enumDeviceType7.getDeviceType(), enumDeviceType8.getDeviceType(), enumDeviceType9.getDeviceType()));
        f93208b = (String[]) arrayList2.toArray(new String[0]);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(Arrays.asList(enumDeviceType.getDeviceType(), enumDeviceType2.getDeviceType(), enumDeviceType3.getDeviceType(), enumDeviceType4.getDeviceType(), enumDeviceType5.getDeviceType(), enumDeviceType6.getDeviceType(), enumDeviceType7.getDeviceType(), enumDeviceType8.getDeviceType(), enumDeviceType9.getDeviceType()));
        f93209c = (String[]) arrayList3.toArray(new String[0]);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(Arrays.asList(enumDeviceType5.getDeviceType(), enumDeviceType7.getDeviceType(), enumDeviceType8.getDeviceType()));
        f93210d = (String[]) arrayList4.toArray(new String[0]);
    }

    public static String[] a() {
        return f93208b;
    }

    public static String b() {
        String[] strArr = f93207a;
        if (strArr.length == 0) {
            return null;
        }
        return e.e(strArr, SSLClient.COMMA);
    }

    public static String c(String... strArr) {
        if (strArr.length == 0) {
            return null;
        }
        return TextUtils.join(SSLClient.COMMA, strArr);
    }

    public static List<String> d() {
        return Arrays.asList(f93209c);
    }

    public static List<String> e() {
        return Arrays.asList(f93210d);
    }
}
