package com.tplink.hellotp.features.device.deviceportrait;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.dimmerslidingbar.DimmerSlidingBar;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class DevicePortraitRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, List<String>> f15270b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f15271c = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.deviceportrait.DevicePortraitRepository.1
        {
            add(DeviceRegistry.SmartPlug.KP105);
            add(DeviceRegistry.SmartPlug.KP115);
            add(DeviceRegistry.SmartPlug.KP125);
            add(DeviceRegistry.SmartPlug.EP25);
            add(DeviceRegistry.SmartPlug.EP10);
            add(DeviceRegistry.SmartPlug.HS103);
            add(DeviceRegistry.SmartPlug.HS105);
            add(DeviceRegistry.SmartPlug.KP100);
            add(DeviceRegistry.SmartPlug.HS107);
            add(DeviceRegistry.SmartPlug.HS200);
            add(DeviceRegistry.SmartPlug.KS200M);
            add(DeviceRegistry.SmartPlug.HS210);
            add(DeviceRegistry.SmartPlug.HS220);
            add(DeviceRegistry.SmartPlug.KS220M);
            add(DeviceRegistry.SmartPlug.ES20M);
            add(DeviceRegistry.SmartPlug.KS230);
            add(DeviceRegistry.SmartPlug.KS200);
            add(DeviceRegistry.SmartPlug.KS220);
            add(DeviceRegistry.SmartPlug.HS300);
            add(DeviceRegistry.SmartPlug.KP200);
            add(DeviceRegistry.SmartPlug.KP303);
            add(DeviceRegistry.SmartPlug.KP400);
            add(DeviceRegistry.SmartPlug.EP40A);
            add(DeviceRegistry.SmartPlug.EP40);
            add(DeviceRegistry.SmartPlug.ES10);
            add(DeviceRegistry.SmartPlug.KP405);
            add(DeviceRegistry.SmartPlug.KP401);
            add(DeviceRegistry.Light.KL430);
            add(DeviceRegistry.Light.KL400L5);
            add(DeviceRegistry.Light.KL400L10);
            add(DeviceRegistry.Light.KL420L5);
            add(DeviceRegistry.Light.LB200);
            add(DeviceRegistry.Light.LB230);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f15272a;

    public DevicePortraitRepository(Context context) {
        f(context.getResources());
        this.f15272a = new b(context);
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strI = i(str);
        if (f15271c.contains(strI)) {
            return strI;
        }
        return null;
    }

    private String d(DeviceContext deviceContext) {
        String deviceType = deviceContext.getDeviceType();
        String strA = a(deviceContext.getModel());
        if (TextUtils.isEmpty(strA)) {
            return deviceType;
        }
        return deviceType + "." + strA;
    }

    private void f(Resources resources) {
        DeviceDefaultPortraitNames[] deviceDefaultPortraitNamesArr;
        if (!f15270b.isEmpty() || (deviceDefaultPortraitNamesArr = (DeviceDefaultPortraitNames[]) JsonUtils.c(g(resources), DeviceDefaultPortraitNames[].class)) == null) {
            return;
        }
        for (DeviceDefaultPortraitNames deviceDefaultPortraitNames : deviceDefaultPortraitNamesArr) {
            f15270b.put(deviceDefaultPortraitNames.getDeviceKey(), deviceDefaultPortraitNames.getPortraitNames());
        }
    }

    private String g(Resources resources) {
        try {
            InputStream inputStreamOpen = resources.getAssets().open("deviceicons/device_icon.json");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return new String(bArr, "UTF-8");
        } catch (IOException e11) {
            r.c(DimmerSlidingBar.class.getSimpleName(), e11.getMessage(), e11);
            return null;
        }
    }

    private static String i(String str) {
        return str.contains(".") ? str.split("[.]")[0] : str;
    }

    public String b(Context context) {
        return this.f15272a.a(context);
    }

    @Nullable
    public List<a> c(DeviceContext deviceContext) {
        String strD = d(deviceContext);
        Map<String, List<String>> map = f15270b;
        if (map.containsKey(strD)) {
            return a.b(map.get(strD));
        }
        return null;
    }

    @Nullable
    public a e(DeviceContext deviceContext) {
        return this.f15272a.b(deviceContext);
    }

    public void h(DeviceContext deviceContext, a aVar) {
        this.f15272a.c(deviceContext, aVar);
    }
}
