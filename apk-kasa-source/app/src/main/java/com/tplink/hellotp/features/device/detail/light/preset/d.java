package com.tplink.hellotp.features.device.detail.light.preset;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightPresetSelectionContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/d;", "", "<init>", "()V", "a", "b", "Lcom/tplink/hellotp/features/device/detail/light/preset/d$a;", "Lcom/tplink/hellotp/features/device/detail/light/preset/d$b;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class d {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.preset.d$a, reason: from toString */
    /* JADX INFO: compiled from: LightPresetSelectionContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/d$a;", "Lcom/tplink/hellotp/features/device/detail/light/preset/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "a", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "()Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "viewModel", "b", "I", "getPosition", "()I", "position", "<init>", "(Lcom/tplink/hellotp/features/device/detail/light/preset/f;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ApplyPreset extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final LightPresetSelectionItemViewModel viewModel;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApplyPreset(LightPresetSelectionItemViewModel viewModel, int i11) {
            super(null);
            j.h(viewModel, "viewModel");
            this.viewModel = viewModel;
            this.position = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final LightPresetSelectionItemViewModel getViewModel() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ApplyPreset)) {
                return false;
            }
            ApplyPreset applyPreset = (ApplyPreset) other;
            return j.c(this.viewModel, applyPreset.viewModel) && this.position == applyPreset.position;
        }

        public int hashCode() {
            return (this.viewModel.hashCode() * 31) + Integer.hashCode(this.position);
        }

        public String toString() {
            return "ApplyPreset(viewModel=" + this.viewModel + ", position=" + this.position + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.light.preset.d$b, reason: from toString */
    /* JADX INFO: compiled from: LightPresetSelectionContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/d$b;", "Lcom/tplink/hellotp/features/device/detail/light/preset/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "a", "Ljava/util/List;", "getViewModels", "()Ljava/util/List;", "viewModels", "<init>", "(Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class RefreshPresets extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<LightPresetSelectionItemViewModel> viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RefreshPresets(List<LightPresetSelectionItemViewModel> viewModels) {
            super(null);
            j.h(viewModels, "viewModels");
            this.viewModels = viewModels;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RefreshPresets) && j.c(this.viewModels, ((RefreshPresets) other).viewModels);
        }

        public int hashCode() {
            return this.viewModels.hashCode();
        }

        public String toString() {
            return "RefreshPresets(viewModels=" + this.viewModels + ')';
        }
    }

    public /* synthetic */ d(kotlin.jvm.internal.f fVar) {
        this();
    }

    private d() {
    }
}
