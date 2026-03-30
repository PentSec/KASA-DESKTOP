package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplinkra.iot.devices.DeviceContext;
import de.hdodenhof.circleimageview.CircleImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: PreconfiguredTPDeviceViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredTPDeviceViewHolder;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/AbstractPreconfiguredDeviceViewHolder;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/g;", "viewModel", "Lpf0/j;", "l", "m", "n", "Lcom/tplink/hellotp/features/device/DeviceImageResolver;", "a", "Lcom/tplink/hellotp/features/device/DeviceImageResolver;", "deviceImageResolver", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "ivPrimary", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "tvPrimary", "d", "tv_secondary", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;Lcom/tplink/hellotp/features/device/DeviceImageResolver;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PreconfiguredTPDeviceViewHolder extends AbstractPreconfiguredDeviceViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private DeviceImageResolver deviceImageResolver;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivPrimary;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView tvPrimary;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TextView tv_secondary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreconfiguredTPDeviceViewHolder(View itemView, DeviceImageResolver deviceImageResolver) {
        super(itemView);
        j.h(itemView, "itemView");
        j.h(deviceImageResolver, "deviceImageResolver");
        this.deviceImageResolver = deviceImageResolver;
        CircleImageView circleImageView = (CircleImageView) itemView.findViewById(i.iv_primary);
        j.g(circleImageView, "itemView.iv_primary");
        this.ivPrimary = circleImageView;
        TextViewPlus textViewPlus = (TextViewPlus) itemView.findViewById(i.tv_primary);
        j.g(textViewPlus, "itemView.tv_primary");
        this.tvPrimary = textViewPlus;
        TextViewPlus textViewPlus2 = (TextViewPlus) itemView.findViewById(i.tv_secondary);
        j.g(textViewPlus2, "itemView.tv_secondary");
        this.tv_secondary = textViewPlus2;
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.AbstractPreconfiguredDeviceViewHolder
    public void l(PreconfiguredDevicesViewModel viewModel) {
        j.h(viewModel, "viewModel");
        this.ivPrimary.setActivated(true);
        this.ivPrimary.setImageDrawable(this.deviceImageResolver.a(viewModel.getDeviceContext()));
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.AbstractPreconfiguredDeviceViewHolder
    public void m(PreconfiguredDevicesViewModel viewModel) {
        j.h(viewModel, "viewModel");
        DeviceContext deviceContext = viewModel.getDeviceContext();
        if (TextUtils.isEmpty(deviceContext.getDeviceAlias())) {
            return;
        }
        this.tvPrimary.setText(deviceContext.getDeviceAlias());
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.AbstractPreconfiguredDeviceViewHolder
    public void n(PreconfiguredDevicesViewModel viewModel) {
        j.h(viewModel, "viewModel");
        DeviceContext deviceContext = viewModel.getDeviceContext();
        if (TextUtils.isEmpty(deviceContext.getDeviceAddress())) {
            return;
        }
        this.tv_secondary.setText(deviceContext.getDeviceAddress());
    }
}
