package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionViewHolder;
import com.tplink.hellotp.features.device.detail.common.preset.d;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import en.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.h;
import u7.i;

/* JADX INFO: compiled from: CameraPresetSelectionViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u001b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\fH\u0016R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/CameraPresetSelectionViewHolder;", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionViewHolder;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/c;", "viewModel", "Lpf0/j;", "u", "y", "v", "t", "w", "x", "s", "Landroid/view/View;", "onClick", "Landroid/widget/ImageView;", "q", "Landroid/widget/ImageView;", "presetButton", "r", "presetStateIndicator", "Landroid/view/View;", "presetLoadingView", "Len/a$d;", "Len/a$d;", "getPresetStateIndicatorItemClickListener", "()Len/a$d;", "z", "(Len/a$d;)V", "presetStateIndicatorItemClickListener", "itemView", "Lwn/a;", "multiSelector", "<init>", "(Landroid/view/View;Lwn/a;)V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPresetSelectionViewHolder extends AbstractPresetSelectionViewHolder<CameraPresetSelectionItemViewModel> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f13281x = CameraPresetSelectionViewHolder.class.getSimpleName();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ImageView presetButton;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private ImageView presetStateIndicator;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private View presetLoadingView;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private a.d presetStateIndicatorItemClickListener;

    public CameraPresetSelectionViewHolder(View view, wn.a aVar) {
        super(view, aVar);
        this.presetButton = view != null ? (ImageView) view.findViewById(i.button_preset) : null;
        ImageView imageView = view != null ? (ImageView) view.findViewById(i.image_preset_state_indicator) : null;
        this.presetStateIndicator = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        this.presetLoadingView = view != null ? view.findViewById(i.progress_view) : null;
    }

    private final void t(CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModel) {
        if (cameraPresetSelectionItemViewModel != null) {
            if ((cameraPresetSelectionItemViewModel.getButtonImageRes() != 0 ? cameraPresetSelectionItemViewModel : null) != null) {
                ImageView imageView = this.presetButton;
                if (imageView != null) {
                    imageView.setImageResource(cameraPresetSelectionItemViewModel.getButtonImageRes());
                }
                gn.c cVarA = d.a.a(this, false, 0L, null, 6, null);
                if (cVarA != null) {
                    cVarA.j();
                }
            }
        }
    }

    private final void u(CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModel) {
        if (cameraPresetSelectionItemViewModel != null) {
            if (cameraPresetSelectionItemViewModel.getIsEnabled()) {
                this.itemView.setEnabled(true);
                ImageView imageView = this.presetButton;
                if (imageView == null) {
                    return;
                }
                imageView.setAlpha(1.0f);
                return;
            }
            this.itemView.setEnabled(false);
            ImageView imageView2 = this.presetButton;
            if (imageView2 == null) {
                return;
            }
            imageView2.setAlpha(0.25f);
        }
    }

    private final void v(CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModel) {
        if (cameraPresetSelectionItemViewModel != null) {
            if (cameraPresetSelectionItemViewModel.getIsLoading()) {
                View view = this.presetLoadingView;
                if (view == null) {
                    return;
                }
                view.setVisibility(0);
                return;
            }
            View view2 = this.presetLoadingView;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(4);
        }
    }

    private final void w(CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModel) {
        gn.c cVarA;
        if (cameraPresetSelectionItemViewModel != null) {
            CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModel2 = cameraPresetSelectionItemViewModel.getPresetAttribute() != null ? cameraPresetSelectionItemViewModel : null;
            if (cameraPresetSelectionItemViewModel2 != null) {
                PresetAttribute presetAttribute = cameraPresetSelectionItemViewModel2.getPresetAttribute();
                if (TextUtils.isEmpty(presetAttribute != null ? presetAttribute.getPresetSnapshotUrl() : null)) {
                    ImageView imageView = this.presetButton;
                    if (imageView != null) {
                        imageView.setImageResource(h.camera_preset_placeholder);
                    }
                } else {
                    nf0.c cVar = new nf0.c();
                    com.bumptech.glide.i iVarU = com.bumptech.glide.c.u(this.itemView.getContext());
                    PresetAttribute presetAttribute2 = cameraPresetSelectionItemViewModel2.getPresetAttribute();
                    com.bumptech.glide.h hVarS0 = iVarU.v(presetAttribute2 != null ? presetAttribute2.getPresetSnapshotUrl() : null).Y0(h0.c.m()).s0(cVar);
                    int i11 = h.camera_preset_placeholder;
                    com.bumptech.glide.h hVarG0 = hVarS0.n(i11).g0(i11);
                    ImageView imageView2 = this.presetButton;
                    j.e(imageView2);
                    hVarG0.I0(imageView2);
                }
            }
        }
        if (cameraPresetSelectionItemViewModel == null || !cameraPresetSelectionItemViewModel.getIsEditable() || (cVarA = d.a.a(this, cameraPresetSelectionItemViewModel.getIsSelected(), 0L, null, 6, null)) == null) {
            return;
        }
        cVarA.j();
    }

    private final void x(CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModel) {
        ImageView imageView;
        if (cameraPresetSelectionItemViewModel != null) {
            if ((cameraPresetSelectionItemViewModel.getIndicatorImageRes() != 0 ? cameraPresetSelectionItemViewModel : null) == null || (imageView = this.presetStateIndicator) == null) {
                return;
            }
            imageView.setImageResource(cameraPresetSelectionItemViewModel.getIndicatorImageRes());
        }
    }

    private final void y(CameraPresetSelectionItemViewModel cameraPresetSelectionItemViewModel) {
        if (cameraPresetSelectionItemViewModel != null) {
            if (!cameraPresetSelectionItemViewModel.getIsSelected() || cameraPresetSelectionItemViewModel.getIsEditMode()) {
                ImageView imageView = this.presetStateIndicator;
                if (imageView == null) {
                    return;
                }
                imageView.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.presetStateIndicator;
            if (imageView2 == null) {
                return;
            }
            imageView2.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a.d dVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.image_preset_state_indicator;
        if (numValueOf == null || numValueOf.intValue() != i11 || (dVar = this.presetStateIndicatorItemClickListener) == null) {
            return;
        }
        dVar.W9((RecyclerView) this.itemView.getParent(), getAdapterPosition(), view);
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionViewHolder
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void g(CameraPresetSelectionItemViewModel viewModel) {
        j.h(viewModel, "viewModel");
        super.g(viewModel);
        v(viewModel);
        if (viewModel.k()) {
            t(viewModel);
        } else {
            x(viewModel);
            w(viewModel);
        }
        y(viewModel);
        u(viewModel);
    }

    public final void z(a.d dVar) {
        this.presetStateIndicatorItemClickListener = dVar;
    }
}
