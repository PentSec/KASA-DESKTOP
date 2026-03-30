package com.tplink.hellotp.features.device.deviceavailability.category;

import android.view.View;
import android.widget.ImageView;
import com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddDeviceViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import md.AddDeviceCategoryViewModel;
import u7.i;

/* JADX INFO: compiled from: AddDeviceCategoryViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategoryViewHolder;", "Lcom/tplink/hellotp/features/device/deviceavailability/base/AbstractAddDeviceViewHolder;", "Lmd/h;", "", "viewModel", "Lpf0/j;", "k", "Landroid/widget/ImageView;", "e", "Landroid/widget/ImageView;", "ivRowEnd", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AddDeviceCategoryViewHolder extends AbstractAddDeviceViewHolder<AddDeviceCategoryViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivRowEnd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddDeviceCategoryViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        ImageView imageView = (ImageView) itemView.findViewById(i.iv_arrow);
        j.g(imageView, "itemView.iv_arrow");
        this.ivRowEnd = imageView;
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddDeviceViewHolder
    public void k(Object viewModel) {
        j.h(viewModel, "viewModel");
        super.k(viewModel);
        if (viewModel instanceof AddDeviceCategoryViewModel) {
            this.ivRowEnd.setImageResource(((AddDeviceCategoryViewModel) viewModel).e());
        }
    }
}
