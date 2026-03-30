package com.tplink.iot.Utils;

import android.content.Context;
import androidx.lifecycle.MediatorLiveData;
import com.google.gson.Gson;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraLiveConfigManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b1\u00102J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002J\u001a\u0010\n\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tJ\u001e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\rR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R$\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0017\u00100\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010\u001b\u001a\u0004\b\u0015\u0010/¨\u00063"}, d2 = {"Lcom/tplink/iot/Utils/g;", "", "Lcom/tplink/iot/Utils/f;", "d", "config", "Lpf0/j;", "e", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "a", "", "singleScreen", "", "deviceIDMD5List", "c", "Landroid/content/Context;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "b", "Ljava/lang/String;", "getMainDeviceIdMD5", "()Ljava/lang/String;", "mainDeviceIdMD5", "tag", "Z", "isDebug", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "Lzb0/a;", "f", "Lzb0/a;", "sp", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "g", "Ljava/util/List;", "existedDeviceList", "h", "Lcom/tplink/iot/Utils/f;", "preConfig", "i", "Ljava/util/ArrayList;", "existedDeviceIDMD5List", "j", "()Z", "isSingleScreen", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mainDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isDebug;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Gson gson;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final zb0.a sp;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<ALCameraDevice> existedDeviceList;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final CameraLiveConfig preConfig;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> existedDeviceIDMD5List;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean isSingleScreen;

    /* JADX INFO: compiled from: CameraLiveConfigManager.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/tplink/iot/Utils/g$a", "Lcom/google/gson/reflect/a;", "Lcom/tplink/iot/Utils/f;", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.google.gson.reflect.a<CameraLiveConfig> {
        a() {
        }
    }

    public g(Context context, String mainDeviceIdMD5) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(mainDeviceIdMD5, "mainDeviceIdMD5");
        this.context = context;
        this.mainDeviceIdMD5 = mainDeviceIdMD5;
        this.tag = "CameraLiveConfigManager";
        this.isDebug = true;
        this.gson = new Gson();
        this.sp = new zb0.a(context, "CameraLiveConfig");
        this.existedDeviceIDMD5List = new ArrayList<>();
        this.preConfig = d();
        this.isSingleScreen = true;
        MediatorLiveData<List<ALCameraDevice>> mediatorLiveDataA1 = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).a1();
        List<ALCameraDevice> value = mediatorLiveDataA1 != null ? mediatorLiveDataA1.getValue() : null;
        this.existedDeviceList = value == null ? new ArrayList<>() : value;
    }

    private final CameraLiveConfig d() {
        String strF = this.sp.f(this.mainDeviceIdMD5, "");
        if (this.isDebug) {
            qb0.a.d(this.tag, "read:" + strF);
        }
        return (CameraLiveConfig) this.gson.m(strF, new a().getType());
    }

    private final void e(CameraLiveConfig cameraLiveConfig) {
        String strU = this.gson.u(cameraLiveConfig);
        if (this.isDebug) {
            qb0.a.d(this.tag, "write:" + strU);
        }
        this.sp.k(this.mainDeviceIdMD5, strU);
    }

    public final ArrayList<String> a() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < 32; i11++) {
            arrayList.add(null);
        }
        if (this.preConfig == null) {
            if (this.isDebug) {
                qb0.a.d(this.tag, "get():无配置信息,直接返回");
            }
            arrayList.set(0, this.mainDeviceIdMD5);
            return arrayList;
        }
        Iterator<ALCameraDevice> it = this.existedDeviceList.iterator();
        while (it.hasNext()) {
            String deviceIdMD5 = it.next().getDeviceIdMD5();
            this.existedDeviceIDMD5List.add(deviceIdMD5);
            Integer num = this.preConfig.a().get(deviceIdMD5);
            if (num != null) {
                if (this.isDebug) {
                    qb0.a.d(this.tag, "get():位置" + num + " -> 播放设备" + deviceIdMD5);
                }
                arrayList.set(num.intValue(), deviceIdMD5);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsSingleScreen() {
        return this.isSingleScreen;
    }

    public final void c(boolean z11, List<String> deviceIDMD5List) {
        kotlin.jvm.internal.j.h(deviceIDMD5List, "deviceIDMD5List");
        if (deviceIDMD5List.contains(this.mainDeviceIdMD5)) {
            HashMap map = new HashMap();
            int size = deviceIDMD5List.size();
            for (int i11 = 0; i11 < size; i11++) {
                String str = deviceIDMD5List.get(i11);
                if (str != null) {
                    map.put(str, Integer.valueOf(i11));
                }
            }
            CameraLiveConfig cameraLiveConfig = this.preConfig;
            if (cameraLiveConfig != null) {
                HashMap<String, Integer> mapA = cameraLiveConfig.a();
                ArrayList<String> arrayList = new ArrayList();
                for (String str2 : mapA.keySet()) {
                    if (!this.existedDeviceIDMD5List.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
                if (this.isDebug) {
                    qb0.a.d(this.tag, "put(),unfoundedDeviceIDMD5List: " + h.b(arrayList));
                }
                for (String deviceIDMD5 : arrayList) {
                    Integer num = mapA.get(deviceIDMD5);
                    if (num == null) {
                        return;
                    }
                    int iIntValue = num.intValue();
                    if (!map.values().contains(Integer.valueOf(iIntValue))) {
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        kotlin.jvm.internal.j.g(deviceIDMD5, "deviceIDMD5");
                        map.put(deviceIDMD5, numValueOf);
                        if (this.isDebug) {
                            qb0.a.d(this.tag, "put():未扫描到的设备" + deviceIDMD5 + " -> 位置" + iIntValue);
                        }
                    }
                }
            }
            e(new CameraLiveConfig(z11, map));
        }
    }
}
