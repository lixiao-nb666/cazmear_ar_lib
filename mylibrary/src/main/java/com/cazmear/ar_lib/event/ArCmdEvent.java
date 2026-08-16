package com.cazmear.ar_lib.event;

import com.nrmyw.hud_data_event_lib.HudEventManager;
import com.nrmyw.hud_data_lib.type.function.HudFunctionType;
import com.nrmyw.hud_data_lib.type.lane.HudNowLaneStrType;
import com.nrmyw.hud_data_lib.type.show_model.HudShowModel;

public class ArCmdEvent implements ArCmdEventImp{
    private static ArCmdEvent arCmdEvent;
    private ArCmdEvent(){

    }

    public static ArCmdEvent getInstance(){
        if(null==arCmdEvent){
            synchronized (ArCmdEvent.class){
                if(null==arCmdEvent){
                    arCmdEvent=new ArCmdEvent();
                }
            }
        }
        return arCmdEvent;
    }

    @Override
    public void cmd(byte[] bytes) {
        HudEventManager.getInstance().getHudEvent().sendBytes(bytes);
    }

    @Override
    public void showNowTime() {
        HudEventManager.getInstance().getHudEvent().sendTime();
    }

    @Override
    public void showNowTimeString(String nowTimeStr) {
        HudEventManager.getInstance().getHudEvent().sendNowLaneStr(HudNowLaneStrType.location,nowTimeStr);
    }

    @Override
    public void changeShowModel(HudShowModel hudShowModel, String titleStr) {
        HudEventManager.getInstance().getHudEvent().changeShowModel(hudShowModel,titleStr);
    }

    @Override
    public void functionSelect(HudFunctionType nowType, HudFunctionType lastType, HudFunctionType nextType, String nowTypeStr) {
        HudEventManager.getInstance().getHudEvent().functionSelect(nowType,lastType,nextType,nowTypeStr);
    }

    @Override
    public void sendTranslationAtoBName(String aAndBStr) {
//        HudEventManager.getInstance().getHudEvent().sendTranslationAtoBName(aAndBStr);
        HudEventManager.getInstance().getHudEvent().sendNowLaneStr(HudNowLaneStrType.location,aAndBStr);
    }

    @Override
    public void sendTranslationing(String str) {
        HudEventManager.getInstance().getHudEvent().sendTranslationing(str);

    }

    @Override
    public void sendTranslationingResult(String str) {
        HudEventManager.getInstance().getHudEvent().sendTranslationingResult(str);

    }

    @Override
    public void sendTranslationed(String str) {
        HudEventManager.getInstance().getHudEvent().sendTranslationed(str);
    }

    @Override
    public void sendTranslationedResult(String str) {
        HudEventManager.getInstance().getHudEvent().sendTranslationedResult(str);
    }

    @Override
    public void openHotSpot() {

    }

    @Override
    public void closeHotSpot() {

    }

    @Override
    public void shootVideo() {

    }

    @Override
    public void takePictures() {

    }

    @Override
    public void showNotifictionMsg(String str1, String str2) {
        HudEventManager.getInstance().getHudEvent().notifictionMsg(str1,100,str2,200);
    }

}
