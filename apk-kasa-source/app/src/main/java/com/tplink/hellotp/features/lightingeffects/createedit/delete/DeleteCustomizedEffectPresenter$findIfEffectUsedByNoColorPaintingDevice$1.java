package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.features.lightingeffects.createedit.delete.c;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: DeleteCustomizedEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectPresenter$findIfEffectUsedByNoColorPaintingDevice$1", f = "DeleteCustomizedEffectPresenter.kt", l = {BR.needCleaning}, m = "invokeSuspend")
final class DeleteCustomizedEffectPresenter$findIfEffectUsedByNoColorPaintingDevice$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ String $deletedEffectId;
    int label;
    final /* synthetic */ DeleteCustomizedEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeleteCustomizedEffectPresenter$findIfEffectUsedByNoColorPaintingDevice$1(DeleteCustomizedEffectPresenter deleteCustomizedEffectPresenter, String str, kotlin.coroutines.c<? super DeleteCustomizedEffectPresenter$findIfEffectUsedByNoColorPaintingDevice$1> cVar) {
        super(2, cVar);
        this.this$0 = deleteCustomizedEffectPresenter;
        this.$deletedEffectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DeleteCustomizedEffectPresenter$findIfEffectUsedByNoColorPaintingDevice$1(this.this$0, this.$deletedEffectId, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        b bVar;
        c.ShowProgressState showProgressState;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        boolean z11 = true;
        try {
            try {
                if (i11 == 0) {
                    g.b(obj);
                    com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a aVar = this.this$0.getLightingEffectUsageInteractor;
                    String str = this.$deletedEffectId;
                    this.label = 1;
                    obj = aVar.e0(str, this);
                    if (obj == objD) {
                        return objD;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g.b(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                b bVar2 = (b) this.this$0.B8();
                if (bVar2 != null) {
                    if (!zBooleanValue) {
                        z11 = false;
                    }
                    bVar2.O8(new c.FindIfEffectUsedByNoColorPaintingDeviceResult(z11));
                }
                bVar = (b) this.this$0.B8();
            } catch (Exception unused) {
                b bVar3 = (b) this.this$0.B8();
                if (bVar3 != null) {
                    bVar3.O8(new c.FindIfEffectUsedByNoColorPaintingDeviceResult(false));
                }
                bVar = (b) this.this$0.B8();
                if (bVar != null) {
                    showProgressState = new c.ShowProgressState(false);
                }
            }
            if (bVar != null) {
                showProgressState = new c.ShowProgressState(false);
                bVar.O8(showProgressState);
            }
            return j.f86523a;
        } catch (Throwable th2) {
            b bVar4 = (b) this.this$0.B8();
            if (bVar4 != null) {
                bVar4.O8(new c.ShowProgressState(false));
            }
            throw th2;
        }
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((DeleteCustomizedEffectPresenter$findIfEffectUsedByNoColorPaintingDevice$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
