package com.tplink.hellotp.features.onboarding.common.pager.navigation;

/* JADX INFO: loaded from: classes3.dex */
public interface PageNavigation {

    public enum Action {
        NAVIGATE_FORWARD("navigate_forward"),
        NAVIGATE_BACKWARD("navigate_backward"),
        NAVIGATE_JUMP("navigate_jump"),
        FINISH_NOW("finish_now"),
        EXIT("exit"),
        SHOW_MODAL("show_modal"),
        CONFIRM_VERSION("confirm_version");

        private String value;

        Action(String str) {
            this.value = str;
        }

        public static Action fromValue(String str) {
            for (Action action : values()) {
                if (action.getValue().equalsIgnoreCase(str)) {
                    return action;
                }
            }
            return null;
        }

        public String getValue() {
            return this.value;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    a a();

    a b();

    a c();

    a d();
}
