package com.tplink.iot.view.ipcamera.preview.display;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.ItemCameraPreviewBinding;
import com.tplink.iot.databinding.ItemKasaCameraPreviewBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import dw.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PreviewDisplayAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001.BI\u0012\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020&0\u0012j\b\u0012\u0004\u0012\u00020&`\u0014\u0012\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014\u0012\u0006\u0010)\u001a\u00020(\u0012\b\b\u0002\u0010*\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R$\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR&\u0010%\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006/"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/display/PreviewDisplayAdapter;", "Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter;", "Ldw/a;", "Lpf0/j;", "C", "", "position", "getItemViewType", "Landroid/view/ViewGroup;", "parent", "viewType", "Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter$ViewHolder;", "w", "holder", "u", "", "isKasaCamera", "j", "Ljava/util/ArrayList;", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "Lkotlin/collections/ArrayList;", "y", "Ljava/util/ArrayList;", "previewDeviceListData", "Landroidx/lifecycle/LifecycleOwner;", "z", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "D", "(Landroidx/lifecycle/LifecycleOwner;)V", "lifecycleOwner", "Ljava/util/HashSet;", "Lcom/tplink/iot/view/ipcamera/preview/KasaPreviewDisplayView;", "Lkotlin/collections/HashSet;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/util/HashSet;", "kasaPreviewDisplayViewList", "", "cameraDeviceIdMD5List", "", "variableIds", "identifyIds", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;[I[I)V", "B", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PreviewDisplayAdapter extends DataBindingListAdapter implements a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private HashSet<KasaPreviewDisplayView> kasaPreviewDisplayViewList;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<CameraPreviewInfo> previewDeviceListData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private LifecycleOwner lifecycleOwner;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewDisplayAdapter(ArrayList<String> cameraDeviceIdMD5List, ArrayList<CameraPreviewInfo> previewDeviceListData, int[] variableIds, int[] identifyIds) {
        super(0, variableIds, identifyIds, cameraDeviceIdMD5List, previewDeviceListData);
        j.h(cameraDeviceIdMD5List, "cameraDeviceIdMD5List");
        j.h(previewDeviceListData, "previewDeviceListData");
        j.h(variableIds, "variableIds");
        j.h(identifyIds, "identifyIds");
        this.previewDeviceListData = previewDeviceListData;
        this.kasaPreviewDisplayViewList = new HashSet<>();
    }

    public final void C() {
        Iterator<KasaPreviewDisplayView> it = this.kasaPreviewDisplayViewList.iterator();
        while (it.hasNext()) {
            it.next().E();
        }
    }

    public final void D(LifecycleOwner lifecycleOwner) {
        this.lifecycleOwner = lifecycleOwner;
    }

    @Override // com.tplink.iot.adapter.databinding.DataBindingListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        String deviceIdMD5;
        CameraPreviewInfo cameraPreviewInfo = this.previewDeviceListData.get(position);
        if (cameraPreviewInfo == null || (deviceIdMD5 = cameraPreviewInfo.getDeviceIdMD5()) == null) {
            deviceIdMD5 = "null";
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(deviceIdMD5);
        return (!(baseALIoTDeviceW0 instanceof ALCameraDevice) && (baseALIoTDeviceW0 instanceof ALKasaDevice)) ? 2 : 1;
    }

    @Override // dw.a
    public void j(boolean z11) {
        if (z11) {
            C();
        }
    }

    @Override // com.tplink.iot.adapter.databinding.DataBindingListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: u */
    public void onBindViewHolder(DataBindingListAdapter.ViewHolder holder, int i11) {
        ItemKasaCameraPreviewBinding itemKasaCameraPreviewBinding;
        j.h(holder, "holder");
        int itemViewType = holder.getItemViewType();
        if (itemViewType != 1) {
            if (itemViewType == 2 && (itemKasaCameraPreviewBinding = (ItemKasaCameraPreviewBinding) DataBindingUtil.getBinding(holder.itemView)) != null) {
                itemKasaCameraPreviewBinding.d(this.previewDeviceListData.get(i11));
                itemKasaCameraPreviewBinding.executePendingBindings();
                this.kasaPreviewDisplayViewList.add(itemKasaCameraPreviewBinding.f36391b);
                return;
            }
            return;
        }
        ItemCameraPreviewBinding itemCameraPreviewBinding = (ItemCameraPreviewBinding) DataBindingUtil.getBinding(holder.itemView);
        if (itemCameraPreviewBinding != null) {
            itemCameraPreviewBinding.e(this.previewDeviceListData.get(i11).getDeviceIdMD5());
            itemCameraPreviewBinding.f(this.previewDeviceListData.get(i11));
            itemCameraPreviewBinding.executePendingBindings();
        }
    }

    @Override // com.tplink.iot.adapter.databinding.DataBindingListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w */
    public DataBindingListAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), viewType == 2 ? R.layout.item_kasa_camera_preview : R.layout.item_camera_preview, parent, false);
        j.g(viewDataBindingInflate, "inflate(\n               …      false\n            )");
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner != null) {
            viewDataBindingInflate.setLifecycleOwner(lifecycleOwner);
        }
        if (viewDataBindingInflate instanceof ItemKasaCameraPreviewBinding) {
            ((ItemKasaCameraPreviewBinding) viewDataBindingInflate).f36391b.setPreviewDisplayViewInteract(this);
        }
        return new DataBindingListAdapter.ViewHolder(viewDataBindingInflate);
    }
}
