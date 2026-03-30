package com.tplink.iot.kasalogin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.accountmanagement.accountsetting.AccountSettingAdapter;
import com.tplink.hellotp.features.accountmanagement.accountsetting.AccountSettingCountry;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.hellotp.util.SpeedyLinearLayoutManager;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.login.CloudRegionCode;
import en.a;
import in.myinnos.alphabetsindexfastscrollrecycler.IndexFastScrollRecyclerView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaSelectLocationActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b6\u00107J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u001e\u0010\u000b\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J$\u0010\u0014\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaSelectLocationActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Len/a$d;", "Lpf0/j;", "initView", "loadData", "", "Lcom/tplink/hellotp/features/accountmanagement/accountsetting/AccountSettingCountry;", "accountSettings", "", "scrollToPosition", "Ef", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "position", "Landroid/view/View;", "v", "W9", "onBackPressed", "Le9/c;", "a", "Le9/c;", "accountSettingPersistence", "Lin/myinnos/alphabetsindexfastscrollrecycler/IndexFastScrollRecyclerView;", "b", "Lin/myinnos/alphabetsindexfastscrollrecycler/IndexFastScrollRecyclerView;", "settingListView", "Lcom/tplink/hellotp/features/accountmanagement/accountsetting/AccountSettingAdapter;", "c", "Lcom/tplink/hellotp/features/accountmanagement/accountsetting/AccountSettingAdapter;", "adapter", "Lcom/tplink/hellotp/features/onboarding/template/ButtonWithProgress;", "d", "Lcom/tplink/hellotp/features/onboarding/template/ButtonWithProgress;", "btnSave", "Lcom/tplink/hellotp/util/SpeedyLinearLayoutManager;", "e", "Lcom/tplink/hellotp/util/SpeedyLinearLayoutManager;", "linearLayoutManager", "Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "f", "Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "getTitleBarView", "()Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "setTitleBarView", "(Lcom/tplink/hellotp/ui/titlebar/TitleBarView;)V", "titleBarView", "Landroid/view/View$OnClickListener;", "g", "Landroid/view/View$OnClickListener;", "btnSaveOnClickListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSelectLocationActivity extends BaseActivity implements a.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private e9.c accountSettingPersistence;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private IndexFastScrollRecyclerView settingListView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private AccountSettingAdapter adapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ButtonWithProgress btnSave;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private SpeedyLinearLayoutManager linearLayoutManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TitleBarView titleBarView;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f45853i = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener btnSaveOnClickListener = new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.k0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KasaSelectLocationActivity.gh(this.f45912a, view);
        }
    };

    private final void Ef(List<? extends AccountSettingCountry> list, final int i11) {
        AccountSettingAdapter accountSettingAdapter = this.adapter;
        AccountSettingAdapter accountSettingAdapter2 = null;
        if (accountSettingAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            accountSettingAdapter = null;
        }
        accountSettingAdapter.q(list);
        AccountSettingAdapter accountSettingAdapter3 = this.adapter;
        if (accountSettingAdapter3 == null) {
            kotlin.jvm.internal.j.y("adapter");
            accountSettingAdapter3 = null;
        }
        accountSettingAdapter3.notifyDataSetChanged();
        AccountSettingAdapter accountSettingAdapter4 = this.adapter;
        if (accountSettingAdapter4 == null) {
            kotlin.jvm.internal.j.y("adapter");
        } else {
            accountSettingAdapter2 = accountSettingAdapter4;
        }
        accountSettingAdapter2.p(i11);
        this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.kasalogin.l0
            @Override // java.lang.Runnable
            public final void run() {
                KasaSelectLocationActivity.hh(this.f45914a, i11);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(KasaSelectLocationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        AccountSettingAdapter accountSettingAdapter = this$0.adapter;
        if (accountSettingAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            accountSettingAdapter = null;
        }
        accountSettingAdapter.m();
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(KasaSelectLocationActivity this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SpeedyLinearLayoutManager speedyLinearLayoutManager = this$0.linearLayoutManager;
        IndexFastScrollRecyclerView indexFastScrollRecyclerView = null;
        if (speedyLinearLayoutManager == null) {
            kotlin.jvm.internal.j.y("linearLayoutManager");
            speedyLinearLayoutManager = null;
        }
        IndexFastScrollRecyclerView indexFastScrollRecyclerView2 = this$0.settingListView;
        if (indexFastScrollRecyclerView2 == null) {
            kotlin.jvm.internal.j.y("settingListView");
        } else {
            indexFastScrollRecyclerView = indexFastScrollRecyclerView2;
        }
        speedyLinearLayoutManager.smoothScrollToPosition(indexFastScrollRecyclerView, new RecyclerView.State(), i11);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.button_save);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.button_save)");
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) viewFindViewById;
        this.btnSave = buttonWithProgress;
        IndexFastScrollRecyclerView indexFastScrollRecyclerView = null;
        if (buttonWithProgress == null) {
            kotlin.jvm.internal.j.y("btnSave");
            buttonWithProgress = null;
        }
        buttonWithProgress.setOnClickListener(this.btnSaveOnClickListener);
        ButtonWithProgress buttonWithProgress2 = this.btnSave;
        if (buttonWithProgress2 == null) {
            kotlin.jvm.internal.j.y("btnSave");
            buttonWithProgress2 = null;
        }
        buttonWithProgress2.setButtonText(getString(R.string.button_next_uppercase));
        this.titleBarView = (TitleBarView) findViewById(R.id.toolbar);
        View viewFindViewById2 = findViewById(R.id.recycler_view);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(com.tplink.…llotp.R.id.recycler_view)");
        this.settingListView = (IndexFastScrollRecyclerView) viewFindViewById2;
        this.linearLayoutManager = new SpeedyLinearLayoutManager(this, 1, false);
        IndexFastScrollRecyclerView indexFastScrollRecyclerView2 = this.settingListView;
        if (indexFastScrollRecyclerView2 == null) {
            kotlin.jvm.internal.j.y("settingListView");
            indexFastScrollRecyclerView2 = null;
        }
        SpeedyLinearLayoutManager speedyLinearLayoutManager = this.linearLayoutManager;
        if (speedyLinearLayoutManager == null) {
            kotlin.jvm.internal.j.y("linearLayoutManager");
            speedyLinearLayoutManager = null;
        }
        indexFastScrollRecyclerView2.setLayoutManager(speedyLinearLayoutManager);
        this.adapter = new AccountSettingAdapter(new ArrayList());
        IndexFastScrollRecyclerView indexFastScrollRecyclerView3 = this.settingListView;
        if (indexFastScrollRecyclerView3 == null) {
            kotlin.jvm.internal.j.y("settingListView");
            indexFastScrollRecyclerView3 = null;
        }
        AccountSettingAdapter accountSettingAdapter = this.adapter;
        if (accountSettingAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            accountSettingAdapter = null;
        }
        indexFastScrollRecyclerView3.setAdapter(accountSettingAdapter);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(this, 1, R.drawable.list_divider_with_margin_20);
        IndexFastScrollRecyclerView indexFastScrollRecyclerView4 = this.settingListView;
        if (indexFastScrollRecyclerView4 == null) {
            kotlin.jvm.internal.j.y("settingListView");
            indexFastScrollRecyclerView4 = null;
        }
        indexFastScrollRecyclerView4.addItemDecoration(dividerItemDecoration);
        IndexFastScrollRecyclerView indexFastScrollRecyclerView5 = this.settingListView;
        if (indexFastScrollRecyclerView5 == null) {
            kotlin.jvm.internal.j.y("settingListView");
            indexFastScrollRecyclerView5 = null;
        }
        en.a.f(indexFastScrollRecyclerView5).g(this);
        IndexFastScrollRecyclerView indexFastScrollRecyclerView6 = this.settingListView;
        if (indexFastScrollRecyclerView6 == null) {
            kotlin.jvm.internal.j.y("settingListView");
            indexFastScrollRecyclerView6 = null;
        }
        indexFastScrollRecyclerView6.setIndexBarColor(R.color.index_bar_color);
        IndexFastScrollRecyclerView indexFastScrollRecyclerView7 = this.settingListView;
        if (indexFastScrollRecyclerView7 == null) {
            kotlin.jvm.internal.j.y("settingListView");
            indexFastScrollRecyclerView7 = null;
        }
        indexFastScrollRecyclerView7.setIndexBarTextColor(R.color.index_bar_text);
        IndexFastScrollRecyclerView indexFastScrollRecyclerView8 = this.settingListView;
        if (indexFastScrollRecyclerView8 == null) {
            kotlin.jvm.internal.j.y("settingListView");
        } else {
            indexFastScrollRecyclerView = indexFastScrollRecyclerView8;
        }
        indexFastScrollRecyclerView.setIndexBarCornerRadius(10);
        loadData();
    }

    private final void loadData() {
        String upperCase;
        String stringExtra = getIntent().getStringExtra("REGION_CODE");
        if (stringExtra != null) {
            upperCase = stringExtra.toUpperCase();
            kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase()");
        } else {
            upperCase = null;
        }
        ArrayList arrayList = new ArrayList();
        int size = 0;
        for (CloudRegionCode cloudRegionCode : CloudRegionCode.values()) {
            AccountSettingCountry accountSettingCountry = new AccountSettingCountry();
            accountSettingCountry.setCode(cloudRegionCode.getRegionCode());
            accountSettingCountry.setName(getString(cloudRegionCode.getResId()));
            accountSettingCountry.setEea(Boolean.valueOf(cloudRegionCode.isEu()));
            if (upperCase != null && kotlin.jvm.internal.j.c(upperCase, cloudRegionCode.getRegionCode())) {
                accountSettingCountry.setSelected(Boolean.TRUE);
                size = arrayList.size();
                ButtonWithProgress buttonWithProgress = this.btnSave;
                if (buttonWithProgress == null) {
                    kotlin.jvm.internal.j.y("btnSave");
                    buttonWithProgress = null;
                }
                buttonWithProgress.setEnabled(true);
            }
            arrayList.add(accountSettingCountry);
        }
        Ef(arrayList, size);
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        AccountSettingAdapter accountSettingAdapter = this.adapter;
        if (accountSettingAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            accountSettingAdapter = null;
        }
        accountSettingAdapter.p(i11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AccountSettingAdapter accountSettingAdapter = this.adapter;
        if (accountSettingAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            accountSettingAdapter = null;
        }
        AccountSettingCountry accountSettingCountryM = accountSettingAdapter.m();
        Intent intent = new Intent();
        intent.putExtra("REGION_CODE", accountSettingCountryM != null ? accountSettingCountryM.getCode() : null);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_select_location);
        e9.c cVarD = e9.c.d(this);
        kotlin.jvm.internal.j.g(cVarD, "newInstance(this)");
        this.accountSettingPersistence = cVarD;
        initView();
    }
}
