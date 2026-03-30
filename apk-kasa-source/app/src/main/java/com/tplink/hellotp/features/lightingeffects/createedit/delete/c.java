package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: DeleteCustomizedEffectContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c;", "", "<init>", "()V", "a", "b", "c", "d", "e", "f", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$c;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$d;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$e;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$f;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class c {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.delete.c$a, reason: from toString */
    /* JADX INFO: compiled from: DeleteCustomizedEffectContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lyh/a;", "a", "Lyh/a;", "()Lyh/a;", "originalViewModel", "b", "replacementViewModel", "<init>", "(Lyh/a;Lyh/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DataState extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final LightingEffectItemViewModel originalViewModel;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final LightingEffectItemViewModel replacementViewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataState(LightingEffectItemViewModel originalViewModel, LightingEffectItemViewModel replacementViewModel) {
            super(null);
            j.h(originalViewModel, "originalViewModel");
            j.h(replacementViewModel, "replacementViewModel");
            this.originalViewModel = originalViewModel;
            this.replacementViewModel = replacementViewModel;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final LightingEffectItemViewModel getOriginalViewModel() {
            return this.originalViewModel;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final LightingEffectItemViewModel getReplacementViewModel() {
            return this.replacementViewModel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataState)) {
                return false;
            }
            DataState dataState = (DataState) other;
            return j.c(this.originalViewModel, dataState.originalViewModel) && j.c(this.replacementViewModel, dataState.replacementViewModel);
        }

        public int hashCode() {
            return (this.originalViewModel.hashCode() * 31) + this.replacementViewModel.hashCode();
        }

        public String toString() {
            return "DataState(originalViewModel=" + this.originalViewModel + ", replacementViewModel=" + this.replacementViewModel + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.delete.c$b, reason: from toString */
    /* JADX INFO: compiled from: DeleteCustomizedEffectContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;", "a", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;", "deleteEffectResult", "<init>", "(Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DeleteSuccessful extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final DeleteEffectResult deleteEffectResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteSuccessful(DeleteEffectResult deleteEffectResult) {
            super(null);
            j.h(deleteEffectResult, "deleteEffectResult");
            this.deleteEffectResult = deleteEffectResult;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DeleteEffectResult getDeleteEffectResult() {
            return this.deleteEffectResult;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeleteSuccessful) && j.c(this.deleteEffectResult, ((DeleteSuccessful) other).deleteEffectResult);
        }

        public int hashCode() {
            return this.deleteEffectResult.hashCode();
        }

        public String toString() {
            return "DeleteSuccessful(deleteEffectResult=" + this.deleteEffectResult + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.delete.c$c, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: DeleteCustomizedEffectContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u000f\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001b\u0010\u000f\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$c;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ErrorState extends c {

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

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.delete.c$d, reason: from toString */
    /* JADX INFO: compiled from: DeleteCustomizedEffectContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$d;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "isUsed", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class FindIfEffectUsedByNoColorPaintingDeviceResult extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean isUsed;

        public FindIfEffectUsedByNoColorPaintingDeviceResult(boolean z11) {
            super(null);
            this.isUsed = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsUsed() {
            return this.isUsed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FindIfEffectUsedByNoColorPaintingDeviceResult) && this.isUsed == ((FindIfEffectUsedByNoColorPaintingDeviceResult) other).isUsed;
        }

        public int hashCode() {
            boolean z11 = this.isUsed;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "FindIfEffectUsedByNoColorPaintingDeviceResult(isUsed=" + this.isUsed + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.delete.c$e, reason: from toString */
    /* JADX INFO: compiled from: DeleteCustomizedEffectContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$e;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "loading", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class LoadingState extends c {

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

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.delete.c$f, reason: from toString */
    /* JADX INFO: compiled from: DeleteCustomizedEffectContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c$f;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "progressing", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ShowProgressState extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean progressing;

        public ShowProgressState(boolean z11) {
            super(null);
            this.progressing = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getProgressing() {
            return this.progressing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowProgressState) && this.progressing == ((ShowProgressState) other).progressing;
        }

        public int hashCode() {
            boolean z11 = this.progressing;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "ShowProgressState(progressing=" + this.progressing + ')';
        }
    }

    public /* synthetic */ c(f fVar) {
        this();
    }

    private c() {
    }
}
