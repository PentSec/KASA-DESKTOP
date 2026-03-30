package com.tplink.hellotp.features.device.deviceavailability.device;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.deviceavailability.base.AbstractAddDeviceViewHolder;
import com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategoryInstalledViewHolder;
import com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategoryViewHolder;
import com.tplink.hellotp.features.device.deviceavailability.thirdparty.WorksWithKasaViewHolder;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ld.a;
import od.j;

/* JADX INFO: compiled from: AddDeviceAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\u0018\u0000 \u001e2\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001:\u0001\u0016B\u0019\u0012\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u001c\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u001c\u0010\u000e\u001a\u00020\u00072\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0014\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\u0006\u0010\u0004\u001a\u00020\u0003J\u0016\u0010\u0015\u001a\u00020\u00072\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013R\u001e\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/device/AddDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/hellotp/features/device/deviceavailability/base/AbstractAddDeviceViewHolder;", "", "position", "Landroid/view/View;", "view", "Lpf0/j;", "m", "Landroid/view/ViewGroup;", "parent", "viewType", "p", "holder", "o", "getItemCount", "getItemViewType", "Lld/a;", "n", "", "connerPosition", "q", "a", "Ljava/util/List;", "viewModels", "", "b", "mConnerPositionList", "<init>", "(Ljava/util/List;)V", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AddDeviceAdapter extends RecyclerView.Adapter<AbstractAddDeviceViewHolder<?>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14753d = AddDeviceAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<a<?>> viewModels;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<Integer> mConnerPositionList;

    /* JADX WARN: Multi-variable type inference failed */
    public AddDeviceAdapter(List<? extends a<?>> viewModels) {
        j.h(viewModels, "viewModels");
        this.viewModels = viewModels;
        this.mConnerPositionList = new ArrayList();
    }

    private final void m(int i11, View view) {
        if (i11 == this.viewModels.size() - 1) {
            d.g(view);
            return;
        }
        Iterator<Integer> it = this.mConnerPositionList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (i11 == iIntValue) {
                d.i(view);
            } else if (i11 == iIntValue - 1) {
                d.b(view);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.viewModels.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.viewModels.get(position).c();
    }

    public final a<?> n(int position) {
        try {
            return this.viewModels.get(position);
        } catch (IndexOutOfBoundsException e11) {
            r.e(f14753d, e11.getMessage());
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AbstractAddDeviceViewHolder<?> holder, int i11) {
        j.h(holder, "holder");
        holder.k(this.viewModels.get(i11));
        if (i11 == 0) {
            if (this.viewModels.size() == 1) {
                d.g(holder.itemView);
            } else {
                d.i(holder.itemView);
            }
        } else if (i11 == this.viewModels.size() - 1) {
            d.b(holder.itemView);
        } else {
            d.e(holder.itemView);
        }
        if (i11 <= 0 || !(true ^ this.mConnerPositionList.isEmpty())) {
            return;
        }
        View view = holder.itemView;
        j.g(view, "holder.itemView");
        m(i11, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractAddDeviceViewHolder<?> onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false);
        j.Companion companion = od.j.INSTANCE;
        if (viewType == companion.h()) {
            kotlin.jvm.internal.j.g(itemView, "itemView");
            return new WorksWithKasaViewHolder(itemView);
        }
        if (viewType == companion.f()) {
            kotlin.jvm.internal.j.g(itemView, "itemView");
            return new AddDeviceCategoryViewHolder(itemView);
        }
        if (viewType == companion.g()) {
            kotlin.jvm.internal.j.g(itemView, "itemView");
            return new AddDeviceCategoryInstalledViewHolder(itemView);
        }
        if (viewType == companion.e()) {
            kotlin.jvm.internal.j.g(itemView, "itemView");
            return new AddDeviceViewHolder(itemView);
        }
        kotlin.jvm.internal.j.g(itemView, "itemView");
        return new WorksWithKasaViewHolder(itemView);
    }

    public final void q(List<Integer> list) {
        if (list != null) {
            List<Integer> list2 = list;
            if (!list2.isEmpty()) {
                this.mConnerPositionList.clear();
                this.mConnerPositionList.addAll(list2);
            }
        }
    }
}
