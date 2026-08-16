package com.cazmear.ar_lib.event;

import com.nrmyw.hud_data_lib.type.function.HudFunctionType;
import com.nrmyw.hud_data_lib.type.show_model.HudShowModel;

public interface ArCmdEventImp {

    public void cmd(byte[] bytes);

    public void showNowTime();

    public void showNowTimeString(String nowTimeStr);

    public void changeShowModel(HudShowModel hudShowModel, String titleStr);

    public void functionSelect(HudFunctionType nowType, HudFunctionType lastType, HudFunctionType nextType, String nowTypeStr);

    public void sendTranslationAtoBName(String aAndBStr);
    public void sendTranslationing(String str);
    public void sendTranslationingResult(String str);
    public void sendTranslationed(String str);
    public void sendTranslationedResult(String str);

    public void openHotSpot();

    public void closeHotSpot();

    public void shootVideo();

    public void takePictures();

    public void showNotifictionMsg(String str1,String str2);
}
