package com.tplink.iot.view.ipcamera.preview;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraPreviewSortActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR$\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u00060"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewSortActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initData", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tpCameraClientManager", "Lzb0/a;", "b", "Lzb0/a;", "sp", "Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter;", "c", "Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter;", "adapter", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "nameList", "e", "locationList", "f", "deviceIdMD5List", "Lgp/f;", "g", "Lgp/f;", "sortListener", "Landroidx/recyclerview/widget/ItemTouchHelper;", "i", "Landroidx/recyclerview/widget/ItemTouchHelper;", "touchHelper", "<init>", "()V", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPreviewSortActivity extends BaseActivity {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f52850p = "CameraSort";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f52851q = "Order";

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TPIoTClientManager tpCameraClientManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private zb0.a sp;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private DataBindingListAdapter adapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ItemTouchHelper touchHelper;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f52860k = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> nameList = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> locationList = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> deviceIdMD5List = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final gp.f sortListener = new gp.f() { // from class: com.tplink.iot.view.ipcamera.preview.f0
        @Override // gp.f
        public final boolean a(View view, MotionEvent motionEvent, RecyclerView.ViewHolder viewHolder) {
            return CameraPreviewSortActivity.lh(this.f52918a, view, motionEvent, viewHolder);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.CameraPreviewSortActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraPreviewSortActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewSortActivity$a;", "", "", "CAMERA_ORDER_FILE", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "CAMERA_ORDER_KEY", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return CameraPreviewSortActivity.f52850p;
        }

        public final String b() {
            return CameraPreviewSortActivity.f52851q;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f52862a;

        public b(ArrayList arrayList) {
            this.f52862a = arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            int iIndexOf = this.f52862a.indexOf(((ALCameraDevice) t11).getDeviceIdMD5());
            if (iIndexOf == -1) {
                iIndexOf = this.f52862a.size();
            }
            Integer numValueOf = Integer.valueOf(iIndexOf);
            int iIndexOf2 = this.f52862a.indexOf(((ALCameraDevice) t12).getDeviceIdMD5());
            if (iIndexOf2 == -1) {
                iIndexOf2 = this.f52862a.size();
            }
            return rf0.b.a(numValueOf, Integer.valueOf(iIndexOf2));
        }
    }

    public CameraPreviewSortActivity() {
        s7.a aVarA = s7.b.a(u10.a.g(), TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA, "create(accountContext, T…lientManager::class.java)");
        this.tpCameraClientManager = (TPIoTClientManager) aVarA;
        this.touchHelper = new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: com.tplink.iot.view.ipcamera.preview.CameraPreviewSortActivity.1
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                kotlin.jvm.internal.j.h(recyclerView, "recyclerView");
                kotlin.jvm.internal.j.h(viewHolder, "viewHolder");
                return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                kotlin.jvm.internal.j.h(recyclerView, "recyclerView");
                kotlin.jvm.internal.j.h(viewHolder, "viewHolder");
                kotlin.jvm.internal.j.h(target, "target");
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                ArrayList[] arrayListArr = {CameraPreviewSortActivity.this.nameList, CameraPreviewSortActivity.this.locationList, CameraPreviewSortActivity.this.deviceIdMD5List};
                for (int i11 = 0; i11 < 3; i11++) {
                    ArrayList arrayList = arrayListArr[i11];
                    Object obj = arrayList.get(adapterPosition);
                    kotlin.jvm.internal.j.g(obj, "array[fromPosition]");
                    arrayList.remove(adapterPosition);
                    arrayList.add(adapterPosition2, (String) obj);
                }
                DataBindingListAdapter dataBindingListAdapter = CameraPreviewSortActivity.this.adapter;
                if (dataBindingListAdapter == null) {
                    kotlin.jvm.internal.j.y("adapter");
                    dataBindingListAdapter = null;
                }
                dataBindingListAdapter.s();
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSwiped(RecyclerView.ViewHolder viewHolder, int i11) {
                kotlin.jvm.internal.j.h(viewHolder, "viewHolder");
            }
        });
    }

    private final void initData() {
        ArrayList arrayList;
        zb0.a aVar = new zb0.a(this, f52850p);
        this.sp = aVar;
        String string = aVar.f(f52851q, "");
        kotlin.jvm.internal.j.g(string, "string");
        if ((string.length() == 0) || (arrayList = (ArrayList) JsonUtils.b(string, ArrayList.class)) == null) {
            arrayList = new ArrayList();
        }
        List<ALCameraDevice> value = this.tpCameraClientManager.a1().getValue();
        if (value != null) {
            if (value.size() > 1) {
                kotlin.collections.v.w(value, new b(arrayList));
            }
            for (ALCameraDevice aLCameraDevice : value) {
                this.deviceIdMD5List.add(aLCameraDevice.getDeviceIdMD5());
                this.nameList.add(aLCameraDevice.getDeviceAlias());
                ArrayList<String> arrayList2 = this.locationList;
                CameraAvatarInfo cameraAvatarInfo = aLCameraDevice.getCameraAvatarInfo();
                String avatarName = cameraAvatarInfo != null ? cameraAvatarInfo.getAvatarName() : null;
                if (avatarName == null) {
                    avatarName = "";
                } else {
                    kotlin.jvm.internal.j.g(avatarName, "cameraDevice.cameraAvatarInfo?.avatarName ?: \"\"");
                }
                arrayList2.add(avatarName);
            }
        }
        this.adapter = new DataBindingListAdapter(R.layout.item_camera_preview_sort, new int[]{gp.a.f76739b, gp.a.f76741d, gp.a.f76742e, gp.a.f76744g}, new int[]{gp.a.f76739b}, this.deviceIdMD5List, this.nameList, this.locationList, this.sortListener);
    }

    private final void initView() {
        setContentView(R.layout.activity_camera_preview_sort);
        setNavigationIcon(R.mipmap.close);
        int i11 = oo.a.recyclerView;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(i11);
        DataBindingListAdapter dataBindingListAdapter = this.adapter;
        if (dataBindingListAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            dataBindingListAdapter = null;
        }
        recyclerView.setAdapter(dataBindingListAdapter);
        this.touchHelper.attachToRecyclerView((RecyclerView) _$_findCachedViewById(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lh(CameraPreviewSortActivity this$0, View view, MotionEvent motionEvent, RecyclerView.ViewHolder viewHolder) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (motionEvent.getAction() != 0) {
            return false;
        }
        this$0.touchHelper.startDrag(viewHolder);
        return false;
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f52860k;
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

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.common_done, menu);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_done) {
            String strH = JsonUtils.h(this.deviceIdMD5List);
            zb0.a aVar = this.sp;
            if (aVar == null) {
                kotlin.jvm.internal.j.y("sp");
                aVar = null;
            }
            String str = f52851q;
            aVar.k(str, strH);
            setResult(-1, new Intent().putExtra(str, this.deviceIdMD5List));
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}
