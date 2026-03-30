package com.tplink.iot.kasadevices.kasatrv.view;

import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2", f = "KasaTRVKe110DetailActivity.kt", l = {}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ es.l $entry;
    final /* synthetic */ int $subDeviceSize;
    int label;
    final /* synthetic */ KasaTRVKe110DetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2(int i11, KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity, es.l lVar, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2> cVar) {
        super(2, cVar);
        this.$subDeviceSize = i11;
        this.this$0 = kasaTRVKe110DetailActivity;
        this.$entry = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2(this.$subDeviceSize, this.this$0, this.$entry, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pf0.g.b(obj);
        boolean z11 = this.$subDeviceSize == 1;
        this.this$0.Vi(z11 ? R.color.color_FFDBDC : R.color.color_FAECD1, z11 ? R.color.color_FF5156 : R.color.color_FF8400);
        final KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity = this.this$0;
        final es.l lVar = this.$entry;
        kasaTRVKe110DetailActivity.ak(new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                kasaTRVKe110DetailActivity.Nj(lVar);
            }
        });
        if (this.$entry.getDeviceError()) {
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity2 = this.this$0;
            String string = kasaTRVKe110DetailActivity2.getString(R.string.trv_unworkable_message_single, this.$entry.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String());
            kotlin.jvm.internal.j.g(string, "getString(R.string.trv_u…ssage_single, entry.name)");
            KasaTRVKe110DetailActivity.Ok(kasaTRVKe110DetailActivity2, string, null, 2, null);
        } else if (this.$entry.getIsSummerMode() && !this.this$0.oj().J2()) {
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity3 = this.this$0;
            String string2 = kasaTRVKe110DetailActivity3.getString(R.string.trv_summer_mode_on_message_single, this.$entry.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String());
            kotlin.jvm.internal.j.g(string2, "getString(R.string.trv_s…ssage_single, entry.name)");
            final KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity4 = this.this$0;
            final es.l lVar2 = this.$entry;
            yf0.a<pf0.j> aVar = new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    kasaTRVKe110DetailActivity4.Nj(lVar2);
                }
            };
            final KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity5 = this.this$0;
            kasaTRVKe110DetailActivity3.aj(R.color.color_FAECD1, R.color.color_FF8400, string2, R.string.smart_action_device_turn_off, aVar, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2.3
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
                    kasaTRVKe110DetailActivity5.Fk();
                }
            });
        } else if (this.$entry.getLowBattery()) {
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity6 = this.this$0;
            String string3 = kasaTRVKe110DetailActivity6.getString(R.string.low_battery_message_single, this.$entry.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String());
            kotlin.jvm.internal.j.g(string3, "getString(R.string.low_b…ssage_single, entry.name)");
            Integer numB = kotlin.coroutines.jvm.internal.a.b(R.string.trv_how_to_replace_battery);
            final KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity7 = this.this$0;
            kasaTRVKe110DetailActivity6.al(string3, numB, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2.4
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
                    kasaTRVKe110DetailActivity7.Oj(2);
                }
            });
        } else if (this.$entry.getIsOffline()) {
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity8 = this.this$0;
            String string4 = kasaTRVKe110DetailActivity8.getString(R.string.event_device_offline, this.$entry.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String());
            kotlin.jvm.internal.j.g(string4, "getString(R.string.event…vice_offline, entry.name)");
            KasaTRVKe110DetailActivity.Ok(kasaTRVKe110DetailActivity8, string4, null, 2, null);
        } else if (this.$entry.getWindowOpen()) {
            this.this$0.Vi(R.color.color_FAECD1, R.color.color_FF8400);
            KasaTRVKe110DetailActivity kasaTRVKe110DetailActivity9 = this.this$0;
            String string5 = kasaTRVKe110DetailActivity9.getString(R.string.window_open_detected_message_single, this.$entry.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String());
            kotlin.jvm.internal.j.g(string5, "getString(R.string.windo…ssage_single, entry.name)");
            KasaTRVKe110DetailActivity.Ok(kasaTRVKe110DetailActivity9, string5, null, 2, null);
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$handleOnlyOneSubDeviceException$2) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
