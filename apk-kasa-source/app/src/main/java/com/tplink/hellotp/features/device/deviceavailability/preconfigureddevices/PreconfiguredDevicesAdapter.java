package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.PortraitManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PreconfiguredDevicesAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0014\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\u0005R\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/PreconfiguredDevicesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/AbstractPreconfiguredDeviceViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "getItemCount", "position", "getItemViewType", "holder", "Lpf0/j;", "n", "", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/g;", "viewModels", "p", "m", "a", "Ljava/util/List;", "<init>", "(Ljava/util/List;)V", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PreconfiguredDevicesAdapter extends RecyclerView.Adapter<AbstractPreconfiguredDeviceViewHolder> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f14774c;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<PreconfiguredDevicesViewModel> viewModels;

    static {
        String simpleName = PreconfiguredDevicesAdapter.class.getSimpleName();
        j.g(simpleName, "PreconfiguredDevicesAdapter::class.java.simpleName");
        f14774c = simpleName;
    }

    public PreconfiguredDevicesAdapter(List<PreconfiguredDevicesViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        this.viewModels = viewModels;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.viewModels.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.viewModels.get(position).getViewType();
    }

    public final PreconfiguredDevicesViewModel m(int position) {
        try {
            return this.viewModels.get(position);
        } catch (IndexOutOfBoundsException e11) {
            r.b(f14774c, e11.getMessage());
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AbstractPreconfiguredDeviceViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.k(this.viewModels.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractPreconfiguredDeviceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(u7.j.view_preconfigured_device_item, parent, false);
        if (viewType == 1) {
            j.g(itemView, "itemView");
            return new PreconfiguredFFSDeviceViewHolder(itemView);
        }
        if (viewType == 2) {
            j.g(itemView, "itemView");
            return new PreconfiguredGSSDeviceViewHolder(itemView);
        }
        DeviceImageResolver deviceImageResolver = new DeviceImageResolver(PortraitManager.D(itemView.getContext()), itemView.getContext().getResources(), itemView.getContext());
        j.g(itemView, "itemView");
        return new PreconfiguredTPDeviceViewHolder(itemView, deviceImageResolver);
    }

    public final void p(List<PreconfiguredDevicesViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        this.viewModels = viewModels;
    }
}
