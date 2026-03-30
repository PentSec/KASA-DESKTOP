package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter;
import en.a;
import kotlin.Metadata;
import u7.j;

/* JADX INFO: compiled from: CameraPresetSelectionAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionAdapter;", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/c;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "position", "getItemViewType", "Len/a$d;", "g", "Len/a$d;", "getPresetStateIndicatorclickListener", "()Len/a$d;", "y", "(Len/a$d;)V", "presetStateIndicatorclickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPresetSelectionAdapter extends AbstractPresetSelectionAdapter<CameraPresetSelectionItemViewModel, CameraPresetSelectionViewHolder> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a.d presetStateIndicatorclickListener;

    public CameraPresetSelectionAdapter(Context context) {
        super(context, false, null, 6, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return j.view_camera_preset_selection_item;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public CameraPresetSelectionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        CameraPresetSelectionViewHolder cameraPresetSelectionViewHolder = new CameraPresetSelectionViewHolder(LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false), this.f22663b);
        cameraPresetSelectionViewHolder.z(this.presetStateIndicatorclickListener);
        return cameraPresetSelectionViewHolder;
    }

    public final void y(a.d dVar) {
        this.presetStateIndicatorclickListener = dVar;
    }
}
