package com.tplink.hellotp.features.device.deviceavailability.device;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddDeviceViewHolder;
import com.tplink.hellotp.ui.TextViewPlus;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import od.AddDeviceViewModel;
import od.k;
import u7.i;

/* JADX INFO: compiled from: AddDeviceViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/device/AddDeviceViewHolder;", "Lcom/tplink/hellotp/features/device/deviceavailability/base/AbstractAddDeviceViewHolder;", "Lod/i;", "", "viewModel", "Lpf0/j;", "k", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "tvSecondary", "f", "tvNewLabel", "Landroid/widget/ImageView;", "g", "Landroid/widget/ImageView;", "ivRowEnd", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AddDeviceViewHolder extends AbstractAddDeviceViewHolder<AddDeviceViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextView tvSecondary;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TextView tvNewLabel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivRowEnd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddDeviceViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        TextViewPlus textViewPlus = (TextViewPlus) itemView.findViewById(i.tv_secondary);
        j.g(textViewPlus, "itemView.tv_secondary");
        this.tvSecondary = textViewPlus;
        TextViewPlus textViewPlus2 = (TextViewPlus) itemView.findViewById(i.tv_new_label);
        j.g(textViewPlus2, "itemView.tv_new_label");
        this.tvNewLabel = textViewPlus2;
        ImageView imageView = (ImageView) itemView.findViewById(i.iv_arrow);
        j.g(imageView, "itemView.iv_arrow");
        this.ivRowEnd = imageView;
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddDeviceViewHolder
    public void k(Object viewModel) {
        j.h(viewModel, "viewModel");
        super.k(viewModel);
        if (!(viewModel instanceof AddDeviceViewModel)) {
            if (viewModel instanceof k) {
                k kVar = (k) viewModel;
                this.ivRowEnd.setImageResource(kVar.g());
                getTvPrimary().setText(kVar.getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
                this.tvNewLabel.setVisibility(8);
                this.tvSecondary.setVisibility(8);
                return;
            }
            return;
        }
        AddDeviceViewModel addDeviceViewModel = (AddDeviceViewModel) viewModel;
        this.tvSecondary.setText(addDeviceViewModel.getSecondaryTextResId());
        this.ivRowEnd.setImageResource(addDeviceViewModel.f());
        if (addDeviceViewModel.e() == 0) {
            this.tvNewLabel.setVisibility(8);
        } else {
            this.tvNewLabel.setText(addDeviceViewModel.e());
            this.tvNewLabel.setVisibility(0);
        }
    }
}
