package com.tplink.hellotp.features.lightingeffects.listpicker;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: PredefinedEffectsPickerContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/listpicker/c;", "", "<init>", "()V", "a", "b", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/c$a;", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/c$b;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class c {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.listpicker.c$a, reason: from toString */
    /* JADX INFO: compiled from: PredefinedEffectsPickerContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/listpicker/c$a;", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "Lyh/a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "viewModels", "<init>", "(Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DataState extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<LightingEffectItemViewModel> viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataState(List<LightingEffectItemViewModel> viewModels) {
            super(null);
            j.h(viewModels, "viewModels");
            this.viewModels = viewModels;
        }

        public final List<LightingEffectItemViewModel> a() {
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

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.listpicker.c$b, reason: from toString */
    /* JADX INFO: compiled from: PredefinedEffectsPickerContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0010\u001a\u00060\nj\u0002`\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001b\u0010\u0010\u001a\u00060\nj\u0002`\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/listpicker/c$b;", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ErrorState extends c {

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

    public /* synthetic */ c(f fVar) {
        this();
    }

    private c() {
    }
}
