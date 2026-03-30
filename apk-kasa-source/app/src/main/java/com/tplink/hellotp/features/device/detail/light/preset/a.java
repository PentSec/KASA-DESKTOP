package com.tplink.hellotp.features.device.detail.light.preset;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.h;
import com.bumptech.glide.i;
import com.tplink.hellotp.ui.Size;
import com.tplink.hellotp.util.a0;
import com.tplinkra.db.android.model.LocalDBScene;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import u7.l;

/* JADX INFO: compiled from: LightPresetImageViewRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u001f\u0010 JD\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J2\u0010\u0014\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u001a\u0010\u001b\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J8\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bJ,\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tJ\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\u0005¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "", "Landroid/widget/ImageView;", "imageView", "", "", "colorList", "", "isColorPaintingEffect", "Lcom/bumptech/glide/i;", "glide", "Lcom/tplink/hellotp/ui/k;", "size", "Lpf0/j;", "h", "iv", "Landroid/graphics/drawable/Drawable;", "a", "", LocalDBScene.IMAGEURL, "j", "color", "i", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "g", "d", "c", "b", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f14344b;

    static {
        String simpleName = a.class.getSimpleName();
        j.g(simpleName, "LightPresetImageViewRend…er::class.java.simpleName");
        f14344b = simpleName;
    }

    private final Drawable a(ImageView iv2) {
        Drawable drawable = iv2.getDrawable();
        return drawable == null ? ContextCompat.getDrawable(iv2.getContext(), l.icon_lighting_effect_scene) : drawable;
    }

    public static /* synthetic */ void e(a aVar, ImageView imageView, DeviceContext deviceContext, LightState lightState, i iVar, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            iVar = null;
        }
        aVar.c(imageView, deviceContext, lightState, iVar);
    }

    private final int g(DeviceContext deviceContext, LightState lightState) {
        return ae.a.g(deviceContext, lightState);
    }

    private final void h(ImageView imageView, @ColorInt List<Integer> list, boolean z11, i iVar, Size size) {
        if (imageView != null) {
            if (iVar == null) {
                iVar = com.bumptech.glide.c.u(imageView.getContext());
                j.g(iVar, "with(iv.context)");
            }
            h<Drawable> hVarT = iVar.t(Integer.valueOf(u7.h.lighting_effect_transparent_image));
            j.g(hVarT, "internalGlide.load(R.dra…effect_transparent_image)");
            if (size != null) {
                if (size.getUnit() == 0) {
                    hVarT.f0(a0.e(size.getWidth()), a0.e(size.getHeight()));
                } else {
                    hVarT.f0(size.getWidth(), size.getHeight());
                }
            }
            h hVarH0 = hVarT.n(l.icon_lighting_effect_scene).h0(a(imageView));
            Context context = imageView.getContext();
            j.g(context, "iv.context");
            if (list == null) {
                list = r.i();
            }
            hVarH0.s0(new bd.d(context, list, z11)).I0(imageView);
        }
    }

    private final void i(ImageView imageView, int i11) {
        Drawable drawable;
        Drawable drawableMutate;
        if (imageView != null) {
            try {
                drawable = imageView.getDrawable();
            } catch (ClassCastException e11) {
                com.tplink.hellotp.util.r.b(f14344b, Log.getStackTraceString(e11));
                return;
            }
        } else {
            drawable = null;
        }
        Drawable current = (drawable == null || (drawableMutate = drawable.mutate()) == null) ? null : drawableMutate.getCurrent();
        if (current != null) {
            LayerDrawable layerDrawable = current instanceof LayerDrawable ? (LayerDrawable) current : null;
            Drawable drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(u7.i.shape_fill) : null;
            if (drawableFindDrawableByLayerId != null) {
                drawableFindDrawableByLayerId.mutate();
                Drawable current2 = drawableFindDrawableByLayerId.getCurrent();
                j.g(current2, "it.current");
                current2.mutate();
                GradientDrawable gradientDrawable = current2 instanceof GradientDrawable ? (GradientDrawable) current2 : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(i11);
                }
            }
        }
    }

    private final void j(ImageView imageView, String str, i iVar, Size size) {
        if (imageView != null) {
            if (str == null) {
                str = "";
            }
            if (iVar == null) {
                iVar = com.bumptech.glide.c.u(imageView.getContext());
                j.g(iVar, "with(iv.context)");
            }
            h<Drawable> hVarV = iVar.v(str);
            j.g(hVarV, "internalGlide.load(url)");
            if (size != null) {
                if (size.getUnit() == 0) {
                    hVarV.f0(a0.e(size.getWidth()), a0.e(size.getHeight()));
                } else {
                    hVarV.f0(size.getWidth(), size.getHeight());
                }
            }
            int i11 = u7.h.camera_preset_placeholder;
            hVarV.n(i11).g0(i11).I0(imageView);
        }
    }

    public final void b(ImageView imageView, @ColorRes int i11) {
        j.h(imageView, "imageView");
        i(imageView, i11);
    }

    public final void c(ImageView imageView, DeviceContext deviceContext, LightState lightState, i iVar) {
        j.h(imageView, "imageView");
        j.h(lightState, "lightState");
        d(imageView, deviceContext, lightState, iVar, null);
    }

    public final void d(ImageView imageView, DeviceContext deviceContext, LightState lightState, i iVar, Size size) {
        j.h(imageView, "imageView");
        j.h(lightState, "lightState");
        if (!ae.d.e(lightState)) {
            i(imageView, g(deviceContext, lightState));
        } else if (ae.d.f(lightState)) {
            j(imageView, ae.d.a(lightState), iVar, size);
        } else {
            LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
            h(imageView, lightingEffectState != null ? lightingEffectState.getColorList() : null, ae.d.d(lightState), iVar, size);
        }
    }
}
