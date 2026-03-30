package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPresetSectionContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e;", "", "<init>", "()V", "a", "b", "c", "d", "e", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$c;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$d;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$e;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class e {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.colorpreset.e$a, reason: from toString */
    /* JADX INFO: compiled from: ColorPresetSectionContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "a", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "getViewModel", "()Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "viewModel", "b", "I", "()I", "position", "<init>", "(Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ColorPresetAppliedState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final ColorPresetItemViewModel viewModel;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ColorPresetAppliedState(ColorPresetItemViewModel viewModel, int i11) {
            super(null);
            j.h(viewModel, "viewModel");
            this.viewModel = viewModel;
            this.position = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ColorPresetAppliedState)) {
                return false;
            }
            ColorPresetAppliedState colorPresetAppliedState = (ColorPresetAppliedState) other;
            return j.c(this.viewModel, colorPresetAppliedState.viewModel) && this.position == colorPresetAppliedState.position;
        }

        public int hashCode() {
            return (this.viewModel.hashCode() * 31) + Integer.hashCode(this.position);
        }

        public String toString() {
            return "ColorPresetAppliedState(viewModel=" + this.viewModel + ", position=" + this.position + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.colorpreset.e$b, reason: from toString */
    /* JADX INFO: compiled from: ColorPresetSectionContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$b;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "viewModels", "<init>", "(Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DataState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<ColorPresetItemViewModel> viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataState(List<ColorPresetItemViewModel> viewModels) {
            super(null);
            j.h(viewModels, "viewModels");
            this.viewModels = viewModels;
        }

        public final List<ColorPresetItemViewModel> a() {
            return this.viewModels;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DataState) && j.c(this.viewModels, ((DataState) other).viewModels);
        }

        public int hashCode() {
            return this.viewModels.hashCode();
        }

        public String toString() {
            return "DataState(viewModels=" + this.viewModels + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.colorpreset.e$c, reason: from toString */
    /* JADX INFO: compiled from: ColorPresetSectionContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$c;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "editMode", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class EditModeState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean editMode;

        public EditModeState(boolean z11) {
            super(null);
            this.editMode = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEditMode() {
            return this.editMode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EditModeState) && this.editMode == ((EditModeState) other).editMode;
        }

        public int hashCode() {
            boolean z11 = this.editMode;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "EditModeState(editMode=" + this.editMode + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.colorpreset.e$d, reason: from toString */
    /* JADX INFO: compiled from: ColorPresetSectionContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0010\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001b\u0010\u0010\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$d;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ErrorState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorState(Exception exception) {
            super(null);
            j.h(exception, "exception");
            this.exception = exception;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorState) && j.c(this.exception, ((ErrorState) other).exception);
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        public String toString() {
            return "ErrorState(exception=" + this.exception + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.colorpreset.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ColorPresetSectionContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e$e;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/e;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0308e extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0308e f18210a = new C0308e();

        private C0308e() {
            super(null);
        }
    }

    public /* synthetic */ e(kotlin.jvm.internal.f fVar) {
        this();
    }

    private e() {
    }
}
