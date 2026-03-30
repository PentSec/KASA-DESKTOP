package com.tplink.iot.devices.lightstrip.adapter;

import android.content.Context;
import android.view.View;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devices.lightstrip.adapter.LightingEffectPresetAdapter;
import com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter;
import com.tplink.iot.devices.lightstrip.widget.CircleEffectImageView;
import com.tplink.iot.devices.lightstrip.widget.ColorEffectPlateView;
import com.tplink.iot.devices.lightstrip.widget.ColorPaintingRingView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.SelectableColorPointView;
import cr.d;
import hr.ColorPaintingItem;
import hr.CustomizedEffectsItem;
import hr.NormalColorItem;
import hr.PredefinedEffectsItem;
import ir.a;
import ir.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectPresetAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J \u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0014J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0010R\u0016\u0010\u0017\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\fR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/adapter/LightingEffectPresetAdapter;", "Lcom/tplink/iot/devices/lightstrip/adapter/base/LightStripEffectsBaseAdapter;", "Lir/a;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "Lpf0/j;", "d0", "", "viewType", "p", "data", "pos", "Z", "", "selected", "b0", "", "c0", "show", "f0", "deviceIdMD5", "e0", "i", "mShowCenterEditIcon", "k", "Ljava/lang/String;", "mDeviceIdMD5", "Landroid/content/Context;", "context", "", "effects", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectPresetAdapter extends LightStripEffectsBaseAdapter<a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mShowCenterEditIcon;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectPresetAdapter(Context context, List<? extends a> effects, String str) {
        super(context, CollectionsKt___CollectionsKt.q0(effects), -1);
        j.h(context, "context");
        j.h(effects, "effects");
        this.mShowCenterEditIcon = true;
        this.mDeviceIdMD5 = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(LightingEffectPresetAdapter this$0, a data, int i11, View view) {
        j.h(this$0, "this$0");
        j.h(data, "$data");
        gr.a<a> aVarE = this$0.E();
        if (aVarE != null) {
            aVarE.b(data, i11);
        }
    }

    private final void d0(GeneralAdapter.GeneralVH generalVH) {
        SelectableColorPointView selectableColorPointViewH = H(generalVH);
        if (selectableColorPointViewH != null) {
            selectableColorPointViewH.setVisibility(8);
        }
        ColorPaintingRingView colorPaintingRingViewI = I(generalVH);
        if (colorPaintingRingViewI != null) {
            colorPaintingRingViewI.setVisibility(8);
        }
        ColorEffectPlateView colorEffectPlateViewG = G(generalVH);
        if (colorEffectPlateViewG != null) {
            colorEffectPlateViewG.setVisibility(8);
        }
        CircleEffectImageView circleEffectImageViewJ = J(generalVH);
        if (circleEffectImageViewJ == null) {
            return;
        }
        circleEffectImageViewJ.setVisibility(8);
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final a data, final int i11) {
        CircleEffectImageView circleEffectImageViewJ;
        j.h(holder, "holder");
        j.h(data, "data");
        d0(holder);
        if (data instanceof NormalColorItem) {
            SelectableColorPointView selectableColorPointViewH = H(holder);
            if (selectableColorPointViewH != null) {
                selectableColorPointViewH.setVisibility(0);
                selectableColorPointViewH.setColor(d.x(((NormalColorItem) data).getLightStateBean(), this.mDeviceIdMD5));
                selectableColorPointViewH.setSelected(data.getIsSelected(), P());
                selectableColorPointViewH.d(data.getIsSelected() && this.mShowCenterEditIcon);
            }
        } else if (data instanceof ColorPaintingItem) {
            ColorPaintingRingView colorPaintingRingViewI = I(holder);
            if (colorPaintingRingViewI != null) {
                colorPaintingRingViewI.setVisibility(0);
                ColorPaintingItem colorPaintingItem = (ColorPaintingItem) data;
                colorPaintingRingViewI.k(colorPaintingItem.c(), colorPaintingItem.f());
                colorPaintingRingViewI.setSelected(data.getIsSelected(), P());
                colorPaintingRingViewI.d(data.getIsSelected() && this.mShowCenterEditIcon);
            }
        } else if (data instanceof CustomizedEffectsItem) {
            ColorEffectPlateView colorEffectPlateViewG = G(holder);
            if (colorEffectPlateViewG != null) {
                colorEffectPlateViewG.setVisibility(0);
                colorEffectPlateViewG.k(((CustomizedEffectsItem) data).c());
                colorEffectPlateViewG.setSelected(data.getIsSelected(), P());
                colorEffectPlateViewG.d(data.getIsSelected() && this.mShowCenterEditIcon);
            }
        } else if ((data instanceof PredefinedEffectsItem) && (circleEffectImageViewJ = J(holder)) != null) {
            circleEffectImageViewJ.setVisibility(0);
            PredefinedEffectsItem predefinedEffectsItem = (PredefinedEffectsItem) data;
            circleEffectImageViewJ.setImageResource(predefinedEffectsItem.getImgId() != 0 ? predefinedEffectsItem.getImgId() : R.mipmap.icon_lighting_effect_scene);
            circleEffectImageViewJ.setSelected(data.getIsSelected(), P());
            circleEffectImageViewJ.d(data.getIsSelected() && this.mShowCenterEditIcon);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: br.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightingEffectPresetAdapter.a0(this.f1488a, data, i11, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void A(a data, boolean z11) {
        j.h(data, "data");
        data.b(z11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public String K(a data) {
        j.h(data, "data");
        return b.a(data);
    }

    public final void e0(String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
    }

    public final void f0(boolean z11) {
        this.mShowCenterEditIcon = z11;
    }

    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter, com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return R.layout.item_light_strip_detail_effects_holder;
    }
}
