package com.tplink.hellotp.features.scene;

import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.db.android.DatabaseManager;
import com.tplinkra.db.android.model.LocalDBScene;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.scenes.AbstractScene;
import com.tplinkra.scenes.Scene;
import com.tplinkra.scenes.android.LocalSceneDBHelper;
import com.tplinkra.scenes.impl.DeviceRemovedRequest;
import com.tplinkra.scenes.impl.IOTScene;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SceneRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f20533d = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DatabaseManager f20534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f20535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Scene f20536c;

    /* JADX INFO: compiled from: SceneRepository.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f20537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f20538d;

        a(String str, String str2) {
            this.f20537c = str;
            this.f20538d = str2;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(d.f20533d, "Successfully reported device removed - " + this.f20537c + ", " + this.f20538d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(d.f20533d, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f20533d, "onFailed to report device removed - " + this.f20537c + ", " + this.f20538d);
        }
    }

    public d(DatabaseManager databaseManager, zd0.a aVar, Scene scene) {
        this.f20534a = databaseManager;
        this.f20535b = aVar;
        this.f20536c = scene;
    }

    public void b(String str, String str2) {
        c(str, str2, new a(str, str2));
    }

    public void c(String str, String str2, ResponseHandler responseHandler) {
        DeviceRemovedRequest deviceRemovedRequest = new DeviceRemovedRequest();
        deviceRemovedRequest.setDeviceId(str);
        ((AbstractScene) this.f20536c).invoke(new IOTRequest(ContextFactory.b(td0.c.o(this.f20535b), null), deviceRemovedRequest), responseHandler);
    }

    @NonNull
    public IOTScene d(Long l11) {
        try {
            LocalDBScene localDBScene = this.f20534a.getSceneV2DAO().get(l11);
            return localDBScene != null ? LocalSceneDBHelper.convert(localDBScene) : new IOTScene();
        } catch (SQLException e11) {
            r.b(f20533d, Log.getStackTraceString(e11));
            return new IOTScene();
        }
    }

    public List<IOTScene> e() {
        Paginator paginator = new Paginator();
        paginator.setPageSize(100L);
        paginator.setFrom(0L);
        ArrayList arrayList = new ArrayList();
        SortBy sortBy = new SortBy();
        sortBy.setKey("usageCount");
        sortBy.setValue(NotificationMsgParam.MessageQueryDirection.DESC);
        ArrayList arrayList2 = new ArrayList();
        try {
            Iterator<LocalDBScene> it = this.f20534a.getSceneV2DAO().list(paginator, arrayList, sortBy).iterator();
            while (it.hasNext()) {
                try {
                    arrayList2.add(LocalSceneDBHelper.convert(it.next()));
                } catch (Exception e11) {
                    r.b(f20533d, Log.getStackTraceString(e11));
                }
            }
        } catch (SQLException e12) {
            r.b(f20533d, Log.getStackTraceString(e12));
        }
        return arrayList2;
    }

    public void f() {
        try {
            this.f20534a.getSceneV2DAO().deleteAll();
        } catch (SQLException e11) {
            r.b(f20533d, Log.getStackTraceString(e11));
        }
        try {
            this.f20534a.getSceneDAO().removeAll();
        } catch (Exception e12) {
            r.b(f20533d, Log.getStackTraceString(e12));
        }
    }
}
