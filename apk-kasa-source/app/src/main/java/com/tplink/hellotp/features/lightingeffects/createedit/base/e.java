package com.tplink.hellotp.features.lightingeffects.createedit.base;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import vh.SyncEffectResult;

/* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "", "<init>", "()V", "a", "b", "c", "d", "e", "f", "g", "h", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$c;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$d;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$e;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$f;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$g;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$h;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class e {

    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18013a = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.e$b, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "a", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "b", "()Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "Z", "()Z", "previewEffect", "<init>", "(Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DataState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final CustomEffectViewModelData viewModelData;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean previewEffect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataState(CustomEffectViewModelData viewModelData, boolean z11) {
            super(null);
            j.h(viewModelData, "viewModelData");
            this.viewModelData = viewModelData;
            this.previewEffect = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getPreviewEffect() {
            return this.previewEffect;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final CustomEffectViewModelData getViewModelData() {
            return this.viewModelData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataState)) {
                return false;
            }
            DataState dataState = (DataState) other;
            return j.c(this.viewModelData, dataState.viewModelData) && this.previewEffect == dataState.previewEffect;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int iHashCode = this.viewModelData.hashCode() * 31;
            boolean z11 = this.previewEffect;
            ?? r12 = z11;
            if (z11) {
                r12 = 1;
            }
            return iHashCode + r12;
        }

        public String toString() {
            return "DataState(viewModelData=" + this.viewModelData + ", previewEffect=" + this.previewEffect + ')';
        }

        public /* synthetic */ DataState(CustomEffectViewModelData customEffectViewModelData, boolean z11, int i11, kotlin.jvm.internal.f fVar) {
            this(customEffectViewModelData, (i11 & 2) != 0 ? true : z11);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.e$c, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$c;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "needReplacement", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DeleteState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean needReplacement;

        public DeleteState() {
            this(false, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getNeedReplacement() {
            return this.needReplacement;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeleteState) && this.needReplacement == ((DeleteState) other).needReplacement;
        }

        public int hashCode() {
            boolean z11 = this.needReplacement;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "DeleteState(needReplacement=" + this.needReplacement + ')';
        }

        public DeleteState(boolean z11) {
            super(null);
            this.needReplacement = z11;
        }

        public /* synthetic */ DeleteState(boolean z11, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? false : z11);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.e$d, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u000f\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001b\u0010\u000f\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$d;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ErrorState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorState(Exception exception) {
            super(null);
            j.h(exception, "exception");
            this.exception = exception;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Exception getException() {
            return this.exception;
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

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.e$e, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$e;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "shouldConfirm", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ExitScreenState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean shouldConfirm;

        public ExitScreenState() {
            this(false, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getShouldConfirm() {
            return this.shouldConfirm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExitScreenState) && this.shouldConfirm == ((ExitScreenState) other).shouldConfirm;
        }

        public int hashCode() {
            boolean z11 = this.shouldConfirm;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "ExitScreenState(shouldConfirm=" + this.shouldConfirm + ')';
        }

        public ExitScreenState(boolean z11) {
            super(null);
            this.shouldConfirm = z11;
        }

        public /* synthetic */ ExitScreenState(boolean z11, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? false : z11);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.e$f, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$f;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "loading", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class LoadingState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean loading;

        public LoadingState(boolean z11) {
            super(null);
            this.loading = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadingState) && this.loading == ((LoadingState) other).loading;
        }

        public int hashCode() {
            boolean z11 = this.loading;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "LoadingState(loading=" + this.loading + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.e$g, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$g;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "a", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "()Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "effect", "<init>", "(Lcom/tplinkra/lightingeffects/model/CustomizedEffect;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class SaveSuccessfulState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final CustomizedEffect effect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveSuccessfulState(CustomizedEffect effect) {
            super(null);
            j.h(effect, "effect");
            this.effect = effect;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CustomizedEffect getEffect() {
            return this.effect;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveSuccessfulState) && j.c(this.effect, ((SaveSuccessfulState) other).effect);
        }

        public int hashCode() {
            return this.effect.hashCode();
        }

        public String toString() {
            return "SaveSuccessfulState(effect=" + this.effect + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.e$h, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e$h;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lvh/a;", "a", "Lvh/a;", "()Lvh/a;", "syncEffectResult", "<init>", "(Lvh/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class SyncFailedState extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SyncEffectResult syncEffectResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SyncFailedState(SyncEffectResult syncEffectResult) {
            super(null);
            j.h(syncEffectResult, "syncEffectResult");
            this.syncEffectResult = syncEffectResult;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SyncEffectResult getSyncEffectResult() {
            return this.syncEffectResult;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SyncFailedState) && j.c(this.syncEffectResult, ((SyncFailedState) other).syncEffectResult);
        }

        public int hashCode() {
            return this.syncEffectResult.hashCode();
        }

        public String toString() {
            return "SyncFailedState(syncEffectResult=" + this.syncEffectResult + ')';
        }
    }

    public /* synthetic */ e(kotlin.jvm.internal.f fVar) {
        this();
    }

    private e() {
    }
}
