package com.newbee.cazmear_demo.app;

import com.cazmear.ar_lib.CazmearArManager;
import com.newbee.bulid_lib.mybase.appliction.BaseApplication;

public class MyApp extends BaseApplication {
    @Override
    protected void init() {
        CazmearArManager.getInstance().init(getApplicationContext());
    }

    @Override
    protected void needClear(String str) {

    }

    @Override
    protected void close() {
        CazmearArManager.getInstance().close();
    }
}
