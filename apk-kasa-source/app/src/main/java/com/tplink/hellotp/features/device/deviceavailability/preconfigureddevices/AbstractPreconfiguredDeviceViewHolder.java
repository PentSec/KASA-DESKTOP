package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AbstractPreconfiguredDeviceViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/AbstractPreconfiguredDeviceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/g;", "viewModel", "Lpf0/j;", "k", "l", "m", "n", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractPreconfiguredDeviceViewHolder extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractPreconfiguredDeviceViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
    }

    public void k(PreconfiguredDevicesViewModel viewModel) {
        j.h(viewModel, "viewModel");
        l(viewModel);
        m(viewModel);
        n(viewModel);
    }

    public abstract void l(PreconfiguredDevicesViewModel preconfiguredDevicesViewModel);

    public abstract void m(PreconfiguredDevicesViewModel preconfiguredDevicesViewModel);

    public abstract void n(PreconfiguredDevicesViewModel preconfiguredDevicesViewModel);
}
