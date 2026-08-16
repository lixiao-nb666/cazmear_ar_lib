package com.cazmear.ar_lib.event;

import com.newbee.ble_lib.NewBeeBleManager;
import com.nrmyw.ble_event_lib.bean.BleDeviceBean;
import com.nrmyw.hud_data_event_lib.HudEventManager;
import com.nrmyw.hud_data_lib.type.HudCmdType;
import com.nrmyw.hud_data_lib.type.function.HudFunctionType;
import com.nrmyw.hud_data_lib.type.lane.HudNowLaneStrType;
import com.nrmyw.hud_data_lib.type.show_model.HudShowModel;
import com.nrmyw.hud_manager_lib.HudManager;

public class ArEvent implements ArEventImp{
    private static ArEvent arEvent;
    private ArEvent(){}

    public static ArEvent getInstance(){
        if(null==arEvent){
            synchronized (ArEvent.class){
                if(null==arEvent){
                    arEvent=new ArEvent();
                }
            }
        }
        return arEvent;
    }


    @Override
    public void nowGetAllPermissions() {
        NewBeeBleManager.getInstance().getEventImp().havePermissionInitBle();
    }

    @Override
    public void searchArBle() {
        NewBeeBleManager.getInstance().getEventImp().startSearchBle();
    }

    @Override
    public void disconnected() {
        NewBeeBleManager.getInstance().isConnect();
    }

    @Override
    public boolean isConnected() {
        return false;
    }

    @Override
    public BleDeviceBean getNowBleDeviceInfo() {
        return NewBeeBleManager.getInstance().getNowUseBleDevice();
    }


}
