package lf;

import android.content.res.Resources;
import android.view.View;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: ModalPageViewModelFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f81848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources f81849b;

    public b(View.OnClickListener onClickListener, Resources resources) {
        this.f81849b = resources;
        this.f81848a = onClickListener;
    }

    public xk.b a(String str) {
        str.hashCode();
        switch (str) {
            case "MODAL_SHOW_OTHER_HELPFUL_ITEMS":
                return new b.C0802b().f0(this.f81849b.getString(p.kc200_extension_cable_installation_other_helpful_items_title)).S(h.ic_close_cross).I(j.view_other_helpful_items).R(this.f81848a).E();
            case "MODAL_SHOW_OTHER_MAGNETIC_SURFACES":
                return new b.C0802b().f0(this.f81849b.getString(p.kc300_wall_mount_magnetic_surfaces_title)).c0(this.f81849b.getString(p.kc300_wall_mount_magnetic_surfaces_message)).L(this.f81849b.getString(p.button_done)).J(this.f81848a).W("svg/physicalinstallation/camera/camerahubchild/magnetic_surface.svg").E();
            case "MODAL_SHOW_OTHER_MOUNTING_OPTIONS":
                return new b.C0802b().f0(this.f81849b.getString(p.kc300_wall_mount_universal_mount_title)).c0(this.f81849b.getString(p.kc300_wall_mount_universal_mount_message)).L(this.f81849b.getString(p.button_done)).J(this.f81848a).W("svg/physicalinstallation/camera/camerahubchild/universal_mount.svg").E();
            case "KC_100_MODAL_SHOW_HELP":
                return new b.C0802b().f0(this.f81849b.getString(p.nav_help)).S(h.ic_close_cross).I(j.view_spot_camera_child_preview_help).R(this.f81848a).E();
            case "COMMON_MODAL_SHOW_OTHER_HELPFUL_ITEMS":
                return new b.C0802b().f0(this.f81849b.getString(p.kc200_extension_cable_installation_other_helpful_items_title)).S(h.ic_close_cross).I(j.kc_100_view_other_helpful_items).R(this.f81848a).E();
            case "MODAL_SHOW_LOCATION_TIPS":
                return new b.C0802b().f0(this.f81849b.getString(p.kc200_extension_cable_installation_location_tips_title)).S(h.ic_close_cross).I(j.view_extension_cord_location_tips).R(this.f81848a).E();
            case "KC_300_MODAL_SHOW_HELP":
                return new b.C0802b().f0(this.f81849b.getString(p.nav_help)).S(h.ic_close_cross).I(j.view_camera_hub_child_preview_help).R(this.f81848a).E();
            default:
                return null;
        }
    }
}
