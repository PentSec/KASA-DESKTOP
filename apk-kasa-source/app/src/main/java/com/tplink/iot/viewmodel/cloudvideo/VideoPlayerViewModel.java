package com.tplink.iot.viewmodel.cloudvideo;

import android.app.Application;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class VideoPlayerViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ALCameraDevice f58049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f58050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SingleLiveEvent<Boolean> f58051c;

    class b implements ze0.s<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f58053a;

        b(Bitmap bitmap) {
            this.f58053a = bitmap;
        }

        @Override // ze0.s
        public void subscribe(ze0.r<Boolean> rVar) throws Exception {
            rVar.onNext(Boolean.valueOf(VideoPlayerViewModel.this.r(this.f58053a)));
            rVar.onComplete();
        }
    }

    public VideoPlayerViewModel(@NonNull Application application) {
        super(application);
        this.f58050b = "";
        this.f58051c = new SingleLiveEvent<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str = File.separator;
        sb2.append(str);
        sb2.append("cloudvideo");
        sb2.append(str);
        sb2.append(strValueOf);
        sb2.append(".jpg");
        String string = sb2.toString();
        a80.d.D(this.f58049a, strValueOf, string, -1);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(string));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            bitmap.recycle();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void z(ALCameraDevice aLCameraDevice) {
        if (aLCameraDevice == null || g80.x.a(this.f58049a, aLCameraDevice)) {
            return;
        }
        this.f58049a = aLCameraDevice;
    }

    public void q(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        ze0.q.o(new b(bitmap)).R0(jf0.a.c()).o0(bf0.a.a()).subscribe(new a());
    }

    public LiveData<Boolean> s() {
        return this.f58051c;
    }

    public CloudVideoItem t(String str, List<CloudVideoItem> list) {
        if (str != null && list != null) {
            for (CloudVideoItem cloudVideoItem : list) {
                if (str.equals(cloudVideoItem.getCloudVideo().getUuid())) {
                    return cloudVideoItem;
                }
            }
        }
        return null;
    }

    public boolean u(long j11) {
        return System.currentTimeMillis() > j11;
    }

    public void v(String str, int i11) {
        a80.d.D(this.f58049a, String.valueOf(System.currentTimeMillis()), str, i11);
    }

    public void w(String str) {
        if (str == null) {
            str = "";
        }
        this.f58050b = str;
        z(TextUtils.isEmpty(str) ? null : TPIoTClientManager.Y0(this.f58050b).getCameraDevice());
    }

    public void y(String str, ALCameraDevice aLCameraDevice) {
        if (str == null) {
            str = "";
        }
        this.f58050b = str;
        z(aLCameraDevice);
    }

    class a implements ze0.v<Boolean> {
        a() {
        }

        @Override // ze0.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            VideoPlayerViewModel.this.f58051c.postValue(Boolean.TRUE);
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
        }

        @Override // ze0.v
        public void onComplete() {
        }
    }
}
