package com.tplink.iot.view.ipcamera.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.camera.FrameRateAdapter;
import com.tplink.iot.databinding.ActivityFrameRateSettingBinding;
import com.tplink.iot.view.ipcamera.setting.battery.BatteryPowerSaveSettingActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.FrameRateSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FrameRateSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\r\u001a\u00020\u0003H\u0014J\b\u0010\u000e\u001a\u00020\u0003H\u0014J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/FrameRateSettingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "sh", "rh", "qh", "th", "oh", "lh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", "onDestroy", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/databinding/ActivityFrameRateSettingBinding;", "a", "Lcom/tplink/iot/databinding/ActivityFrameRateSettingBinding;", "binding", "Lcom/tplink/iot/viewmodel/ipcamera/setting/FrameRateSettingViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/FrameRateSettingViewModel;", "viewModel", "Lcom/tplink/iot/adapter/camera/FrameRateAdapter;", "c", "Lcom/tplink/iot/adapter/camera/FrameRateAdapter;", "adapter", "", "d", "Ljava/lang/String;", "deviceIdMD5", "Lio/reactivex/disposables/a;", "e", "Lio/reactivex/disposables/a;", "compositeDisposable", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FrameRateSettingActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityFrameRateSettingBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private FrameRateSettingViewModel viewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FrameRateAdapter adapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f53389f = new LinkedHashMap();

    /* JADX INFO: compiled from: FrameRateSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/ipcamera/setting/FrameRateSettingActivity$a", "Lcom/tplink/iot/adapter/camera/FrameRateAdapter$a;", "", "position", "frameRate", "oldSelectPosition", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements FrameRateAdapter.a {
        a() {
        }

        @Override // com.tplink.iot.adapter.camera.FrameRateAdapter.a
        public void a(int i11, int i12, int i13) {
            if (i11 != i13) {
                FrameRateSettingViewModel frameRateSettingViewModel = FrameRateSettingActivity.this.viewModel;
                if (frameRateSettingViewModel == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    frameRateSettingViewModel = null;
                }
                frameRateSettingViewModel.B(i12, i11, i13);
            }
        }
    }

    private final void lh() {
        FrameRateSettingViewModel frameRateSettingViewModel = this.viewModel;
        FrameRateSettingViewModel frameRateSettingViewModel2 = null;
        if (frameRateSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            frameRateSettingViewModel = null;
        }
        MutableLiveData<Boolean> mutableLiveDataU = frameRateSettingViewModel.u();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.FrameRateSettingActivity$initObservable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                FrameRateSettingActivity frameRateSettingActivity = this.this$0;
                TSnackbar.y(frameRateSettingActivity, frameRateSettingActivity.getString(R.string.general_failed), 3000).O();
            }
        };
        mutableLiveDataU.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.c5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FrameRateSettingActivity.mh(lVar, obj);
            }
        });
        FrameRateSettingViewModel frameRateSettingViewModel3 = this.viewModel;
        if (frameRateSettingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            frameRateSettingViewModel2 = frameRateSettingViewModel3;
        }
        MediatorLiveData<Boolean> mediatorLiveDataW = frameRateSettingViewModel2.w();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.FrameRateSettingActivity$initObservable$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    this.this$0.sh();
                } else {
                    this.this$0.rh();
                }
            }
        };
        mediatorLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.d5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FrameRateSettingActivity.nh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void oh() {
        FrameRateSettingViewModel frameRateSettingViewModel = this.viewModel;
        if (frameRateSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            frameRateSettingViewModel = null;
        }
        MutableLiveData<Integer> mutableLiveDataV = frameRateSettingViewModel.v();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.FrameRateSettingActivity$initObserverEffectedByPowerSaveMode$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                FrameRateAdapter frameRateAdapter = this.this$0.adapter;
                FrameRateSettingViewModel frameRateSettingViewModel2 = null;
                if (frameRateAdapter == null) {
                    kotlin.jvm.internal.j.y("adapter");
                    frameRateAdapter = null;
                }
                kotlin.jvm.internal.j.g(it, "it");
                frameRateAdapter.s(it.intValue());
                FrameRateSettingViewModel frameRateSettingViewModel3 = this.this$0.viewModel;
                if (frameRateSettingViewModel3 == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                } else {
                    frameRateSettingViewModel2 = frameRateSettingViewModel3;
                }
                frameRateSettingViewModel2.F(it.intValue());
            }
        };
        mutableLiveDataV.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.e5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FrameRateSettingActivity.ph(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void qh() {
        setToolbarTitle(getString(R.string.setting_frame_rate_adjust));
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding = this.binding;
        FrameRateAdapter frameRateAdapter = null;
        if (activityFrameRateSettingBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityFrameRateSettingBinding = null;
        }
        activityFrameRateSettingBinding.f26900e.setLayoutManager(new LinearLayoutManager(this));
        FrameRateAdapter frameRateAdapter2 = new FrameRateAdapter();
        this.adapter = frameRateAdapter2;
        FrameRateSettingViewModel frameRateSettingViewModel = this.viewModel;
        if (frameRateSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            frameRateSettingViewModel = null;
        }
        ArrayList<Integer> arrayListT = frameRateSettingViewModel.t();
        FrameRateSettingViewModel frameRateSettingViewModel2 = this.viewModel;
        if (frameRateSettingViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            frameRateSettingViewModel2 = null;
        }
        frameRateAdapter2.q(arrayListT, frameRateSettingViewModel2.getSelectIndex());
        frameRateAdapter2.r(new a());
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding2 = this.binding;
        if (activityFrameRateSettingBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityFrameRateSettingBinding2 = null;
        }
        RecyclerView recyclerView = activityFrameRateSettingBinding2.f26900e;
        FrameRateAdapter frameRateAdapter3 = this.adapter;
        if (frameRateAdapter3 == null) {
            kotlin.jvm.internal.j.y("adapter");
        } else {
            frameRateAdapter = frameRateAdapter3;
        }
        recyclerView.setAdapter(frameRateAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh() {
        th();
        oh();
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding = this.binding;
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding2 = null;
        if (activityFrameRateSettingBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityFrameRateSettingBinding = null;
        }
        activityFrameRateSettingBinding.f26899d.setVisibility(8);
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding3 = this.binding;
        if (activityFrameRateSettingBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityFrameRateSettingBinding3 = null;
        }
        activityFrameRateSettingBinding3.f26896a.setVisibility(8);
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding4 = this.binding;
        if (activityFrameRateSettingBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityFrameRateSettingBinding2 = activityFrameRateSettingBinding4;
        }
        activityFrameRateSettingBinding2.f26900e.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh() {
        th();
        FrameRateAdapter frameRateAdapter = this.adapter;
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding = null;
        if (frameRateAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            frameRateAdapter = null;
        }
        frameRateAdapter.s(0);
        FrameRateSettingViewModel frameRateSettingViewModel = this.viewModel;
        if (frameRateSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            frameRateSettingViewModel = null;
        }
        frameRateSettingViewModel.F(0);
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding2 = this.binding;
        if (activityFrameRateSettingBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityFrameRateSettingBinding2 = null;
        }
        activityFrameRateSettingBinding2.f26899d.setVisibility(0);
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding3 = this.binding;
        if (activityFrameRateSettingBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityFrameRateSettingBinding3 = null;
        }
        activityFrameRateSettingBinding3.f26896a.setVisibility(0);
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding4 = this.binding;
        if (activityFrameRateSettingBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityFrameRateSettingBinding = activityFrameRateSettingBinding4;
        }
        activityFrameRateSettingBinding.f26900e.setAlpha(0.5f);
    }

    private final void th() {
        FrameRateSettingViewModel frameRateSettingViewModel = this.viewModel;
        if (frameRateSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            frameRateSettingViewModel = null;
        }
        frameRateSettingViewModel.v().removeObservers(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding = this.binding;
        if (activityFrameRateSettingBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityFrameRateSettingBinding = null;
        }
        int id2 = activityFrameRateSettingBinding.f26899d.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            Intent intent = new Intent(this, (Class<?>) BatteryPowerSaveSettingActivity.class);
            String str2 = this.deviceIdMD5;
            if (str2 == null) {
                kotlin.jvm.internal.j.y("deviceIdMD5");
            } else {
                str = str2;
            }
            intent.putExtra("device_id_md5", str);
            startActivity(intent);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_frame_rate_setting);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ivity_frame_rate_setting)");
        this.binding = (ActivityFrameRateSettingBinding) contentView;
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        String str = this.deviceIdMD5;
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        this.viewModel = (FrameRateSettingViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, str)).get(FrameRateSettingViewModel.class);
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding2 = this.binding;
        if (activityFrameRateSettingBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityFrameRateSettingBinding2 = null;
        }
        FrameRateSettingViewModel frameRateSettingViewModel = this.viewModel;
        if (frameRateSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            frameRateSettingViewModel = null;
        }
        activityFrameRateSettingBinding2.d(frameRateSettingViewModel);
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding3 = this.binding;
        if (activityFrameRateSettingBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityFrameRateSettingBinding3 = null;
        }
        activityFrameRateSettingBinding3.f26899d.setOnClickListener(this);
        ActivityFrameRateSettingBinding activityFrameRateSettingBinding4 = this.binding;
        if (activityFrameRateSettingBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityFrameRateSettingBinding = activityFrameRateSettingBinding4;
        }
        activityFrameRateSettingBinding.f26896a.setOnClickListener(this);
        this.compositeDisposable = new io.reactivex.disposables.a();
        qh();
        lh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.a aVar = this.compositeDisposable;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("compositeDisposable");
            aVar = null;
        }
        aVar.dispose();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        FrameRateSettingViewModel frameRateSettingViewModel = this.viewModel;
        if (frameRateSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            frameRateSettingViewModel = null;
        }
        if (frameRateSettingViewModel.z()) {
            sh();
        } else {
            rh();
        }
    }
}
