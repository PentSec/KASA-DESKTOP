package com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.util.l;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pf0.h;

/* JADX INFO: compiled from: SmartPowerStripUIResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\u0007B\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartplug/multioutlet/swap/powerstrip/a;", "", "Landroid/content/Context;", "context", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Landroid/graphics/drawable/Drawable;", "a", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "kasaUserFormFactors", "<init>", "(Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;)V", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashMap<String, String> f17600c = i0.g(h.a(DeviceRegistry.SmartPlug.HS300, "ic_middle_of_power_strip"), h.a(DeviceRegistry.SmartPlug.KP303, "ic_middle_of_mini_power_strip"));

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final KasaUserFormFactors kasaUserFormFactors;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: SmartPowerStripUIResolver.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR0\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\fj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartplug/multioutlet/swap/powerstrip/a$a;", "", "Landroid/content/Context;", "context", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Landroid/graphics/drawable/Drawable;", "b", "a", "", "HS300_IMAGE", "Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "ICON_IMAGE_MAP", "Ljava/util/HashMap;", "KP303_IMAGE", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Drawable a(Context context, DeviceContext deviceContext) {
            j.h(context, "context");
            j.h(deviceContext, "deviceContext");
            return j.c(deviceContext.getModel(), DeviceRegistry.SmartPlug.HS300) ? ContextCompat.getDrawable(context, u7.h.ic_bottom_of_power_strip) : ContextCompat.getDrawable(context, u7.h.ic_bottom_of_mini_power_strip);
        }

        public final Drawable b(Context context, DeviceContext deviceContext) {
            j.h(context, "context");
            j.h(deviceContext, "deviceContext");
            return j.c(deviceContext.getModel(), DeviceRegistry.SmartPlug.HS300) ? ContextCompat.getDrawable(context, u7.h.ic_top_of_power_strip) : ContextCompat.getDrawable(context, u7.h.ic_top_of_mini_power_strip);
        }

        private Companion() {
        }
    }

    public a(KasaUserFormFactors kasaUserFormFactors) {
        j.h(kasaUserFormFactors, "kasaUserFormFactors");
        this.kasaUserFormFactors = kasaUserFormFactors;
    }

    public final Drawable a(Context context, DeviceContext deviceContext) {
        j.h(context, "context");
        j.h(deviceContext, "deviceContext");
        String str = f17600c.get(deviceContext.getModel());
        if (str == null) {
            str = "ic_middle_of_mini_power_strip";
        }
        int iC = l.c(context, this.kasaUserFormFactors.getImageResourceKey(str, context));
        if (iC != 0) {
            return ContextCompat.getDrawable(context, iC);
        }
        return null;
    }
}
