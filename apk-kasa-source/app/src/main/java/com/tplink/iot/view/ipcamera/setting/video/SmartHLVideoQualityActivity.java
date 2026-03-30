package com.tplink.iot.view.ipcamera.setting.video;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.camera.VideoQualityAdapter;
import com.tplink.iot.databinding.ActivitySmartHlvideoQualityBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.setting.video.SmartHLVideoQualityActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.video.SmartHLVideoQualityViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import g80.i;
import h80.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import n40.a;

/* JADX INFO: compiled from: SmartHLVideoQualityActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/video/SmartHLVideoQualityActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySmartHlvideoQualityBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initData", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/viewmodel/ipcamera/setting/video/SmartHLVideoQualityViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/video/SmartHLVideoQualityViewModel;", "mViewModel", "Lcom/tplink/iot/adapter/camera/VideoQualityAdapter;", "b", "Lcom/tplink/iot/adapter/camera/VideoQualityAdapter;", "mVideoQualityAdapter", "Lcom/tplink/iot/adapter/camera/VideoQualityAdapter$a;", "c", "Lcom/tplink/iot/adapter/camera/VideoQualityAdapter$a;", "itemClickListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartHLVideoQualityActivity extends IoTMVVMBaseActivity<ActivitySmartHlvideoQualityBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SmartHLVideoQualityViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private VideoQualityAdapter mVideoQualityAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f54778d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final VideoQualityAdapter.a itemClickListener = new VideoQualityAdapter.a() { // from class: mw.c
        @Override // com.tplink.iot.adapter.camera.VideoQualityAdapter.a
        public final void a(ResolutionType resolutionType) {
            SmartHLVideoQualityActivity.ih(this.f83009a, resolutionType);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(SmartHLVideoQualityActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(SmartHLVideoQualityActivity this$0, ResolutionType resolutionType) {
        j.h(this$0, "this$0");
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel = null;
        if (resolutionType == ResolutionType.AUTO) {
            SmartHLVideoQualityViewModel smartHLVideoQualityViewModel2 = this$0.mViewModel;
            if (smartHLVideoQualityViewModel2 == null) {
                j.y("mViewModel");
                smartHLVideoQualityViewModel2 = null;
            }
            smartHLVideoQualityViewModel2.getIsSmartHqLqMode().set(true);
            a.d(this$0.getMDeviceIdMD5(), true);
            SmartHLVideoQualityViewModel smartHLVideoQualityViewModel3 = this$0.mViewModel;
            if (smartHLVideoQualityViewModel3 == null) {
                j.y("mViewModel");
                smartHLVideoQualityViewModel3 = null;
            }
            smartHLVideoQualityViewModel3.L(null);
            return;
        }
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel4 = this$0.mViewModel;
        if (smartHLVideoQualityViewModel4 == null) {
            j.y("mViewModel");
            smartHLVideoQualityViewModel4 = null;
        }
        smartHLVideoQualityViewModel4.getIsSmartHqLqMode().set(false);
        a.d(this$0.getMDeviceIdMD5(), false);
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel5 = this$0.mViewModel;
        if (smartHLVideoQualityViewModel5 == null) {
            j.y("mViewModel");
        } else {
            smartHLVideoQualityViewModel = smartHLVideoQualityViewModel5;
        }
        smartHLVideoQualityViewModel.L(resolutionType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(SmartHLVideoQualityActivity this$0, Boolean it) {
        j.h(this$0, "this$0");
        j.g(it, "it");
        if (it.booleanValue()) {
            TSnackbar.x(this$0, R.string.general_failed, 0).O();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f54778d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f54778d;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_smart_hlvideo_quality;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        ResolutionType selectResolutionType;
        super.initData();
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel = (SmartHLVideoQualityViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(SmartHLVideoQualityViewModel.class);
        this.mViewModel = smartHLVideoQualityViewModel;
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel2 = null;
        if (smartHLVideoQualityViewModel == null) {
            j.y("mViewModel");
            smartHLVideoQualityViewModel = null;
        }
        smartHLVideoQualityViewModel.B();
        VideoQualityAdapter videoQualityAdapter = new VideoQualityAdapter(this, this.itemClickListener);
        this.mVideoQualityAdapter = videoQualityAdapter;
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel3 = this.mViewModel;
        if (smartHLVideoQualityViewModel3 == null) {
            j.y("mViewModel");
            smartHLVideoQualityViewModel3 = null;
        }
        if (smartHLVideoQualityViewModel3.getIsSmartHqLqMode().get()) {
            selectResolutionType = ResolutionType.AUTO;
        } else {
            SmartHLVideoQualityViewModel smartHLVideoQualityViewModel4 = this.mViewModel;
            if (smartHLVideoQualityViewModel4 == null) {
                j.y("mViewModel");
            } else {
                smartHLVideoQualityViewModel2 = smartHLVideoQualityViewModel4;
            }
            selectResolutionType = smartHLVideoQualityViewModel2.getSelectResolutionType();
        }
        videoQualityAdapter.r(selectResolutionType);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setTitle(R.string.video_quality_title);
        RecyclerView recyclerView = getMBinding().f29770e;
        VideoQualityAdapter videoQualityAdapter = this.mVideoQualityAdapter;
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel = null;
        if (videoQualityAdapter == null) {
            j.y("mVideoQualityAdapter");
            videoQualityAdapter = null;
        }
        recyclerView.setAdapter(videoQualityAdapter);
        View viewFindViewById = findViewById(R.id.toolbar);
        j.g(viewFindViewById, "findViewById(R.id.toolbar)");
        ((Toolbar) viewFindViewById).setNavigationOnClickListener(new View.OnClickListener() { // from class: mw.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartHLVideoQualityActivity.hh(this.f83008a, view);
            }
        });
        ArrayList arrayList = new ArrayList();
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel2 = this.mViewModel;
        if (smartHLVideoQualityViewModel2 == null) {
            j.y("mViewModel");
            smartHLVideoQualityViewModel2 = null;
        }
        arrayList.addAll(smartHLVideoQualityViewModel2.v());
        arrayList.add(ResolutionType.AUTO);
        VideoQualityAdapter videoQualityAdapter2 = this.mVideoQualityAdapter;
        if (videoQualityAdapter2 == null) {
            j.y("mVideoQualityAdapter");
            videoQualityAdapter2 = null;
        }
        videoQualityAdapter2.s(arrayList);
        TextView textView = getMBinding().f29773i;
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel3 = this.mViewModel;
        if (smartHLVideoQualityViewModel3 == null) {
            j.y("mViewModel");
        } else {
            smartHLVideoQualityViewModel = smartHLVideoQualityViewModel3;
        }
        textView.setText(getString(smartHLVideoQualityViewModel.w()));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == R.id.hdr_switch) {
            z11 = true;
        }
        if (z11) {
            SmartHLVideoQualityViewModel smartHLVideoQualityViewModel = this.mViewModel;
            if (smartHLVideoQualityViewModel == null) {
                j.y("mViewModel");
                smartHLVideoQualityViewModel = null;
            }
            smartHLVideoQualityViewModel.H();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivitySmartHlvideoQualityBinding mBinding = getMBinding();
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel = this.mViewModel;
        if (smartHLVideoQualityViewModel == null) {
            j.y("mViewModel");
            smartHLVideoQualityViewModel = null;
        }
        mBinding.e(smartHLVideoQualityViewModel);
        mBinding.d(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        SmartHLVideoQualityViewModel smartHLVideoQualityViewModel = this.mViewModel;
        if (smartHLVideoQualityViewModel == null) {
            j.y("mViewModel");
            smartHLVideoQualityViewModel = null;
        }
        i.d(smartHLVideoQualityViewModel.u(), this, new b() { // from class: mw.a
            @Override // h80.b
            public final void a(Object obj) {
                SmartHLVideoQualityActivity.jh(this.f83007a, (Boolean) obj);
            }
        });
    }
}
