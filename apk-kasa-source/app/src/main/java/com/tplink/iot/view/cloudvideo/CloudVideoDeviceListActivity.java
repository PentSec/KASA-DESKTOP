package com.tplink.iot.view.cloudvideo;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.base.BaseAdapter;
import com.tplink.iot.cloud.bean.cloudvideo.common.CloudVideoDevice;
import com.tplink.iot.view.cloudvideo.CloudVideoDeviceListActivity;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoDeviceListViewModel;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.enumerate.EnumDeviceStatus;
import com.tplink.libcloud.enumerate.EnumUserRole;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CloudVideoDeviceListActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b*\u0010+J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\r\u001a\u00020\u0003H\u0014J\u001e\u0010\u0013\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\"\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u001dj\b\u0012\u0004\u0012\u00020\u0007`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/tplink/iot/view/cloudvideo/CloudVideoDeviceListActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/base/BaseAdapter$b;", "Lpf0/j;", "ih", "initView", "initData", "Lcom/tplink/iot/cloud/bean/cloudvideo/common/CloudVideoDevice;", "cloudVideoDevice", "hh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onDestroy", ExifInterface.GPS_DIRECTION_TRUE, "", "position", "Landroid/view/View;", "v", "r8", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/iot/base/BaseAdapter;", "a", "Lcom/tplink/iot/base/BaseAdapter;", "deviceListAdapter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "deviceList", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoDeviceListViewModel;", "c", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoDeviceListViewModel;", "cloudVideoDeviceListViewModel", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "d", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "cloudVideoViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudVideoDeviceListActivity extends BaseActivity implements BaseAdapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private BaseAdapter<CloudVideoDevice> deviceListAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CloudVideoDeviceListViewModel cloudVideoDeviceListViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private CloudVideoViewModel cloudVideoViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f49558e = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<CloudVideoDevice> deviceList = new ArrayList<>();

    private final void hh(CloudVideoDevice cloudVideoDevice) {
        if (!j.c(cloudVideoDevice.getDeviceType(), EnumDeviceType.TAPO_CAMERA.getDeviceType())) {
            b10.a.a(this, cloudVideoDevice.getDeviceId(), cloudVideoDevice.getDeviceModel(), cloudVideoDevice.getDeviceName());
            return;
        }
        TCDeviceBean tCDeviceBean = new TCDeviceBean();
        tCDeviceBean.setDeviceId(cloudVideoDevice.getDeviceId());
        tCDeviceBean.setDeviceType(cloudVideoDevice.getDeviceType());
        tCDeviceBean.setOemId(cloudVideoDevice.getOemId());
        tCDeviceBean.setDeviceHwVer(cloudVideoDevice.getHwVer());
        tCDeviceBean.setHwId(cloudVideoDevice.getHwId());
        tCDeviceBean.setStatus(cloudVideoDevice.getStatus() == 0 ? EnumDeviceStatus.STATUS_OFFLINE : EnumDeviceStatus.STATUS_ONLINE);
        tCDeviceBean.setAlias(cloudVideoDevice.getAlias());
        tCDeviceBean.setDeviceMac(cloudVideoDevice.getDeviceMac());
        tCDeviceBean.setDeviceModel(cloudVideoDevice.getDeviceModel());
        tCDeviceBean.setFwVer(String.valueOf(cloudVideoDevice.getFwVerNum()));
        tCDeviceBean.setAppServerUrl(cloudVideoDevice.getAppServerUrl());
        tCDeviceBean.setDeviceName(cloudVideoDevice.getDeviceName());
        tCDeviceBean.setRole(cloudVideoDevice.getRole() == 0 ? EnumUserRole.ROLE_OWNER : EnumUserRole.ROLE_USER);
        tCDeviceBean.setSameRegion(cloudVideoDevice.getSameRegion());
        ALCameraDevice aLCameraDevice = new ALCameraDevice();
        aLCameraDevice.setCloudIoTDevice(tCDeviceBean);
        Intent intent = new Intent(this, (Class<?>) CloudVideoListActivity.class);
        intent.putExtra("cloud_video_device_id", aLCameraDevice.getDeviceId());
        intent.putExtra("cloud_video_open_from_me", true);
        intent.putExtra("cloud_video_device", aLCameraDevice);
        startActivity(intent);
    }

    private final void ih() {
        CloudVideoDeviceListViewModel cloudVideoDeviceListViewModel = this.cloudVideoDeviceListViewModel;
        CloudVideoDeviceListViewModel cloudVideoDeviceListViewModel2 = null;
        if (cloudVideoDeviceListViewModel == null) {
            j.y("cloudVideoDeviceListViewModel");
            cloudVideoDeviceListViewModel = null;
        }
        cloudVideoDeviceListViewModel.F().observe(this, new Observer() { // from class: yu.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudVideoDeviceListActivity.jh(this.f93467a, (Boolean) obj);
            }
        });
        CloudVideoDeviceListViewModel cloudVideoDeviceListViewModel3 = this.cloudVideoDeviceListViewModel;
        if (cloudVideoDeviceListViewModel3 == null) {
            j.y("cloudVideoDeviceListViewModel");
        } else {
            cloudVideoDeviceListViewModel2 = cloudVideoDeviceListViewModel3;
        }
        cloudVideoDeviceListViewModel2.y().observe(this, new Observer() { // from class: yu.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudVideoDeviceListActivity.kh(this.f93468a, (List) obj);
            }
        });
    }

    private final void initData() {
        CloudVideoDeviceListViewModel cloudVideoDeviceListViewModel = this.cloudVideoDeviceListViewModel;
        if (cloudVideoDeviceListViewModel == null) {
            j.y("cloudVideoDeviceListViewModel");
            cloudVideoDeviceListViewModel = null;
        }
        cloudVideoDeviceListViewModel.z();
        this.deviceListAdapter = new BaseAdapter<CloudVideoDevice>(this.deviceList) { // from class: com.tplink.iot.view.cloudvideo.CloudVideoDeviceListActivity.initData.1
            @Override // com.tplink.iot.base.BaseAdapter
            public int o(int viewType) {
                return R.layout.layout_device_list_item;
            }

            @Override // com.tplink.iot.base.BaseAdapter
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public void m(BaseAdapter.VH holder, CloudVideoDevice data, int i11) {
                j.h(holder, "holder");
                j.h(data, "data");
                ((ImageView) holder.m(R.id.img_icon, null)).setBackgroundResource(q.c(null, data.getDeviceModel(), data.getDeviceType()));
                ((TextView) holder.m(R.id.tv_name, null)).setText(TextUtils.isEmpty(data.getAlias()) ? data.getDeviceModel() : data.getAlias());
                ((TextView) holder.m(R.id.tv_location, null)).setText(q.b(data.getDeviceMac()));
                holder.m(R.id.device_list_item, CloudVideoDeviceListActivity.this);
            }
        };
    }

    private final void initView() {
        int i11 = oo.a.rv_device_list;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(i11);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        BaseAdapter<CloudVideoDevice> baseAdapter = this.deviceListAdapter;
        BaseAdapter<CloudVideoDevice> baseAdapter2 = null;
        if (baseAdapter == null) {
            j.y("deviceListAdapter");
            baseAdapter = null;
        }
        recyclerView.setAdapter(baseAdapter);
        CloudVideoViewModel cloudVideoViewModel = this.cloudVideoViewModel;
        List<CloudVideoDevice> listS0 = cloudVideoViewModel != null ? cloudVideoViewModel.S0() : null;
        BaseAdapter<CloudVideoDevice> baseAdapter3 = this.deviceListAdapter;
        if (baseAdapter3 == null) {
            j.y("deviceListAdapter");
        } else {
            baseAdapter2 = baseAdapter3;
        }
        baseAdapter2.t(listS0);
        if (listS0 != null) {
            if (!listS0.isEmpty()) {
                ((TextView) _$_findCachedViewById(oo.a.iv_empty)).setVisibility(8);
                ((RecyclerView) _$_findCachedViewById(i11)).setVisibility(0);
            } else {
                ((TextView) _$_findCachedViewById(oo.a.iv_empty)).setVisibility(0);
            }
        }
        ((TextView) _$_findCachedViewById(oo.a.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: yu.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CloudVideoDeviceListActivity.lh(this.f93466a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(CloudVideoDeviceListActivity this$0, Boolean it) {
        j.h(this$0, "this$0");
        j.g(it, "it");
        if (it.booleanValue()) {
            ((TextView) this$0._$_findCachedViewById(oo.a.iv_empty)).setVisibility(0);
            ((RecyclerView) this$0._$_findCachedViewById(oo.a.rv_device_list)).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(CloudVideoDeviceListActivity this$0, List it) {
        j.h(this$0, "this$0");
        j.g(it, "it");
        if (!it.isEmpty()) {
            ((TextView) this$0._$_findCachedViewById(oo.a.iv_empty)).setVisibility(8);
            ((RecyclerView) this$0._$_findCachedViewById(oo.a.rv_device_list)).setVisibility(0);
        } else {
            ((TextView) this$0._$_findCachedViewById(oo.a.iv_empty)).setVisibility(0);
        }
        CloudVideoViewModel cloudVideoViewModel = this$0.cloudVideoViewModel;
        if (cloudVideoViewModel != null) {
            cloudVideoViewModel.A2(it);
        }
        BaseAdapter<CloudVideoDevice> baseAdapter = this$0.deviceListAdapter;
        if (baseAdapter == null) {
            j.y("deviceListAdapter");
            baseAdapter = null;
        }
        baseAdapter.t(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(CloudVideoDeviceListActivity this$0, View view) {
        j.h(this$0, "this$0");
        BillingActivity.fh(this$0, v.j());
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f49558e;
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

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345 && i12 == -1) {
            CloudVideoDeviceListViewModel cloudVideoDeviceListViewModel = this.cloudVideoDeviceListViewModel;
            if (cloudVideoDeviceListViewModel == null) {
                j.y("cloudVideoDeviceListViewModel");
                cloudVideoDeviceListViewModel = null;
            }
            cloudVideoDeviceListViewModel.I();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_device_list);
        setToolbarTitle(getString(R.string.cloud_videos));
        this.cloudVideoDeviceListViewModel = (CloudVideoDeviceListViewModel) ViewModelProviders.of(this).get(CloudVideoDeviceListViewModel.class);
        this.cloudVideoViewModel = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        ih();
        initData();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tplink.iot.base.BaseAdapter.b
    public <T> void r8(int i11, View v11) {
        j.h(v11, "v");
        BaseAdapter<CloudVideoDevice> baseAdapter = this.deviceListAdapter;
        if (baseAdapter == null) {
            j.y("deviceListAdapter");
            baseAdapter = null;
        }
        CloudVideoDevice item = baseAdapter.getItem(i11);
        j.g(item, "deviceListAdapter.getItem(position)");
        hh(item);
    }
}
