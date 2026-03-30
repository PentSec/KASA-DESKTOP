package com.tplink.iot.viewmodel.account;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.tplink.cloud.bean.webservice.result.AccountAvatarResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libbaseui.base.utils.j;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.context.AccountTokenInstance;
import df0.l;
import java.io.File;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes5.dex */
public class AccountInfoViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r10.d f57905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TCAccountRepository f57906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPIoTClientManager f57907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f57908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediatorLiveData<TCAccountBean> f57909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<Boolean> f57910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<h> f57911g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MutableLiveData<Boolean> f57912i;

    class a implements Observer<TCAccountBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            if (tCAccountBean != null) {
                AccountInfoViewModel.this.f57908d = tCAccountBean.getCloudUserName();
            }
            AccountInfoViewModel.this.f57909e.setValue(tCAccountBean);
        }
    }

    class b implements df0.g<AccountAvatarResult> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(AccountAvatarResult accountAvatarResult) throws Exception {
            AccountInfoViewModel.this.f57911g.postValue(AccountInfoViewModel.this.new h(0));
        }
    }

    class c implements df0.g<Throwable> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            AccountInfoViewModel.this.f57911g.postValue(AccountInfoViewModel.this.new h(1));
        }
    }

    class d implements l<byte[], t<AccountAvatarResult>> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<AccountAvatarResult> apply(byte[] bArr) throws Exception {
            return AccountInfoViewModel.this.f57906b.u1("image/png", bArr);
        }
    }

    class e implements l<Uri, byte[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Matrix f57917a;

        e(Matrix matrix) {
            this.f57917a = matrix;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public byte[] apply(Uri uri) throws Exception {
            Bitmap bitmapV = AccountInfoViewModel.this.v(uri, this.f57917a);
            AccountInfoViewModel.this.f57911g.postValue(AccountInfoViewModel.this.new h(-1, bitmapV));
            return AccountInfoViewModel.this.w(bitmapV);
        }
    }

    class f implements df0.a {
        f() {
        }

        @Override // df0.a
        public void run() throws Exception {
            s30.e.p().f("");
            s30.e.p().a("");
            e70.e.t().clear();
            j.c();
            zd0.a.m0().h("");
            AccountInfoViewModel.this.f57912i.postValue(Boolean.TRUE);
        }
    }

    class g implements df0.g<io.reactivex.disposables.b> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            AccountTokenInstance.getInstance().refreshToken(null);
            AccountInfoViewModel.this.f57912i.setValue(null);
        }
    }

    public AccountInfoViewModel(@NonNull Application application) {
        super(application);
        this.f57908d = null;
        this.f57909e = new MediatorLiveData<>();
        this.f57910f = new MutableLiveData<>();
        this.f57911g = new MutableLiveData<>();
        this.f57912i = new MutableLiveData<>();
        this.f57905a = r10.d.H0();
        this.f57906b = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        this.f57907c = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        this.f57909e.addSource(this.f57906b.V(), new a());
    }

    private int F(String str) {
        int i11;
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                i11 = 180;
            } else if (attributeInt == 6) {
                i11 = 90;
            } else {
                if (attributeInt != 8) {
                    return 0;
                }
                i11 = SubsamplingScaleImageView.ORIENTATION_270;
            }
            return i11;
        } catch (IOException e11) {
            qb0.a.e(e11.toString());
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap v(Uri uri, Matrix matrix) throws IOException {
        Bitmap bitmap = MediaStore.Images.Media.getBitmap(getApplication().getContentResolver(), uri);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width > height ? height : width;
        Bitmap bitmapCreateBitmap = matrix != null ? Bitmap.createBitmap(bitmap, (width - i11) / 2, (height - i11) / 2, i11, i11, matrix, true) : Bitmap.createBitmap(bitmap, (width - i11) / 2, (height - i11) / 2, i11, i11);
        bitmap.isRecycled();
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00cf -> B:62:0x00d6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] w(android.graphics.Bitmap r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.account.AccountInfoViewModel.w(android.graphics.Bitmap):byte[]");
    }

    private void y(MutableLiveData<Boolean> mutableLiveData) {
        if (this.f57906b.C0()) {
            mutableLiveData.setValue(Boolean.TRUE);
        } else {
            mutableLiveData.setValue(null);
        }
    }

    public void A() {
        TCAccountRepository tCAccountRepository = this.f57906b;
        tCAccountRepository.W(tCAccountRepository.d0().getCloudUserName()).R0(jf0.a.c()).L0();
    }

    public LiveData<h> B() {
        return this.f57911g;
    }

    public LiveData<Boolean> C() {
        return this.f57910f;
    }

    public String D() {
        String strF = this.f57905a.f(this.f57908d, "");
        if (!strF.isEmpty()) {
            if (new File(getApplication().getCacheDir().getAbsolutePath() + "/image_cache/" + strF).exists()) {
                return strF;
            }
        }
        return "";
    }

    public LiveData<Boolean> E() {
        return this.f57912i;
    }

    public void G() {
        this.f57907c.r2().G(jf0.a.c()).o(new g()).k(new f()).C();
    }

    public void H() {
        y(this.f57910f);
    }

    public void I(String str) {
        String strF = this.f57905a.f(this.f57908d, "");
        String strSubstring = str.substring(str.lastIndexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR) + 1);
        if (strF.equals(strSubstring)) {
            return;
        }
        if (!strF.isEmpty()) {
            File file = new File(getApplication().getCacheDir().getAbsolutePath() + "/image_cache/" + strF);
            if (file.exists()) {
                file.delete();
            }
        }
        this.f57905a.k(this.f57908d, strSubstring);
    }

    public void J(Uri uri, Matrix matrix) {
        if (this.f57906b.C0()) {
            q.h0(uri).i0(new e(matrix)).P(new d()).R0(jf0.a.c()).N0(new b(), new c());
        } else {
            this.f57911g.setValue(null);
        }
    }

    public void K(File file) {
        if (file == null) {
            this.f57911g.setValue(new h(1));
            return;
        }
        int iF = F(file.getAbsolutePath());
        Matrix matrix = new Matrix();
        matrix.postRotate(iF);
        J(Uri.fromFile(file), matrix);
    }

    public LiveData<TCAccountBean> z() {
        return this.f57909e;
    }

    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f57922b;

        public h(int i11, Bitmap bitmap) {
            this.f57921a = i11;
            this.f57922b = bitmap;
        }

        public int a() {
            return this.f57921a;
        }

        public Bitmap b() {
            return this.f57922b;
        }

        public h(int i11) {
            this.f57921a = i11;
        }
    }
}
