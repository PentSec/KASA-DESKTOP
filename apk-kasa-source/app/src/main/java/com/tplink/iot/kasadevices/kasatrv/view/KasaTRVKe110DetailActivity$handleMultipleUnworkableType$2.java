package com.tplink.iot.kasadevices.kasatrv.view;

import com.tplink.kasa_android.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleMultipleUnworkableType$2", f = "KasaTRVKe110DetailActivity.kt", l = {}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$handleMultipleUnworkableType$2 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ List<es.l> $list;
    final /* synthetic */ int $unworkableDeviceCount;
    int label;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$handleMultipleUnworkableType$2(KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, int i11, List<es.l> list, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$handleMultipleUnworkableType$2> cVar) {
        super(2, cVar);
        this.this$0 = kasaTRVKe110DetailActivity;
        this.$unworkableDeviceCount = i11;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTRVKe110DetailActivity$handleMultipleUnworkableType$2(this.this$0, this.$unworkableDeviceCount, this.$list, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String string;
        Object next;
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pf0.g.b(obj);
        KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = this.this$0;
        int i11 = this.$unworkableDeviceCount;
        if (i11 == 1) {
            Object[] objArr = new Object[1];
            Iterator<T> it = this.$list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((es.l) next).j()) {
                    break;
                }
            }
            es.l lVar = (es.l) next;
            objArr[0] = lVar != null ? lVar.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String() : null;
            string = kasaTRVKe110DetailActivity.getString(R.string.trv_unworkable_message_single, objArr);
        } else {
            string = i11 == this.$list.size() ? this.this$0.getString(R.string.trv_device_error_message_all) : this.this$0.getString(R.string.trv_device_error_message_multiple, kotlin.coroutines.jvm.internal.a.b(this.$unworkableDeviceCount));
        }
        kotlin.jvm.internal.j.g(string, "when (unworkableDeviceCo…eviceCount)\n            }");
        KasaTRVKe110DetailActivity.Ok(kasaTRVKe110DetailActivity, string, null, 2, null);
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$handleMultipleUnworkableType$2) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
