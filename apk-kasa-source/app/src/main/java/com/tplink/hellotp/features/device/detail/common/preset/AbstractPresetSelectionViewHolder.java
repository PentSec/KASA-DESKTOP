package com.tplink.hellotp.features.device.detail.common.preset;

import android.animation.Animator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.detail.common.preset.c;
import com.tplink.hellotp.ui.adapter.SimpleSwappingHolder;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.g;
import u7.i;

/* JADX INFO: compiled from: AbstractPresetSelectionViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 )*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005:\u0001*B\u001b\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006H\u0016J\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ$\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R$\u0010\u000b\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\rR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001d¨\u0006+"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionViewHolder;", "Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "VM", "Lcom/tplink/hellotp/ui/adapter/SimpleSwappingHolder;", "Lcom/tplink/hellotp/features/device/detail/common/preset/d;", "Landroid/view/View$OnClickListener;", "", "c", "selected", "Lpf0/j;", "b", "viewModel", "r", "(Lcom/tplink/hellotp/features/device/detail/common/preset/c;)V", "scaleUp", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Landroid/animation/Animator$AnimatorListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lgn/c;", "f", "show", "h", "Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "getViewModel", "()Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "setViewModel", "Landroid/widget/ImageView;", "g", "Landroid/widget/ImageView;", "presetButton", "i", "presetButtonBackground", "k", "presetStateIndicator", "Landroid/view/View;", "itemView", "Lwn/a;", "multiSelector", "<init>", "(Landroid/view/View;Lwn/a;)V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractPresetSelectionViewHolder<VM extends c<?>> extends SimpleSwappingHolder implements d<VM>, View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f13481p = AbstractPresetSelectionViewHolder.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private VM viewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ImageView presetButton;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ImageView presetButtonBackground;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ImageView presetStateIndicator;

    public AbstractPresetSelectionViewHolder(View view, wn.a aVar) {
        super(view, aVar);
        this.presetButton = view != null ? (ImageView) view.findViewById(i.button_preset) : null;
        this.presetButtonBackground = view != null ? (ImageView) view.findViewById(i.button_preset_bgd) : null;
        this.presetStateIndicator = view != null ? (ImageView) view.findViewById(i.image_preset_state_indicator) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(boolean z11, AbstractPresetSelectionViewHolder this$0, ImageView it, int i11, int i12) {
        j.h(this$0, "this$0");
        j.h(it, "$it");
        if (z11) {
            ImageView imageView = this$0.presetButtonBackground;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            it.getLayoutParams().height = i11;
            it.getLayoutParams().width = i11;
        } else {
            it.getLayoutParams().height = -2;
            it.getLayoutParams().width = i12;
        }
        it.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(boolean z11, ImageView it, AbstractPresetSelectionViewHolder this$0) {
        j.h(it, "$it");
        j.h(this$0, "this$0");
        if (z11) {
            return;
        }
        it.setVisibility(8);
        ImageView imageView = this$0.presetButtonBackground;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(4);
    }

    @Override // un.d
    public void b(boolean z11) {
        VM vm2 = this.viewModel;
        if (vm2 == null) {
            return;
        }
        vm2.b(z11);
    }

    @Override // un.d
    public boolean c() {
        VM vm2 = this.viewModel;
        if (vm2 != null) {
            return vm2.getIsSelected();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    @Override // com.tplink.hellotp.features.device.detail.common.preset.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public gn.c f(boolean r8, long r9, android.animation.Animator.AnimatorListener r11) {
        /*
            r7 = this;
            android.widget.ImageView r0 = r7.presetButton
            if (r0 == 0) goto L68
            r1 = 1067450368(0x3fa00000, float:1.25)
            r2 = 1
            r3 = 0
            if (r8 == 0) goto L19
            float r4 = r0.getScaleX()
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L14
            r4 = r2
            goto L15
        L14:
            r4 = r3
        L15:
            if (r4 == 0) goto L19
            r4 = r2
            goto L1a
        L19:
            r4 = r3
        L1a:
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r8 != 0) goto L2c
            float r6 = r0.getScaleX()
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto L28
            r6 = r2
            goto L29
        L28:
            r6 = r3
        L29:
            if (r6 == 0) goto L2c
            goto L2d
        L2c:
            r2 = r3
        L2d:
            if (r4 != 0) goto L5a
            if (r2 == 0) goto L32
            goto L5a
        L32:
            gn.c r0 = gn.c.c(r0)
            if (r8 == 0) goto L3a
            r2 = r1
            goto L3b
        L3a:
            r2 = r5
        L3b:
            gn.c r0 = r0.f(r2)
            if (r8 == 0) goto L42
            goto L43
        L42:
            r1 = r5
        L43:
            gn.c r8 = r0.g(r1)
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            gn.c r8 = r8.i(r0)
            gn.c r8 = r8.h(r9)
            if (r11 == 0) goto L59
            r8.a(r11)
        L59:
            return r8
        L5a:
            gn.c r8 = gn.c.c(r0)
            if (r11 == 0) goto L67
            android.animation.ObjectAnimator r9 = r8.d()
            r11.onAnimationEnd(r9)
        L67:
            return r8
        L68:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionViewHolder.f(boolean, long, android.animation.Animator$AnimatorListener):gn.c");
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.d
    public gn.c h(final boolean show, long duration, Animator.AnimatorListener listener) {
        final ImageView imageView = this.presetStateIndicator;
        if (imageView == null) {
            return null;
        }
        boolean z11 = show && imageView.getVisibility() == 0;
        boolean z12 = !show && imageView.getVisibility() == 8;
        if (z11 || z12) {
            gn.c cVarC = gn.c.c(imageView);
            if (listener != null) {
                listener.onAnimationEnd(cVarC.d());
            }
            return cVarC;
        }
        final int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(g.min_width_preset_circle);
        final int i11 = 0;
        gn.c cVarM = gn.c.c(imageView).m(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.common.preset.a
            @Override // java.lang.Runnable
            public final void run() {
                AbstractPresetSelectionViewHolder.p(show, this, imageView, i11, dimensionPixelSize);
            }
        });
        if (!show) {
            dimensionPixelSize = 0;
        }
        gn.c cVarI = cVarM.k(dimensionPixelSize).l(new Runnable() { // from class: com.tplink.hellotp.features.device.detail.common.preset.b
            @Override // java.lang.Runnable
            public final void run() {
                AbstractPresetSelectionViewHolder.q(show, imageView, this);
            }
        }).h(duration).i(new DecelerateInterpolator());
        if (listener != null) {
            cVarI.a(listener);
        }
        return cVarI;
    }

    @Override // un.d
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void g(VM viewModel) {
        j.h(viewModel, "viewModel");
        this.viewModel = viewModel;
    }
}
