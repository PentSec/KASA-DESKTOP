package com.tplink.iot.view.ipcamera.setting.video;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.camera.VideoQualityAdapter;
import com.tplink.iot.databinding.ActivityVideoQualityBinding;
import com.tplink.iot.view.ipcamera.setting.video.VideoQualityActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import g80.i;
import h80.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: VideoQualityActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\n\u001a\u00020\u0003H\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/video/VideoQualityActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "initView", "kh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onDestroy", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/databinding/ActivityVideoQualityBinding;", "a", "Lcom/tplink/iot/databinding/ActivityVideoQualityBinding;", "mBinding", "Lcom/tplink/iot/viewmodel/ipcamera/setting/video/VideoQualityViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/video/VideoQualityViewModel;", "mViewModel", "", "c", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/adapter/camera/VideoQualityAdapter;", "d", "Lcom/tplink/iot/adapter/camera/VideoQualityAdapter;", "mVideoQualityAdapter", "Lcom/tplink/iot/adapter/camera/VideoQualityAdapter$a;", "e", "Lcom/tplink/iot/adapter/camera/VideoQualityAdapter$a;", "itemClickListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VideoQualityActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityVideoQualityBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private VideoQualityViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private VideoQualityAdapter mVideoQualityAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f54784f = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final VideoQualityAdapter.a itemClickListener = new VideoQualityAdapter.a() { // from class: mw.d
        @Override // com.tplink.iot.adapter.camera.VideoQualityAdapter.a
        public final void a(ResolutionType resolutionType) {
            VideoQualityActivity.ph(this.f83010a, resolutionType);
        }
    };

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        String str = this.mDeviceIdMD5;
        if (str == null) {
            j.y("mDeviceIdMD5");
            str = null;
        }
        this.mViewModel = (VideoQualityViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(VideoQualityViewModel.class);
        this.mVideoQualityAdapter = new VideoQualityAdapter(this, this.itemClickListener);
    }

    private final void initView() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_video_quality);
        j.g(contentView, "setContentView(this, R.l…t.activity_video_quality)");
        ActivityVideoQualityBinding activityVideoQualityBinding = (ActivityVideoQualityBinding) contentView;
        this.mBinding = activityVideoQualityBinding;
        VideoQualityAdapter videoQualityAdapter = null;
        if (activityVideoQualityBinding == null) {
            j.y("mBinding");
            activityVideoQualityBinding = null;
        }
        activityVideoQualityBinding.setLifecycleOwner(this);
        ActivityVideoQualityBinding activityVideoQualityBinding2 = this.mBinding;
        if (activityVideoQualityBinding2 == null) {
            j.y("mBinding");
            activityVideoQualityBinding2 = null;
        }
        VideoQualityViewModel videoQualityViewModel = this.mViewModel;
        if (videoQualityViewModel == null) {
            j.y("mViewModel");
            videoQualityViewModel = null;
        }
        activityVideoQualityBinding2.e(videoQualityViewModel);
        ActivityVideoQualityBinding activityVideoQualityBinding3 = this.mBinding;
        if (activityVideoQualityBinding3 == null) {
            j.y("mBinding");
            activityVideoQualityBinding3 = null;
        }
        activityVideoQualityBinding3.d(this);
        ActivityVideoQualityBinding activityVideoQualityBinding4 = this.mBinding;
        if (activityVideoQualityBinding4 == null) {
            j.y("mBinding");
            activityVideoQualityBinding4 = null;
        }
        RecyclerView recyclerView = activityVideoQualityBinding4.f30558d;
        VideoQualityAdapter videoQualityAdapter2 = this.mVideoQualityAdapter;
        if (videoQualityAdapter2 == null) {
            j.y("mVideoQualityAdapter");
        } else {
            videoQualityAdapter = videoQualityAdapter2;
        }
        recyclerView.setAdapter(videoQualityAdapter);
        setTitle(R.string.video_quality_title);
        View viewFindViewById = findViewById(R.id.toolbar);
        j.g(viewFindViewById, "findViewById(R.id.toolbar)");
        ((Toolbar) viewFindViewById).setNavigationOnClickListener(new View.OnClickListener() { // from class: mw.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoQualityActivity.oh(this.f83014a, view);
            }
        });
    }

    private final void kh() {
        VideoQualityViewModel videoQualityViewModel = this.mViewModel;
        VideoQualityViewModel videoQualityViewModel2 = null;
        if (videoQualityViewModel == null) {
            j.y("mViewModel");
            videoQualityViewModel = null;
        }
        i.d(videoQualityViewModel.G(), this, new b() { // from class: mw.e
            @Override // h80.b
            public final void a(Object obj) {
                VideoQualityActivity.lh(this.f83011a, (Boolean) obj);
            }
        });
        VideoQualityViewModel videoQualityViewModel3 = this.mViewModel;
        if (videoQualityViewModel3 == null) {
            j.y("mViewModel");
            videoQualityViewModel3 = null;
        }
        videoQualityViewModel3.E().observe(this, new Observer() { // from class: mw.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VideoQualityActivity.mh(this.f83012a, (ResolutionType) obj);
            }
        });
        VideoQualityViewModel videoQualityViewModel4 = this.mViewModel;
        if (videoQualityViewModel4 == null) {
            j.y("mViewModel");
            videoQualityViewModel4 = null;
        }
        videoQualityViewModel4.F().observe(this, new Observer() { // from class: mw.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VideoQualityActivity.nh(this.f83013a, (List) obj);
            }
        });
        VideoQualityViewModel videoQualityViewModel5 = this.mViewModel;
        if (videoQualityViewModel5 == null) {
            j.y("mViewModel");
        } else {
            videoQualityViewModel2 = videoQualityViewModel5;
        }
        videoQualityViewModel2.getVideoHdrSwitch().addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() { // from class: com.tplink.iot.view.ipcamera.setting.video.VideoQualityActivity$initSubscriber$4
            @Override // androidx.databinding.Observable.OnPropertyChangedCallback
            public void onPropertyChanged(Observable observable, int i11) {
                VideoQualityViewModel videoQualityViewModel6 = this.f54785a.mViewModel;
                if (videoQualityViewModel6 == null) {
                    j.y("mViewModel");
                    videoQualityViewModel6 = null;
                }
                videoQualityViewModel6.Y();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(VideoQualityActivity this$0, Boolean it) {
        j.h(this$0, "this$0");
        j.g(it, "it");
        if (it.booleanValue()) {
            this$0.finish();
        } else if (g0.g(this$0)) {
            TSnackbar.x(this$0, R.string.general_failed, 0).O();
        } else {
            TSnackbar.x(this$0, R.string.no_internet_connection_tip, 0).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(VideoQualityActivity this$0, ResolutionType it) {
        j.h(this$0, "this$0");
        VideoQualityAdapter videoQualityAdapter = this$0.mVideoQualityAdapter;
        VideoQualityViewModel videoQualityViewModel = null;
        if (videoQualityAdapter == null) {
            j.y("mVideoQualityAdapter");
            videoQualityAdapter = null;
        }
        videoQualityAdapter.r(it);
        VideoQualityViewModel videoQualityViewModel2 = this$0.mViewModel;
        if (videoQualityViewModel2 == null) {
            j.y("mViewModel");
        } else {
            videoQualityViewModel = videoQualityViewModel2;
        }
        j.g(it, "it");
        videoQualityViewModel.X(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(VideoQualityActivity this$0, List list) {
        j.h(this$0, "this$0");
        VideoQualityAdapter videoQualityAdapter = this$0.mVideoQualityAdapter;
        if (videoQualityAdapter == null) {
            j.y("mVideoQualityAdapter");
            videoQualityAdapter = null;
        }
        videoQualityAdapter.s(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(VideoQualityActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(VideoQualityActivity this$0, ResolutionType resolutionType) {
        j.h(this$0, "this$0");
        VideoQualityViewModel videoQualityViewModel = this$0.mViewModel;
        VideoQualityAdapter videoQualityAdapter = null;
        if (videoQualityViewModel == null) {
            j.y("mViewModel");
            videoQualityViewModel = null;
        }
        j.g(resolutionType, "resolutionType");
        videoQualityViewModel.X(resolutionType);
        VideoQualityViewModel videoQualityViewModel2 = this$0.mViewModel;
        if (videoQualityViewModel2 == null) {
            j.y("mViewModel");
            videoQualityViewModel2 = null;
        }
        VideoQualityAdapter videoQualityAdapter2 = this$0.mVideoQualityAdapter;
        if (videoQualityAdapter2 == null) {
            j.y("mVideoQualityAdapter");
        } else {
            videoQualityAdapter = videoQualityAdapter2;
        }
        videoQualityViewModel2.R(videoQualityAdapter.q());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        kh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
