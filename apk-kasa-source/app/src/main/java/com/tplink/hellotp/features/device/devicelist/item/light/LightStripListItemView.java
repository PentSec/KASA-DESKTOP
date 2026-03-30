package com.tplink.hellotp.features.device.devicelist.item.light;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import u7.i;

/* JADX INFO: compiled from: LightStripListItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!B\u001d\b\u0016\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b \u0010$B%\b\u0016\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b \u0010'J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016J \u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0016J\u0012\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0016H\u0014R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lcom/tplink/hellotp/features/device/devicelist/item/light/LightStripListItemView;", "Lcom/tplink/hellotp/features/device/devicelist/item/light/SmartBulbListItemView;", "", "Lcom/tplink/hellotp/ui/BulbPreferredStateView;", "preferredStateViews", "Lpf0/j;", "setPreferredStateViewEmptyStates", "([Lcom/tplink/hellotp/ui/BulbPreferredStateView;)V", "", "show", "q1", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/hellotp/features/device/devicelist/DeviceListItemViewModel;", "viewModel", "", "Lcom/tplinkra/iot/devices/common/LightState;", "preferredStates", "setPreferredStateView", "preferredActionView", "setupPreferredActionView", "Lxa/a;", "O", "Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "v2", "Lpf0/f;", "getLightPresetImageViewRenderer", "()Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "lightPresetImageViewRenderer", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripListItemView extends SmartBulbListItemView {

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final f lightPresetImageViewRenderer;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public Map<Integer, View> f15065x2 = new LinkedHashMap();

    public LightStripListItemView(Context context) {
        super(context);
        this.lightPresetImageViewRenderer = kotlin.b.b(LightStripListItemView$lightPresetImageViewRenderer$2.INSTANCE);
    }

    private final com.tplink.hellotp.features.device.detail.light.preset.a getLightPresetImageViewRenderer() {
        return (com.tplink.hellotp.features.device.detail.light.preset.a) this.lightPresetImageViewRenderer.getValue();
    }

    private final void q1(boolean z11) {
        ((RelativeLayout) p1(i.filled_preset_view)).setVisibility(z11 ? 0 : 8);
        ((RelativeLayout) p1(i.empty_preset_view)).setVisibility(z11 ? 8 : 0);
    }

    private final void setPreferredStateViewEmptyStates(BulbPreferredStateView[] preferredStateViews) {
        for (BulbPreferredStateView bulbPreferredStateView : preferredStateViews) {
            bulbPreferredStateView.setImageDrawable(null);
            bulbPreferredStateView.setEmptyStateView();
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView, com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(xa.a aVar) {
        super.O(aVar);
        int i11 = i.status_layout;
        if (((RelativeLayout) p1(i11)) != null) {
            ((RelativeLayout) p1(i11)).setVisibility(this.f15000z ? 8 : 0);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.SmartBulbListItemView, com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView, android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        View childAt = ((ViewGroup) v11).getChildAt(0);
        if (v11.isEnabled() && childAt != null && childAt.getId() == i.view_device_lb_item_preferered_circadian) {
            n0(4);
        } else {
            super.onClick(v11);
        }
    }

    public View p1(int i11) {
        Map<Integer, View> map = this.f15065x2;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView, com.tplink.hellotp.features.device.devicelist.item.light.common.b
    public void setPreferredStateView(DeviceListItemViewModel viewModel, List<? extends LightState> list) {
        int iIntValue;
        j.h(viewModel, "viewModel");
        DeviceContext deviceContextC = viewModel.c();
        if (!h1(list)) {
            q1(false);
            return;
        }
        q1(true);
        BulbPreferredStateView[] bulbPreferredStateViewArr = {(BulbPreferredStateView) p1(i.view_device_lb_item_preferered_0), (BulbPreferredStateView) p1(i.view_device_lb_item_preferered_1), (BulbPreferredStateView) p1(i.view_device_lb_item_preferered_2), (BulbPreferredStateView) p1(i.view_device_lb_item_preferered_3), (BulbPreferredStateView) p1(i.view_device_lb_item_preferered_circadian)};
        setPreferredStateViewEmptyStates(bulbPreferredStateViewArr);
        if (list != null) {
            for (LightState lightState : list) {
                Integer index = lightState.getIndex();
                if (index == null) {
                    iIntValue = 0;
                } else {
                    j.g(index, "it.index ?: 0");
                    iIntValue = index.intValue();
                }
                BulbPreferredStateView preferred = bulbPreferredStateViewArr[iIntValue];
                preferred.setIsDrawNumber(true);
                preferred.setCurrentBrightness(Utils.J(lightState.getBrightness(), 0));
                if (ae.d.e(lightState)) {
                    com.tplink.hellotp.features.device.detail.light.preset.a lightPresetImageViewRenderer = getLightPresetImageViewRenderer();
                    j.g(preferred, "preferred");
                    com.tplink.hellotp.features.device.detail.light.preset.a.e(lightPresetImageViewRenderer, preferred, deviceContextC, lightState, null, 8, null);
                } else {
                    preferred.setColor(ae.a.g(deviceContextC, lightState));
                }
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.SmartBulbListItemView, com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    protected void setupPreferredActionView(BulbPreferredStateView bulbPreferredStateView) {
        ViewParent parent = bulbPreferredStateView != null ? bulbPreferredStateView.getParent() : null;
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    public LightStripListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lightPresetImageViewRenderer = kotlin.b.b(LightStripListItemView$lightPresetImageViewRenderer$2.INSTANCE);
    }

    public LightStripListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.lightPresetImageViewRenderer = kotlin.b.b(LightStripListItemView$lightPresetImageViewRenderer$2.INSTANCE);
    }
}
