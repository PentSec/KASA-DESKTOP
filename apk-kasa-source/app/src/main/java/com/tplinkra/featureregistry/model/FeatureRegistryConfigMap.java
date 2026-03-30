package com.tplinkra.featureregistry.model;

import com.google.gson.e;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.CommonFileUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.featureregistry.FeatureRegistry;
import com.tplinkra.featureregistry.impl.ListFeaturesRequest;
import com.tplinkra.featureregistry.impl.ListFeaturesResponse;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.FeatureRegistryConfig;
import com.tplinkra.iot.util.IOTUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class FeatureRegistryConfigMap {
    private FeatureRegistry featureRegistry;
    private Map<String, Feature> features;

    public static final class FeatureRegistryConfigMapBuilder {
        private FeatureRegistry featureRegistry;

        public static FeatureRegistryConfigMapBuilder aFeatureRegistryConfigMap() {
            return new FeatureRegistryConfigMapBuilder();
        }

        public FeatureRegistryConfigMap build() {
            IOTUtils.b(this.featureRegistry, "featureRegistry");
            FeatureRegistryConfigMap featureRegistryConfigMap = new FeatureRegistryConfigMap();
            featureRegistryConfigMap.featureRegistry = this.featureRegistry;
            return featureRegistryConfigMap;
        }

        public FeatureRegistryConfigMapBuilder featureRegistry(FeatureRegistry featureRegistry) {
            this.featureRegistry = featureRegistry;
            return this;
        }

        private FeatureRegistryConfigMapBuilder() {
        }
    }

    public static FeatureRegistryConfigMapBuilder builder() {
        return new FeatureRegistryConfigMapBuilder();
    }

    private void setFeatures(Map<String, Feature> map) {
        this.features = map;
    }

    public Map<String, Feature> getFeatures() {
        return this.features;
    }

    public void initialize() {
        Map<String, Feature> map;
        try {
            IOTResponse<ListFeaturesResponse> iOTResponseB = this.featureRegistry.b(IOTRequest.builder().request(new ListFeaturesRequest()).build());
            IOTUtils.a(iOTResponseB);
            ListFeaturesResponse data = iOTResponseB.getData();
            if (data == null) {
                if (map == null) {
                    return;
                } else {
                    return;
                }
            }
            List<Feature> listing = data.getListing();
            if (listing == null) {
                if (this.features == null) {
                    this.features = new LinkedHashMap();
                    return;
                }
                return;
            }
            if (this.features == null) {
                this.features = new LinkedHashMap();
            }
            for (Feature feature : listing) {
                this.features.put(feature.getId(), feature);
            }
            if (this.features == null) {
                this.features = new LinkedHashMap();
            }
        } finally {
            if (this.features == null) {
                this.features = new LinkedHashMap();
            }
        }
    }

    public void initializeFromFile() {
        e eVarT;
        FeatureRegistryConfig featureRegistry = Configuration.getConfig().getFeatureRegistry();
        IOTUtils.b(featureRegistry, "SDKConfig.FeatureRegistry");
        IOTUtils.b(featureRegistry.getFeatureConfigUrl(), "SDKConfig.FeatureRegistry.FeatureConfigUrl");
        j jVarI = JsonUtils.i(CommonFileUtils.c(featureRegistry.getFeatureConfigUrl()));
        if (jVarI == null || (eVarT = jVarI.t("features")) == null || eVarT.size() == 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        new FeatureRegistryConfigMap().setFeatures(linkedHashMap);
        Iterator<h> it = eVarT.iterator();
        while (it.hasNext()) {
            j jVarF = it.next().f();
            linkedHashMap.put(Utils.W(jVarF, "id"), (Feature) Utils.B(jVarF, Feature.class));
        }
        this.features = linkedHashMap;
    }
}
