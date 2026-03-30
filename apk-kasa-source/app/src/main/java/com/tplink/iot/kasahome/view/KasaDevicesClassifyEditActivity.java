package com.tplink.iot.kasahome.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.reflect.a;
import com.tplink.iot.adapter.home.ItemTouchHelperCallback2;
import com.tplink.iot.kasahome.adapter.ClassifyAdapter;
import com.tplink.iot.kasahome.viewmodel.KasaDevicesClassifyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpnetwork.enumerate.EnumClassifyType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import uo.n;

/* JADX INFO: compiled from: KasaDevicesClassifyEditActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0014\u0010\u0012\u001a\u00020\u00032\n\u0010\u0011\u001a\u00060\u000fR\u00020\u0010H\u0016R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lcom/tplink/iot/kasahome/view/KasaDevicesClassifyEditActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/kasahome/adapter/ClassifyAdapter$b;", "Lpf0/j;", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/iot/kasahome/adapter/ClassifyAdapter$ItemViewHolder;", "Lcom/tplink/iot/kasahome/adapter/ClassifyAdapter;", "viewHolder", "J6", "a", "Lcom/tplink/iot/kasahome/adapter/ClassifyAdapter;", "mAdapter", "Landroidx/recyclerview/widget/ItemTouchHelper;", "b", "Landroidx/recyclerview/widget/ItemTouchHelper;", "mItemTouchHelper", "c", "Landroid/view/MenuItem;", "doneMenuItem", "Lcom/tplink/iot/kasahome/viewmodel/KasaDevicesClassifyViewModel;", "d", "Lcom/tplink/iot/kasahome/viewmodel/KasaDevicesClassifyViewModel;", "kasaDevicesClassifyViewModel", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaDevicesClassifyEditActivity extends BaseActivity implements ClassifyAdapter.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ClassifyAdapter mAdapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ItemTouchHelper mItemTouchHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private MenuItem doneMenuItem;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private KasaDevicesClassifyViewModel kasaDevicesClassifyViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f45741e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasahome.view.KasaDevicesClassifyEditActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaDevicesClassifyEditActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasahome/view/KasaDevicesClassifyEditActivity$a;", "", "Landroid/content/Context;", "context", "", "classifyTypesJson", "Lpf0/j;", "a", "ARG_CLASSIFY", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context context, String classifyTypesJson) {
            j.h(context, "context");
            j.h(classifyTypesJson, "classifyTypesJson");
            Intent intent = new Intent(context, (Class<?>) KasaDevicesClassifyEditActivity.class);
            intent.putExtra("arg_classify", classifyTypesJson);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaDevicesClassifyEditActivity.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/tplink/iot/kasahome/view/KasaDevicesClassifyEditActivity$b", "Lcom/google/gson/reflect/a;", "", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends a<List<? extends String>> {
        b() {
        }
    }

    public static final void eh(Context context, String str) {
        INSTANCE.a(context, str);
    }

    private final void initView() {
        setToolbarTitle(getString(R.string.edit_classify));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ClassifyAdapter classifyAdapter = new ClassifyAdapter(this);
        this.mAdapter = classifyAdapter;
        classifyAdapter.u(this);
        ClassifyAdapter classifyAdapter2 = this.mAdapter;
        ClassifyAdapter classifyAdapter3 = null;
        if (classifyAdapter2 == null) {
            j.y("mAdapter");
            classifyAdapter2 = null;
        }
        recyclerView.setAdapter(classifyAdapter2);
        ClassifyAdapter classifyAdapter4 = this.mAdapter;
        if (classifyAdapter4 == null) {
            j.y("mAdapter");
        } else {
            classifyAdapter3 = classifyAdapter4;
        }
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelperCallback2(classifyAdapter3));
        this.mItemTouchHelper = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    @Override // com.tplink.iot.kasahome.adapter.ClassifyAdapter.b
    public void J6(ClassifyAdapter.ItemViewHolder viewHolder) {
        j.h(viewHolder, "viewHolder");
        ItemTouchHelper itemTouchHelper = this.mItemTouchHelper;
        if (itemTouchHelper == null) {
            j.y("mItemTouchHelper");
            itemTouchHelper = null;
        }
        itemTouchHelper.startDrag(viewHolder);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_devices_classify);
        this.kasaDevicesClassifyViewModel = (KasaDevicesClassifyViewModel) new ViewModelProvider(this).get(KasaDevicesClassifyViewModel.class);
        initView();
        Intent intent = getIntent();
        if (intent != null) {
            List list = (List) xc0.b.b(intent.getStringExtra("arg_classify"), new b().getType());
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(EnumClassifyType.fromType((String) it.next()));
            }
            ClassifyAdapter classifyAdapter = this.mAdapter;
            if (classifyAdapter == null) {
                j.y("mAdapter");
                classifyAdapter = null;
            }
            classifyAdapter.t(arrayList);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        j.h(menu, "menu");
        getMenuInflater().inflate(R.menu.menu_done, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.action_done);
        j.g(menuItemFindItem, "menu.findItem(R.id.action_done)");
        this.doneMenuItem = menuItemFindItem;
        if (menuItemFindItem == null) {
            j.y("doneMenuItem");
            menuItemFindItem = null;
        }
        menuItemFindItem.setTitle(getString(R.string.common_save));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        j.h(item, "item");
        if (item.getItemId() == R.id.action_done) {
            KasaDevicesClassifyViewModel kasaDevicesClassifyViewModel = this.kasaDevicesClassifyViewModel;
            ClassifyAdapter classifyAdapter = null;
            if (kasaDevicesClassifyViewModel == null) {
                j.y("kasaDevicesClassifyViewModel");
                kasaDevicesClassifyViewModel = null;
            }
            ClassifyAdapter classifyAdapter2 = this.mAdapter;
            if (classifyAdapter2 == null) {
                j.y("mAdapter");
            } else {
                classifyAdapter = classifyAdapter2;
            }
            List<EnumClassifyType> listP = classifyAdapter.p();
            j.g(listP, "mAdapter.typeList");
            kasaDevicesClassifyViewModel.s(listP);
            n.n();
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}
