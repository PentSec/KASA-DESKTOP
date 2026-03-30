package com.tplink.libwidgetui.singleshortcutwidget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.appwidget.scenes.single.SingleSceneWidgetProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libwidgetui.common.BaseActivityForWidget;
import com.tplink.libwidgetui.common.SimpleSectionedRecyclerViewAdapter;
import com.tplink.libwidgetui.singleshortcutwidget.SingleShortcutAppWidgetConfigureActivity;
import ed0.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import qb0.a;
import zc0.d;
import zc0.e;
import zc0.g;

/* JADX INFO: compiled from: SingleShortcutAppWidgetConfigureActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 <2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b:\u0010;J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\u0016\u0010\u0011\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u0016\u0010\u0013\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0002J\u0010\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0012\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u0010,R\u0016\u00109\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u0010,¨\u0006>"}, d2 = {"Lcom/tplink/libwidgetui/singleshortcutwidget/SingleShortcutAppWidgetConfigureActivity;", "Lcom/tplink/libwidgetui/common/BaseActivityForWidget;", "Lpf0/j;", "oh", "qh", "Landroid/view/View;", "root", "zh", "initView", "wh", "Lgd0/f;", "shortcutItem", "xh", "th", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "shortcuts", "ph", "items", "Ch", "", "noShortcut", "Bh", "", "resultCode", "yh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/libwidgetui/singleshortcutwidget/SingleShortcutSelectAdapter;", "d", "Lcom/tplink/libwidgetui/singleshortcutwidget/SingleShortcutSelectAdapter;", "mShortcutAdapter", "e", "Z", "mNoShortcut", "f", "I", "mAppWidgetId", "Landroid/view/ViewStub;", "g", "Landroid/view/ViewStub;", "viewStubSignIn", "i", "Landroid/view/View;", "llContent", "Landroid/widget/Button;", "k", "Landroid/widget/Button;", "btnDone", "Landroidx/recyclerview/widget/RecyclerView;", "o", "Landroidx/recyclerview/widget/RecyclerView;", "rvShortcuts", "p", "layoutEmpty", "q", "llShortcuts", "<init>", "()V", "s", "a", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SingleShortcutAppWidgetConfigureActivity extends BaseActivityForWidget {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private SingleShortcutSelectAdapter mShortcutAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mAppWidgetId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ViewStub viewStubSignIn;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private View llContent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Button btnDone;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private RecyclerView rvShortcuts;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private View layoutEmpty;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private View llShortcuts;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f71546r = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mNoShortcut = true;

    /* JADX INFO: renamed from: com.tplink.libwidgetui.singleshortcutwidget.SingleShortcutAppWidgetConfigureActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SingleShortcutAppWidgetConfigureActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/libwidgetui/singleshortcutwidget/SingleShortcutAppWidgetConfigureActivity$a;", "", "Landroid/content/Context;", "context", "", "appWidgetId", "Landroid/content/Intent;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Intent a(Context context, int appWidgetId) {
            j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) SingleShortcutAppWidgetConfigureActivity.class);
            intent.putExtra("appWidgetId", appWidgetId);
            intent.setAction("android.appwidget.action.APPWIDGET_CONFIGURE");
            intent.setFlags(268435456);
            intent.setData(Uri.parse(intent.toUri(1)));
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(View root, View view) {
        j.h(root, "$root");
        b.f(root.getContext());
    }

    private final void Bh(boolean z11) {
        View view = this.layoutEmpty;
        View view2 = null;
        if (view == null) {
            j.y("layoutEmpty");
            view = null;
        }
        view.setVisibility(z11 ^ true ? 4 : 0);
        View view3 = this.llShortcuts;
        if (view3 == null) {
            j.y("llShortcuts");
        } else {
            view2 = view3;
        }
        view2.setVisibility(z11 ? 4 : 0);
    }

    private final void Ch(List<? extends gd0.f> list) {
        SingleShortcutSelectAdapter singleShortcutSelectAdapter = this.mShortcutAdapter;
        if (singleShortcutSelectAdapter == null) {
            this.mShortcutAdapter = new SingleShortcutSelectAdapter(this, list);
            SimpleSectionedRecyclerViewAdapter.c[] cVarArr = {new SimpleSectionedRecyclerViewAdapter.c(0, getString(g.smart_shortcut))};
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = new SimpleSectionedRecyclerViewAdapter(this, e.widget_common_picker_header_item, d.header, this.mShortcutAdapter);
            simpleSectionedRecyclerViewAdapter.r(cVarArr);
            RecyclerView recyclerView = this.rvShortcuts;
            if (recyclerView == null) {
                j.y("rvShortcuts");
                recyclerView = null;
            }
            recyclerView.setAdapter(simpleSectionedRecyclerViewAdapter);
        } else if (singleShortcutSelectAdapter != null) {
            singleShortcutSelectAdapter.t(list);
        }
        SingleShortcutSelectAdapter singleShortcutSelectAdapter2 = this.mShortcutAdapter;
        if (singleShortcutSelectAdapter2 != null) {
            singleShortcutSelectAdapter2.s(0);
        }
    }

    private final void initView() {
        View view = this.llContent;
        Button button = null;
        if (view == null) {
            j.y("llContent");
            view = null;
        }
        view.setVisibility(0);
        setToolbarTitle(g.widgetui_select_a_shortcut);
        Bh(true);
        Button button2 = this.btnDone;
        if (button2 == null) {
            j.y("btnDone");
        } else {
            button = button2;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: jd0.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SingleShortcutAppWidgetConfigureActivity.sh(this.f79966a, view2);
            }
        });
    }

    private final void oh() {
        Bundle extras;
        Intent intent = getIntent();
        int i11 = 0;
        if (intent != null && (extras = intent.getExtras()) != null) {
            i11 = extras.getInt("appWidgetId", 0);
        }
        this.mAppWidgetId = i11;
    }

    private final void ph(List<? extends SmartInfo> list) {
        a.q("SingleShortcutConfigure", "handleShortcutsResult: Shortcuts Size: " + list.size());
        List<? extends SmartInfo> list2 = list;
        ArrayList arrayList = new ArrayList(s.s(list2, 10));
        for (SmartInfo smartInfo : list2) {
            arrayList.add(gd0.f.a(smartInfo.getId(), smartInfo.getName(), smartInfo.getAvatarUrl()));
        }
        boolean zIsEmpty = arrayList.isEmpty();
        this.mNoShortcut = zIsEmpty;
        Bh(zIsEmpty);
        Ch(arrayList);
    }

    private final void qh() {
        ViewStub viewStub = this.viewStubSignIn;
        ViewStub viewStub2 = null;
        if (viewStub == null) {
            j.y("viewStubSignIn");
            viewStub = null;
        }
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: jd0.b
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                SingleShortcutAppWidgetConfigureActivity.rh(this.f79965a, viewStub3, view);
            }
        });
        ViewStub viewStub3 = this.viewStubSignIn;
        if (viewStub3 == null) {
            j.y("viewStubSignIn");
        } else {
            viewStub2 = viewStub3;
        }
        viewStub2.inflate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(SingleShortcutAppWidgetConfigureActivity this$0, ViewStub viewStub, View inflated) {
        j.h(this$0, "this$0");
        j.g(inflated, "inflated");
        this$0.zh(inflated);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(SingleShortcutAppWidgetConfigureActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.wh();
    }

    private final void th() {
        jd0.a.d().observe(this, new Observer() { // from class: jd0.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SingleShortcutAppWidgetConfigureActivity.uh(this.f79967a, (List) obj);
            }
        });
        jd0.a.g().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(SingleShortcutAppWidgetConfigureActivity this$0, List list) {
        j.h(this$0, "this$0");
        if (list != null) {
            this$0.ph(list);
        }
    }

    public static final Intent vh(Context context, int i11) {
        return INSTANCE.a(context, i11);
    }

    private final void wh() {
        gd0.f fVarO;
        if (this.mNoShortcut) {
            finish();
            return;
        }
        SingleShortcutSelectAdapter singleShortcutSelectAdapter = this.mShortcutAdapter;
        if (singleShortcutSelectAdapter == null || (fVarO = singleShortcutSelectAdapter.o()) == null) {
            return;
        }
        xh(fVarO);
    }

    private final void xh(gd0.f fVar) {
        int i11 = this.mAppWidgetId;
        String strC = fVar.c();
        j.g(strC, "shortcutItem.shortcutId");
        jd0.a.o(this, i11, strC);
        SingleSceneWidgetProvider.D(this, this.mAppWidgetId);
        yh(-1);
        finish();
    }

    private final void yh(int i11) {
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", this.mAppWidgetId);
        setResult(i11, intent);
    }

    private final void zh(final View view) {
        View viewFindViewById = view.findViewById(d.widget_login_page_go_to_tapo);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: jd0.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SingleShortcutAppWidgetConfigureActivity.Ah(view, view2);
                }
            });
        }
    }

    @Override // com.tplink.libwidgetui.common.BaseActivityForWidget, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(m.i() ? e.kasa_activity_single_shortcut_appwidget_configure : e.activity_single_shortcut_appwidget_configure);
        View viewFindViewById = findViewById(d.view_stub_sign_in);
        j.g(viewFindViewById, "findViewById(R.id.view_stub_sign_in)");
        this.viewStubSignIn = (ViewStub) viewFindViewById;
        View viewFindViewById2 = findViewById(d.ll_content);
        j.g(viewFindViewById2, "findViewById(R.id.ll_content)");
        this.llContent = viewFindViewById2;
        View viewFindViewById3 = findViewById(d.btn_done);
        j.g(viewFindViewById3, "findViewById(R.id.btn_done)");
        this.btnDone = (Button) viewFindViewById3;
        View viewFindViewById4 = findViewById(d.rv_shortcuts);
        j.g(viewFindViewById4, "findViewById(R.id.rv_shortcuts)");
        this.rvShortcuts = (RecyclerView) viewFindViewById4;
        View viewFindViewById5 = findViewById(d.layout_empty);
        j.g(viewFindViewById5, "findViewById(R.id.layout_empty)");
        this.layoutEmpty = viewFindViewById5;
        View viewFindViewById6 = findViewById(d.ll_shortcuts);
        j.g(viewFindViewById6, "findViewById(R.id.ll_shortcuts)");
        this.llShortcuts = viewFindViewById6;
        if (j80.b.b()) {
            a.q("SingleShortcutConfigure", "InitView");
            initView();
            th();
        } else {
            a.q("SingleShortcutConfigure", "AppStateUtils.hasLoggedIn(): false");
            qh();
        }
        oh();
        if (this.mAppWidgetId != 0) {
            yh(0);
        } else {
            yh(0);
            finish();
        }
    }
}
