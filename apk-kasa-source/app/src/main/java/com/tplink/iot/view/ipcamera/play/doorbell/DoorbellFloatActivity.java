package com.tplink.iot.view.ipcamera.play.doorbell;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Rational;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityDoorbellFloatBinding;
import com.tplink.iot.viewmodel.ipcamera.play.DoorbellViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import vv.f;
import z70.t;

/* JADX INFO: loaded from: classes5.dex */
public class DoorbellFloatActivity extends BaseActivity implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityDoorbellFloatBinding f52527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DoorbellViewModel f52529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DoorbellLiveFragment f52530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DoorbellTalkFragment f52531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PictureInPictureParams.Builder f52532f;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52533a;

        static {
            int[] iArr = new int[NotificationEvent.values().length];
            f52533a = iArr;
            try {
                iArr[NotificationEvent.RING_EVENT_ARRIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private void gh() {
        if (this.f52530d == null) {
            this.f52530d = new DoorbellLiveFragment();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (!this.f52530d.isAdded()) {
            DoorbellLiveFragment doorbellLiveFragment = this.f52530d;
            fragmentTransactionBeginTransaction.add(R.id.video_fragment, doorbellLiveFragment, doorbellLiveFragment.getClass().getName());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private void hh() {
        if (this.f52531e == null) {
            this.f52531e = new DoorbellTalkFragment();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (!this.f52531e.isAdded()) {
            DoorbellTalkFragment doorbellTalkFragment = this.f52531e;
            fragmentTransactionBeginTransaction.add(R.id.talk_fragment, doorbellTalkFragment, doorbellTalkFragment.getClass().getName());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private void ih() {
        if (Build.VERSION.SDK_INT >= 26) {
            if (this.f52532f == null) {
                this.f52532f = new PictureInPictureParams.Builder();
            }
            this.f52532f.setAspectRatio(new Rational(4, 3));
            enterPictureInPictureMode(this.f52532f.build());
        }
    }

    private void initData() {
        this.f52529c = (DoorbellViewModel) ViewModelProviders.of(this).get(DoorbellViewModel.class);
        oh();
        this.f52529c.f59081b1.set(kh());
        this.f52529c.f59093p0.observe(this, new Observer() { // from class: aw.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f865a.mh((p20.a) obj);
            }
        });
    }

    private void initView() {
        ActivityDoorbellFloatBinding activityDoorbellFloatBinding = (ActivityDoorbellFloatBinding) DataBindingUtil.setContentView(this, R.layout.activity_doorbell_float);
        this.f52527a = activityDoorbellFloatBinding;
        activityDoorbellFloatBinding.e(this.f52529c);
        this.f52527a.d(this);
    }

    private boolean jh() {
        return isInPictureInPictureMode();
    }

    private boolean kh() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(String str, NotificationEvent notificationEvent) {
        ALCameraDevice cameraDevice = !TextUtils.isEmpty(str) ? TPIoTClientManager.Y0(str).getCameraDevice() : null;
        if (cameraDevice == null || TextUtils.isEmpty(cameraDevice.getDeviceName()) || a.f52533a[notificationEvent.ordinal()] != 1) {
            return;
        }
        this.f52527a.f26580g.setMessage(getString(R.string.doorbell_receive_new_ring_call, cameraDevice.getDeviceName()));
        this.f52527a.f26580g.f(3000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        finish();
    }

    public static void nh(Activity activity, String str, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) DoorbellFloatActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("answer_call_ring", z11);
        activity.startActivity(intent);
    }

    private void oh() {
        this.f52528b = getIntent().getStringExtra("device_id_md5");
        this.f52529c.c0(getIntent().getBooleanExtra("answer_call_ring", false));
        this.f52529c.e0(this.f52528b);
    }

    private void ph(ViewGroup.LayoutParams layoutParams) {
        int i11;
        int i12;
        float f11;
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f52528b).getCameraDevice();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        layoutParams.width = displayMetrics.widthPixels;
        if (cameraDevice == null || cameraDevice.getViewRatio() == null) {
            if (cameraDevice == null || DeviceModel.fromValue(cameraDevice.getModel()) != DeviceModel.CAMERA_DOORBELL_D230) {
                i11 = displayMetrics.widthPixels;
                f11 = (i11 / 16.0f) * 9.0f;
            } else {
                i12 = displayMetrics.widthPixels;
                f11 = (i12 / 4.0f) * 3.0f;
            }
        } else if (cameraDevice.getViewRatio().equals(VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
            i12 = displayMetrics.widthPixels;
            f11 = (i12 / 4.0f) * 3.0f;
        } else {
            i11 = displayMetrics.widthPixels;
            f11 = (i11 / 16.0f) * 9.0f;
        }
        layoutParams.height = ((int) f11) + t.a(this, 40.0f);
    }

    private void qh(boolean z11) {
        getWindow().getDecorView().setSystemUiVisibility(z11 ? 13572 : 12544);
        if (z11) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 1024;
            getWindow().setAttributes(attributes);
            getWindow().addFlags(512);
            ph((ConstraintLayout.LayoutParams) this.f52527a.f26582k.getLayoutParams());
            return;
        }
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.flags &= -1025;
        getWindow().setAttributes(attributes2);
        getWindow().clearFlags(512);
        ph((ConstraintLayout.LayoutParams) this.f52527a.f26582k.getLayoutParams());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            LiveMediaAPI.disableRelayTimer();
            this.f52529c.K();
        } else if (action == 1 || action == 3) {
            this.f52529c.L();
            LiveMediaAPI.enableRelayTimer();
        }
        return zDispatchTouchEvent;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity
    public boolean handleRingEvent(final String str, final NotificationEvent notificationEvent) {
        boolean z11 = !jh();
        this.mHandler.post(new Runnable() { // from class: aw.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f866a.lh(str, notificationEvent);
            }
        });
        return z11;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.cancel_doorbell) {
            finish();
        } else if (id2 == R.id.enter_pip && kh()) {
            ih();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        gh();
        hh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        DoorbellLiveFragment doorbellLiveFragment;
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("device_id_md5");
        String str = this.f52528b;
        boolean z11 = str == null || str.equals(stringExtra);
        if (!z11) {
            DoorbellLiveFragment doorbellLiveFragment2 = this.f52530d;
            if (doorbellLiveFragment2 != null) {
                doorbellLiveFragment2.qd();
            }
            DoorbellTalkFragment doorbellTalkFragment = this.f52531e;
            if (doorbellTalkFragment != null) {
                doorbellTalkFragment.qd();
            }
        }
        setIntent(intent);
        oh();
        if (z11 || (doorbellLiveFragment = this.f52530d) == null) {
            return;
        }
        doorbellLiveFragment.pd();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z11, Configuration configuration) {
        super.onPictureInPictureModeChanged(z11, configuration);
        this.f52529c.f59089i1.set(z11);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        qh(true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (jh()) {
            finish();
        }
    }
}
