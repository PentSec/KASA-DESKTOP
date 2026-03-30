package com.tplink.hellotp.data.colorpreset;

import android.content.res.Resources;
import androidx.core.app.NotificationManagerCompat;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.model.ColorPreset;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.util.IOTUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlin.text.d;
import kotlinx.coroutines.v0;
import td0.b;

/* JADX INFO: compiled from: ColorPresetRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/data/colorpreset/ColorPresetRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/colorpreset/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/model/ColorPreset;", "P0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "Q0", "p0", "Landroid/content/res/Resources;", "l", "Landroid/content/res/Resources;", "getResource", "()Landroid/content/res/Resources;", "resource", "<init>", "(Landroid/content/res/Resources;)V", "m", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPresetRepositoryImpl extends l8.a implements a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f10741n;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Resources resource;

    static {
        String simpleName = ColorPresetRepositoryImpl.class.getSimpleName();
        j.g(simpleName, "ColorPresetRepositoryImpl::class.java.simpleName");
        f10741n = simpleName;
    }

    public ColorPresetRepositoryImpl(Resources resource) {
        j.h(resource, "resource");
        this.resource = resource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object P0(DeviceContext deviceContext, c<? super List<ColorPreset>> cVar) throws IOTRuntimeException {
        return kotlinx.coroutines.j.g(v0.b(), new ColorPresetRepositoryImpl$loadPredefinedColorFromJsonFile$2(this, deviceContext, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Q0(DeviceContext deviceContext) throws IOException {
        String str;
        String str2 = null;
        if (b.O(deviceContext)) {
            str = "400_color_preset.json";
        } else {
            str = j.c(DeviceRegistry.Light.KL420L5, deviceContext != null ? deviceContext.getModel() : null) ? "kl420_color_preset.json" : "color_preset.json";
        }
        InputStream inputStreamOpen = this.resource.getAssets().open(str);
        j.g(inputStreamOpen, "resource.assets\n                .open(path)");
        try {
            try {
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                inputStreamOpen.close();
                String str3 = new String(bArr, d.UTF_8);
                inputStreamOpen.close();
                str2 = str3;
            } catch (Exception unused) {
                IOTUtils.e(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, "Failed to load color presets");
                inputStreamOpen.close();
            }
            return str2;
        } catch (Throwable th2) {
            inputStreamOpen.close();
            throw th2;
        }
    }

    @Override // com.tplink.hellotp.data.colorpreset.a
    public Object p0(DeviceContext deviceContext, c<? super List<ColorPreset>> cVar) throws IOTRuntimeException {
        return kotlinx.coroutines.j.g(v0.b(), new ColorPresetRepositoryImpl$getAllColors$2(this, deviceContext, null), cVar);
    }
}
