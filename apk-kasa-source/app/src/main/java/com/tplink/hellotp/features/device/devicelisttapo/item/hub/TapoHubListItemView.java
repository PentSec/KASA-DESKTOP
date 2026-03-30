package com.tplink.hellotp.features.device.devicelisttapo.item.hub;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import cn.f;
import com.tplink.hellotp.features.device.devicelist.a;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.item.NoMvpTapoDeviceListItemView;
import com.tplink.hellotp.features.device.devicelisttapo.item.hub.TapoHubListItemView;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotnetwork.bean.hub.IoTHubDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: TapoHubListItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"B\u001b\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b!\u0010%B#\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b!\u0010(J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0014J\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006)"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/item/hub/TapoHubListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/item/NoMvpTapoDeviceListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/TapoDeviceListItemViewModel;", "", "isOnline", "Lpf0/j;", "setPowerButtonView", "Lcom/tplink/libtapoiotnetwork/bean/hub/IoTHubDevice;", "hubDevice", "setHubUI", "shown", "setStatusLayoutVisible", "onFinishInflate", "viewModel", ExifInterface.LATITUDE_SOUTH, "Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "mStatusLayout", "Landroid/widget/TextView;", "B", "Landroid/widget/TextView;", "mStatusTextView", "Lcom/tplink/hellotp/features/device/devicelisttapo/item/hub/HubPowerButtonView;", "H", "Lcom/tplink/hellotp/features/device/devicelisttapo/item/hub/HubPowerButtonView;", "mHubPowerButtonView", "Landroid/view/View$OnClickListener;", "I", "Landroid/view/View$OnClickListener;", "mPowerButtonClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoHubListItemView extends NoMvpTapoDeviceListItemView<TapoDeviceListItemViewModel> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private View mStatusLayout;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private TextView mStatusTextView;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private HubPowerButtonView mHubPowerButtonView;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final View.OnClickListener mPowerButtonClickListener;
    public Map<Integer, View> L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoHubListItemView(Context context) {
        super(context);
        j.h(context, "context");
        this.L = new LinkedHashMap();
        this.mPowerButtonClickListener = new View.OnClickListener() { // from class: ud.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoHubListItemView.V(this.f90759a, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(TapoHubListItemView this$0, View view) {
        j.h(this$0, "this$0");
        if (!this$0.p(this$0.f14986e)) {
            this$0.setPowerButtonView(false);
            return;
        }
        Object localIoTDevice = ((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice().getLocalIoTDevice();
        IoTHubDevice ioTHubDevice = localIoTDevice instanceof IoTHubDevice ? (IoTHubDevice) localIoTDevice : null;
        if (ioTHubDevice != null) {
            a aVar = this$0.f14987f;
            if (aVar != null) {
                aVar.Z(f.f2106q.intValue());
            }
            HubPowerButtonView hubPowerButtonView = this$0.mHubPowerButtonView;
            if (hubPowerButtonView != null) {
                hubPowerButtonView.d(true);
            }
            HubRepository hubRepository = (HubRepository) d.h(((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice().getDeviceIdMD5(), HubRepository.class);
            if (ioTHubDevice.isInAlarm()) {
                hubRepository.c3().C();
            } else {
                hubRepository.U2().C();
            }
        }
    }

    private final void setHubUI(IoTHubDevice ioTHubDevice) {
        if (!ioTHubDevice.isInAlarm()) {
            setStatusLayoutVisible(false);
            HubPowerButtonView hubPowerButtonView = this.mHubPowerButtonView;
            if (hubPowerButtonView != null) {
                hubPowerButtonView.e(false);
                return;
            }
            return;
        }
        setStatusLayoutVisible(true);
        TextView textView = this.mStatusTextView;
        if (textView != null) {
            textView.setText(p.guard_mode_hub_ringing);
        }
        HubPowerButtonView hubPowerButtonView2 = this.mHubPowerButtonView;
        if (hubPowerButtonView2 != null) {
            hubPowerButtonView2.e(true);
        }
    }

    private final void setPowerButtonView(boolean z11) {
        setStatusLayoutVisible(z11);
        HubPowerButtonView hubPowerButtonView = this.mHubPowerButtonView;
        if (hubPowerButtonView != null) {
            hubPowerButtonView.setVisibility(!z11 || this.f15000z ? 4 : 0);
            hubPowerButtonView.d(false);
            hubPowerButtonView.setEnabled(z11);
            if (z11) {
                return;
            }
            hubPowerButtonView.e(false);
        }
    }

    private final void setStatusLayoutVisible(boolean z11) {
        View view = this.mStatusLayout;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ^ true ? 4 : 0);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public void f(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        super.f(tapoDeviceListItemViewModel);
        if (tapoDeviceListItemViewModel == null) {
            return;
        }
        setPowerButtonView(tapoDeviceListItemViewModel.a());
        Object localIoTDevice = tapoDeviceListItemViewModel.getBaseALIoTDevice().getLocalIoTDevice();
        IoTHubDevice ioTHubDevice = localIoTDevice instanceof IoTHubDevice ? (IoTHubDevice) localIoTDevice : null;
        if (tapoDeviceListItemViewModel.a() && ioTHubDevice != null) {
            setHubUI(ioTHubDevice);
            return;
        }
        HubPowerButtonView hubPowerButtonView = this.mHubPowerButtonView;
        if (hubPowerButtonView != null) {
            hubPowerButtonView.e(false);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mStatusLayout = findViewById(i.ll_status);
        this.mStatusTextView = (TextView) findViewById(i.tv_status);
        HubPowerButtonView hubPowerButtonView = (HubPowerButtonView) findViewById(i.hub_power_button_view);
        this.mHubPowerButtonView = hubPowerButtonView;
        if (hubPowerButtonView != null) {
            hubPowerButtonView.setOnClickListener(this.mPowerButtonClickListener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoHubListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.L = new LinkedHashMap();
        this.mPowerButtonClickListener = new View.OnClickListener() { // from class: ud.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoHubListItemView.V(this.f90759a, view);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoHubListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.L = new LinkedHashMap();
        this.mPowerButtonClickListener = new View.OnClickListener() { // from class: ud.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoHubListItemView.V(this.f90759a, view);
            }
        };
    }
}
