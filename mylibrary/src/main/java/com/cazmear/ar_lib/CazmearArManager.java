package com.cazmear.ar_lib;

import android.content.Context;

import com.cazmear.ar_lib.event.ArCmdEvent;
import com.cazmear.ar_lib.event.ArEvent;
import com.nrmyw.hud_manager_lib.HudManager;

public class CazmearArManager {

    private static CazmearArManager cazmearArManager;
    private CazmearArManager(){

    }

    public static CazmearArManager getInstance(){
        if(null==cazmearArManager){
            synchronized (CazmearArManager.class){
                if(null==cazmearArManager){
                    cazmearArManager=new CazmearArManager();
                }
            }
        }
        return cazmearArManager;
    }

    public void init(Context context){
        HudManager.getInstance().init(context);
    }

    public void close(){

    }

    public ArEvent getArEvent(){
        return ArEvent.getInstance();
    }

    public ArCmdEvent getArCmdEvent(){
        return ArCmdEvent.getInstance();
    }
}
