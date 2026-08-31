package com.appyeditors.smartbundle.ui.fourg.utils

enum class ConfigParam(val key: String) {

    JSON_ADS_BOOLEAN("four_g_ads"),

    //Open
    APP_OPEN("app_open"),

    //Interstitials
    INTER_SPLASH("inter_splash"),
    INTER_SETTINGS("inter_settings"),
    INTER_LTE("inter_lte"),
    INTER_DATA_USAGE("inter_data_usage"),
    INTER_SPEED_TEST("inter_speed_test"),
    INTER_SIM_INFO("inter_sim_info"),
    INTER_SIGNAL_STRENGTH_SIM("inter_signal_strength_sim"),
    INTER_SIGNAL_STRENGTH_WIFI("inter_signal_strength_wifi"),
    INTER_WIFI_TOOLS("inter_wifi_tools"),
    INTER_EXIT("inter_exit"),

    NATIVE_SETTINGS("native_settings"),
    BANNER_SETTINGS("banner_settings"),

    //Natives & Banners
    NATIVE_LANGUAGE("native_language"),
    NATIVE_BOARDING("native_boarding"),
    BANNER_HOME("banner_home"),
    NATIVE_HOME("native_home"),
    BANNER_LTE_SETTINGS("banner_lte_settings"),
    NATIVE_LTE_SETTINGS("native_lte_settings"),
    BANNER_DATA_USAGE("banner_data_usage"),
    NATIVE_DATA_USAGE("native_data_usage"),
    NATIVE_SPEED_TEST("native_speed_test"),
    BANNER_SPEED_TEST("native_speed_test"),
    BANNER_SIM_INFO("banner_sim_info"),
    NATIVE_SIM_INFO("native_sim_info"),
    BANNER_SIGNAL_STRENGTH_SIM("banner_signal_strength_sim"),
    NATIVE_SIGNAL_STRENGTH_SIM("native_signal_strength_sim"),
    BANNER_SIGNAL_STRENGTH_WIFI("banner_signal_strength_wifi"),
    NATIVE_SIGNAL_STRENGTH_WIFI("native_signal_strength_wifi"),
    BANNER_WIFI_TOOLS("banner_wifi_tools"),
    NATIVE_WIFI_TOOLS("native_wifi_tools"),
    BANNER_NET_SPEED("banner_net_speed"),
    NATIVE_NET_SPEED("native_net_speed"),
    BANNER_CONNECTED_WIFI("banner_connected_wifi"),
    NATIVE_CONNECTED_WIFI("native_connected_wifi"),
    BANNER_WIFI_INFO("banner_wifi_info"),
    NATIVE_WIFI_INFO("native_wifi_info"),
    BANNER_NEARBY_WIFI("banner_nearby_wifi"),
    NATIVE_NEARBY_WIFI("native_nearby_wifi"),
    NATIVE_EXIT("native_exit"),
    IS_ADMOB_ADS_ENABLED("is_admob_ads_enabled")
    ;
}