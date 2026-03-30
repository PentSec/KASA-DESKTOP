package com.tplink.iot.devices.featuredactions.view.base;

import android.view.View;
import com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: SimpleFeaturedActionFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/base/SimpleFeaturedActionFragment;", "Lcom/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel;", "VM", "Lcom/tplink/iot/devices/featuredactions/view/base/AbstractFeaturedActionFragment;", "Lyq/e;", "Ze", "()Lyq/e;", "intro", "", "Od", "()Ljava/lang/String;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "ff", "smartName", "Cd", "description", "", "Ed", "()I", "sceneImgId", "Ld", "tipText", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class SimpleFeaturedActionFragment<VM extends AbstractFeaturedActionViewModel> extends AbstractFeaturedActionFragment<VM> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f39996v = new LinkedHashMap();

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public String Cd() {
        String string = getString(Ze().getDescriptionId());
        j.g(string, "getString(intro.descriptionId)");
        return string;
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public int Ed() {
        return Ze().getSceneImgId();
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    /* JADX INFO: renamed from: Ld */
    public String getTipText() {
        Integer tipTextId = Ze().getTipTextId();
        if (tipTextId != null) {
            return getString(tipTextId.intValue());
        }
        return null;
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment
    public String Od() {
        String string = getString(Ze().getTitleId());
        j.g(string, "getString(intro.titleId)");
        return string;
    }

    public abstract FeaturedActionIntro Ze();

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f39996v.clear();
    }

    public String ff() {
        String string = getString(Ze().getSmartNameId());
        j.g(string, "getString(intro.smartNameId)");
        return string;
    }

    @Override // com.tplink.iot.devices.featuredactions.view.base.AbstractFeaturedActionFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
