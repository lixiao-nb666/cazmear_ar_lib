package com.cazmear.ar_lib.event;

import android.content.Context;

import com.nrmyw.ble_event_lib.bean.BleDeviceBean;
import com.nrmyw.hud_data_lib.type.function.HudFunctionType;
import com.nrmyw.hud_data_lib.type.show_model.HudShowModel;

public interface ArEventImp {


    public void  nowGetAllPermissions();

    public void searchArBle();

    public void disconnected();

    public boolean isConnected();

    public BleDeviceBean getNowBleDeviceInfo();






}
