package com.tplink.hellotp.features.notification;

import androidx.annotation.Nullable;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.notifications.impl.CreateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.DeleteNotificationSettingsRequest;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsRequest;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsRequest;
import com.tplinkra.notifications.model.ChannelSettings;
import com.tplinkra.notifications.model.NotificationSetting;
import java.util.ArrayList;
import java.util.List;
import td0.c;

/* JADX INFO: compiled from: NotificationSettingRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zd0.a f18601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final aa.b f18602b;

    public a(zd0.a aVar, aa.b bVar) {
        this.f18601a = aVar;
        this.f18602b = bVar;
    }

    private void f(RetrieveNotificationSettingsRequest retrieveNotificationSettingsRequest, ResponseHandler responseHandler) {
        this.f18602b.invoke(IOTRequest.builder().withRequest(retrieveNotificationSettingsRequest).withIotContext(ContextFactory.b(c.o(this.f18601a), null)).build(), responseHandler);
    }

    public void a(NotificationSetting notificationSetting, ResponseHandler responseHandler) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(notificationSetting);
        b(arrayList, responseHandler);
    }

    public void b(List<NotificationSetting> list, ResponseHandler responseHandler) {
        this.f18602b.invoke(IOTRequest.builder().withIotContext(ContextFactory.b(c.o(this.f18601a), null)).withRequest(CreateNotificationSettingsRequest.builder().channelSettings(NotificationSetting.builder().channels(ChannelSettings.builder().push(true).build()).build()).notificationSettings(list).build()).build(), responseHandler);
    }

    public void c(DeviceContext deviceContext, ResponseHandler responseHandler) {
        DeleteNotificationSettingsRequest deleteNotificationSettingsRequestBuild = DeleteNotificationSettingsRequest.builder().device(be.a.b(deviceContext)).build();
        this.f18602b.invoke(IOTRequest.builder().withRequest(deleteNotificationSettingsRequestBuild).withIotContext(ContextFactory.b(c.o(this.f18601a), null)).build(), responseHandler);
    }

    public void d(List<String> list, ResponseHandler responseHandler) {
        DeleteNotificationSettingsRequest deleteNotificationSettingsRequestBuild = DeleteNotificationSettingsRequest.builder().ids(list).build();
        this.f18602b.invoke(IOTRequest.builder().withRequest(deleteNotificationSettingsRequestBuild).withIotContext(ContextFactory.b(c.o(this.f18601a), null)).build(), responseHandler);
    }

    @Nullable
    public NotificationSetting e(String str) {
        if (TextUtils.a(str)) {
            return null;
        }
        return this.f18602b.l(str);
    }

    public void g(DeviceContext deviceContext, ResponseHandler responseHandler) {
        RetrieveNotificationSettingsRequest retrieveNotificationSettingsRequest = new RetrieveNotificationSettingsRequest();
        retrieveNotificationSettingsRequest.setDevice(be.a.c(deviceContext));
        f(retrieveNotificationSettingsRequest, responseHandler);
    }

    public void h(DeviceContext deviceContext, ResponseHandler responseHandler) {
        RetrieveNotificationSettingsRequest retrieveNotificationSettingsRequest = new RetrieveNotificationSettingsRequest();
        retrieveNotificationSettingsRequest.setDevice(be.a.b(deviceContext));
        f(retrieveNotificationSettingsRequest, responseHandler);
    }

    public void i(NotificationSetting notificationSetting, ResponseHandler responseHandler) {
        this.f18602b.invoke(IOTRequest.builder().withIotContext(ContextFactory.b(c.o(this.f18601a), null)).withRequest(UpdateNotificationSettingsRequest.builder().channelSettings(NotificationSetting.builder().channels(ChannelSettings.builder().push(true).build()).build()).notificationSetting(notificationSetting).build()).build(), responseHandler);
    }
}
