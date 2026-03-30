package com.tplink.hellotp.features.lightingeffects.listpicker;

import android.app.Application;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.lightingeffects.listpicker.c;
import com.tplink.hellotp.features.lightingeffects.overview.common.LightingEffectsSectionAdapter;
import com.tplink.hellotp.ui.adapter.decoration.PaddingItemDecoration;
import com.tplink.hellotp.ui.picker.list.AbstractPickerFragment;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import com.tplink.hellotp.util.a0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;
import x7.i;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: AbstractPredefinedEffectsPickerFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u00192\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0003:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\fH\u0014J\u0018\u0010\u0010\u001a\u0012\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0002\b\u00030\u000eH\u0014J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0012H\u0016J\u0012\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/listpicker/AbstractPredefinedEffectsPickerFragment;", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerFragment;", "Lyh/a;", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/b;", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/a;", "", "viewModels", "Lpf0/j;", "me", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/c$b;", "viewState", "le", "", "Dd", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerListAdapter;", "Lun/b;", "Cd", "je", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/c;", "Vb", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "de", "<init>", "()V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractPredefinedEffectsPickerFragment extends AbstractPickerFragment<LightingEffectItemViewModel, b, a> implements b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f18162x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f18163v = new LinkedHashMap();

    static {
        String simpleName = AbstractPredefinedEffectsPickerFragment.class.getSimpleName();
        j.g(simpleName, "AbstractPredefinedEffect…nt::class.java.simpleName");
        f18162x = simpleName;
    }

    private final void le(c.ErrorState errorState) {
        View view = getView();
        if (view != null) {
            Snackbar.make(view, p.text_something_went_wrong, -1).show();
        }
    }

    private final void me(List<LightingEffectItemViewModel> list) {
        this.f22658p.t(list);
        this.f22658p.notifyDataSetChanged();
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment
    protected AbstractPickerListAdapter<? extends un.b<?>, ?> Cd() {
        if (getContext() == null) {
            getActivity();
        }
        Application applicationE = i.e();
        j.g(applicationE, "getApplication()");
        return new LightingEffectsSectionAdapter(applicationE, false, null, 6, null);
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment
    protected int Dd() {
        return u7.j.fragment_lighting_effect_picker_list;
    }

    @Override // com.tplink.hellotp.features.lightingeffects.listpicker.b
    public void Vb(c viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof c.DataState) {
            me(((c.DataState) viewState).a());
        } else if (viewState instanceof c.ErrorState) {
            le((c.ErrorState) viewState);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f18163v.clear();
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment
    protected void de(RecyclerView recyclerView) {
        if (recyclerView != null) {
            en.a.f(recyclerView).g(this);
            recyclerView.addItemDecoration(new PaddingItemDecoration((int) a0.a(22.0f, getContext()), (int) a0.a(10.0f, getContext())));
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
            AbstractPickerListAdapter<? extends un.b<?>, ?> abstractPickerListAdapterCd = Cd();
            this.f22658p = abstractPickerListAdapterCd;
            recyclerView.setAdapter(abstractPickerListAdapterCd);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: je, reason: merged with bridge method [inline-methods] */
    public a i1() {
        com.tplink.hellotp.data.lightingeffects.b repository = (com.tplink.hellotp.data.lightingeffects.b) this.f21517a.h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        zd0.a aVarT = zd0.a.t(this.f21517a);
        j.g(aVarT, "getAppConfig(app)");
        j.g(repository, "repository");
        return new PredefinedEffectsPickerPresenter(aVarT, repository);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
