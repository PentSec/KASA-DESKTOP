package com.tplinkra.iot.config;

import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class Installers {

    @ElementList(entry = "Installer", inline = true, name = "Installer", required = true)
    private List<String> installer;

    public List<String> getInstaller() {
        return this.installer;
    }

    public void setInstaller(List<String> list) {
        this.installer = list;
    }
}
