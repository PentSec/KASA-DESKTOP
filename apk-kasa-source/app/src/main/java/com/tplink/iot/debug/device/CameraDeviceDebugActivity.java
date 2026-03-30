package com.tplink.iot.debug.device;

import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityCameraDeviceDebugBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.LocationInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraDeviceDebugActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/debug/device/CameraDeviceDebugActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityCameraDeviceDebugBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "setDeviceLocationInfo", "", NotificationCompat.CATEGORY_MESSAGE, "toast", "", "getLayoutId", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/debug/device/CameraDeviceDebugViewModel;", "mViewModel$delegate", "Lpf0/f;", "getMViewModel", "()Lcom/tplink/iot/debug/device/CameraDeviceDebugViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraDeviceDebugActivity extends IoTMVVMBaseActivity<ActivityCameraDeviceDebugBinding> implements View.OnClickListener {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<CameraDeviceDebugViewModel>() { // from class: com.tplink.iot.debug.device.CameraDeviceDebugActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraDeviceDebugViewModel invoke() {
            CameraDeviceDebugActivity cameraDeviceDebugActivity = this.this$0;
            return (CameraDeviceDebugViewModel) ((AndroidViewModel) new ViewModelProvider(cameraDeviceDebugActivity, new CameraViewModelFactory(cameraDeviceDebugActivity, cameraDeviceDebugActivity.getMDeviceIdMD5())).get(CameraDeviceDebugViewModel.class));
        }
    });

    private final CameraDeviceDebugViewModel getMViewModel() {
        return (CameraDeviceDebugViewModel) this.mViewModel.getValue();
    }

    private final void setDeviceLocationInfo() {
        String string;
        String string2;
        Editable text = getMBinding().f26033c.getText();
        Integer numK = null;
        Integer numK2 = (text == null || (string2 = text.toString()) == null) ? null : kotlin.text.s.k(string2);
        Editable text2 = getMBinding().f26032b.getText();
        if (text2 != null && (string = text2.toString()) != null) {
            numK = kotlin.text.s.k(string);
        }
        if (numK2 == null || numK == null) {
            toast("经纬度输入有误！");
        } else {
            getMViewModel().setLocationInfo(new LocationInfo(numK2.intValue(), numK.intValue()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void toast(String str) {
        Toast.makeText(this, str, 0).show();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this._$_findViewCache;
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
        return R.layout.activity_camera_device_debug;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle("设备调试控制台");
        getMBinding().d(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_longitude_latitude) {
            setDeviceLocationInfo();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<p20.a<Integer>> requestEvent = getMViewModel().getRequestEvent();
        final yf0.l<p20.a<Integer>, pf0.j> lVar = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.debug.device.CameraDeviceDebugActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                RxJavaTransformersKt.t(CameraDeviceDebugActivity.this, aVar, null, null, 6, null);
            }
        };
        requestEvent.observe(this, new Observer() { // from class: com.tplink.iot.debug.device.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraDeviceDebugActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
    }
}
