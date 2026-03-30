package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPresetSectionContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/d;", "", "<init>", "()V", "a", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/d$a;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class d {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.colorpreset.d$a, reason: from toString */
    /* JADX INFO: compiled from: ColorPresetSectionContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/d$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/d;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "a", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "b", "()Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "viewModel", "I", "()I", "position", "<init>", "(Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ColorPresetApplied extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final ColorPresetItemViewModel viewModel;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ColorPresetApplied(ColorPresetItemViewModel viewModel, int i11) {
            super(null);
            j.h(viewModel, "viewModel");
            this.viewModel = viewModel;
            this.position = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ColorPresetItemViewModel getViewModel() {
            return this.viewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ColorPresetApplied)) {
                return false;
            }
            ColorPresetApplied colorPresetApplied = (ColorPresetApplied) other;
            return j.c(this.viewModel, colorPresetApplied.viewModel) && this.position == colorPresetApplied.position;
        }

        public int hashCode() {
            return (this.viewModel.hashCode() * 31) + Integer.hashCode(this.position);
        }

        public String toString() {
            return "ColorPresetApplied(viewModel=" + this.viewModel + ", position=" + this.position + ')';
        }
    }

    public /* synthetic */ d(kotlin.jvm.internal.f fVar) {
        this();
    }

    private d() {
    }
}
