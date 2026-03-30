package com.tplink.hellotp.domain.persondetection;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse;
import com.tplinkra.notifications.model.NotificationSetting;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: EnablePersonDetectionNotificationsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/notifications/model/NotificationSetting;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.persondetection.EnablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2", f = "EnablePersonDetectionNotificationsInteractor.kt", l = {}, m = "invokeSuspend")
final class EnablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2 extends SuspendLambda implements p<j0, c<? super NotificationSetting>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $enable;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EnablePersonDetectionNotificationsInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EnablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2(EnablePersonDetectionNotificationsInteractorImpl enablePersonDetectionNotificationsInteractorImpl, DeviceContext deviceContext, boolean z11, c<? super EnablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2> cVar) {
        super(2, cVar);
        this.this$0 = enablePersonDetectionNotificationsInteractorImpl;
        this.$deviceContext = deviceContext;
        this.$enable = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        EnablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2 enablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2 = new EnablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2(this.this$0, this.$deviceContext, this.$enable, cVar);
        enablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2.L$0 = obj;
        return enablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        mo.b bVar = new mo.b();
        this.this$0.getNotificationSettingRepository().h(this.$deviceContext, bVar);
        IOTResponse iOTResponseK = bVar.k();
        if (!td0.c.c(iOTResponseK, RetrieveNotificationSettingsResponse.class)) {
            return null;
        }
        Object data = iOTResponseK.getData();
        kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse");
        NotificationSetting notificationSettingU0 = this.this$0.U0(((RetrieveNotificationSettingsResponse) data).getSettings(), this.$deviceContext);
        if (notificationSettingU0 != null) {
            boolean z11 = this.$enable;
            EnablePersonDetectionNotificationsInteractorImpl enablePersonDetectionNotificationsInteractorImpl = this.this$0;
            notificationSettingU0.setEnabled(kotlin.coroutines.jvm.internal.a.a(z11));
            NotificationSetting notificationSettingW0 = enablePersonDetectionNotificationsInteractorImpl.W0(notificationSettingU0);
            if (notificationSettingW0 != null) {
                return notificationSettingW0;
            }
        }
        EnablePersonDetectionNotificationsInteractorImpl enablePersonDetectionNotificationsInteractorImpl2 = this.this$0;
        return enablePersonDetectionNotificationsInteractorImpl2.S0(enablePersonDetectionNotificationsInteractorImpl2.T0(this.$deviceContext, this.$enable));
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super NotificationSetting> cVar) {
        return ((EnablePersonDetectionNotificationsInteractorImpl$enablePersonDetectionNotifications$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
