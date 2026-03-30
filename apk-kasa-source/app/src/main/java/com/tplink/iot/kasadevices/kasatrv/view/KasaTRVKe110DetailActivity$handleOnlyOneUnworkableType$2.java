package com.tplink.iot.kasadevices.kasatrv.view;

import com.tplink.kasa_android.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleOnlyOneUnworkableType$2", f = "KasaTRVKe110DetailActivity.kt", l = {}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$handleOnlyOneUnworkableType$2 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ List<es.l> $subDeviceList;
    final /* synthetic */ int $unworkableDeviceCount;
    final /* synthetic */ int $unworkableType;
    int label;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$handleOnlyOneUnworkableType$2(int i11, KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, int i12, List<es.l> list, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$handleOnlyOneUnworkableType$2> cVar) {
        super(2, cVar);
        this.$unworkableType = i11;
        this.this$0 = kasaTRVKe110DetailActivity;
        this.$unworkableDeviceCount = i12;
        this.$subDeviceList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTRVKe110DetailActivity$handleOnlyOneUnworkableType$2(this.$unworkableType, this.this$0, this.$unworkableDeviceCount, this.$subDeviceList, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String string;
        Object next;
        String string2;
        Object next2;
        String string3;
        Object next3;
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pf0.g.b(obj);
        int i11 = this.$unworkableType;
        if (i11 == 0) {
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = this.this$0;
            int i12 = this.$unworkableDeviceCount;
            if (i12 == 1) {
                Object[] objArr = new Object[1];
                Iterator<T> it = this.$subDeviceList.iterator();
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
                string = kasaTRVKe110DetailActivity.getString(R.string.low_battery_message_single, objArr);
            } else {
                string = i12 == this.$subDeviceList.size() ? this.this$0.getString(R.string.low_battery_message_all) : this.this$0.getString(R.string.low_battery_message_multiple, kotlin.coroutines.jvm.internal.a.b(this.$unworkableDeviceCount));
            }
            kotlin.jvm.internal.j.g(string, "when (unworkableDeviceCo…eCount)\n                }");
            Integer numB = kotlin.coroutines.jvm.internal.a.b(R.string.trv_how_to_replace_battery);
            final KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity2 = this.this$0;
            kasaTRVKe110DetailActivity.al(string, numB, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleOnlyOneUnworkableType$2.2
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    kasaTRVKe110DetailActivity2.Oj(2);
                }
            });
        } else if (i11 == 4) {
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity3 = this.this$0;
            int i13 = this.$unworkableDeviceCount;
            if (i13 == 1) {
                Object[] objArr2 = new Object[1];
                Iterator<T> it2 = this.$subDeviceList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (((es.l) next2).j()) {
                        break;
                    }
                }
                es.l lVar2 = (es.l) next2;
                objArr2[0] = lVar2 != null ? lVar2.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String() : null;
                string2 = kasaTRVKe110DetailActivity3.getString(R.string.trv_unworkable_message_single, objArr2);
            } else {
                string2 = i13 == this.$subDeviceList.size() ? this.this$0.getString(R.string.trv_device_error_message_all) : this.this$0.getString(R.string.trv_device_error_message_multiple, kotlin.coroutines.jvm.internal.a.b(this.$unworkableDeviceCount));
            }
            kotlin.jvm.internal.j.g(string2, "when(unworkableDeviceCou…eCount)\n                }");
            KasaTRVKe110DetailActivity.Ok(kasaTRVKe110DetailActivity3, string2, null, 2, null);
        } else if (i11 == 5) {
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity4 = this.this$0;
            int i14 = this.$unworkableDeviceCount;
            if (i14 == 1) {
                Object[] objArr3 = new Object[1];
                Iterator<T> it3 = this.$subDeviceList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                    if (((es.l) next3).j()) {
                        break;
                    }
                }
                es.l lVar3 = (es.l) next3;
                objArr3[0] = lVar3 != null ? lVar3.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String() : null;
                string3 = kasaTRVKe110DetailActivity4.getString(R.string.event_device_offline, objArr3);
            } else {
                string3 = i14 == this.$subDeviceList.size() ? this.this$0.getString(R.string.trv_offline_message_all) : this.this$0.getString(R.string.trv_offline_message_multiple, kotlin.coroutines.jvm.internal.a.b(this.$unworkableDeviceCount));
            }
            kotlin.jvm.internal.j.g(string3, "when(unworkableDeviceCou…eCount)\n                }");
            KasaTRVKe110DetailActivity.Ok(kasaTRVKe110DetailActivity4, string3, null, 2, null);
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$handleOnlyOneUnworkableType$2) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
