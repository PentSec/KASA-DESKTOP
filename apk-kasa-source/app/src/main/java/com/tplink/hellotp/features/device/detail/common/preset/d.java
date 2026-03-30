package com.tplink.hellotp.features.device.detail.common.preset;

import android.animation.Animator;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.detail.common.preset.c;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;

/* JADX INFO: compiled from: PresetSelectionViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J(\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&J(\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/common/preset/d;", "Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "VM", "Lun/d;", "", "scaleUp", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Landroid/animation/Animator$AnimatorListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lgn/c;", "f", "show", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface d<VM extends c<?>> extends un.d<VM> {

    /* JADX INFO: compiled from: PresetSelectionViewHolder.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ gn.c a(d dVar, boolean z11, long j11, Animator.AnimatorListener animatorListener, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScalingPresetButton");
            }
            if ((i11 & 2) != 0) {
                j11 = 75;
            }
            if ((i11 & 4) != 0) {
                animatorListener = null;
            }
            return dVar.f(z11, j11, animatorListener);
        }
    }

    gn.c f(boolean scaleUp, long duration, Animator.AnimatorListener listener);

    gn.c h(boolean show, long duration, Animator.AnimatorListener listener);
}
