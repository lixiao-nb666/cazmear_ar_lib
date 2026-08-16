package com.newbee.cazmear_demo.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.cazmear.ar_lib.CazmearArManager;
import com.newbee.cazmear_demo.R;
import com.nrmyw.ble_event_lib.statu.BleStatu;
import com.nrmyw.ble_event_lib.statu.BleStatuEventObserver;
import com.nrmyw.ble_event_lib.statu.BleStatuEventSubscriptionSubject;
import com.nrmyw.hud_data_lib.event.retrun.HudRetrunEventObserver;
import com.nrmyw.hud_data_lib.event.retrun.HudRetrunEventSubscriptionSubject;
import com.nrmyw.hud_data_lib.type.HudCmdRetrunType;


public class MainActivity extends AppCompatActivity {
    private static final String tag="MainActivity>>>";
    private BleStatuEventObserver bleStatuEventObserver=new BleStatuEventObserver() {
        @Override
        public void sendBleStatu(BleStatu bleStatu, Object... objects) {
            Log.i(tag,"bleStatu:"+bleStatu);
            Message msg=new Message();
            msg.what=bleStatu.ordinal();
            if(objects.length==1){
                msg.obj=objects[0];
            }else if(objects.length==2){
                if(objects[0] instanceof Integer){
                    msg.arg1= (int) objects[0];
                }
                msg.obj=objects[1];
            }
            handler.sendMessage(msg);
        }
    };
    private HudRetrunEventObserver hudRetrunEventObserver=new HudRetrunEventObserver() {
        @Override
        public void none(byte[] bytes) {

        }

        @Override
        public void getBrightnessV(int mode, int autoV, int handV) {

        }

        @Override
        public void getSoundV(int v) {

        }

        @Override
        public void getDeviceSoundStatu(int deviceSoundStatu) {

        }

        @Override
        public void getSN(String sn) {

        }

        @Override
        public void getDeviceVersion(String deviceVersion) {

        }

        @Override
        public void getGPSSpeed(int v) {

        }
    };

    private Handler handler=new Handler(){
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            try {
                BleStatu bleStatu=BleStatu.values()[msg.what];
                setStatuStr(bleStatu.getStrId());

                if(null!=CazmearArManager.getInstance().getArEvent().getNowBleDeviceInfo()){
                    statuTV.append("\ndevice："+CazmearArManager.getInstance().getArEvent().getNowBleDeviceInfo().getDeviceName());
                }

                switch (bleStatu) {
                    case SEND_OTA_START:
                        break;
                    case SEND_OTA_END:
                        break;
                    case SEND_OTA_PROGRESS:
                        int progress=(int)msg.obj;
                        break;
                    case SEND_OTA_ERR:
                        break;

                    case INIT:
                    case SEARCHING:
                    case OPENING:
                    case STATE_ON:
                    case STATE_OFF:

                        break;
                    case CONNECTING:

                        break;
                    case CONNECTED:

                        CazmearArManager.getInstance().getArCmdEvent().showNowTime();
                        CazmearArManager.getInstance().getArCmdEvent().sendTranslationAtoBName("welcome to use AR glasses !");
                        break;
                    case DISCONNECTED:

                        break;
                    case RUN_ERR:
                    case NONE:
                    case CONNECTING_ERR:

                        break;
                    case SEND_IMAGE_START:

                        break;
                    case SEND_IMAGE_END:

                        break;
                    case SEND_IMAGE_DATA_END:


                    default:

                        break;
                }
                if (msg.arg1 != 0) {

            }
            }catch (Exception e){
                Log.i(tag, "kankanshenmegui----:" +e.toString());
            }
        }
    };

    private void setStatuStr(int rsId){
        if(rsId==0){
            return;
        }
        String bleStatuStr=getResources().getText(rsId).toString();
        statuTV.setText(bleStatuStr);

    }

    private TextView statuTV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        statuTV=findViewById(R.id.tv_statu);
        BleStatuEventSubscriptionSubject.getInstance().attach(bleStatuEventObserver);
        HudRetrunEventSubscriptionSubject.getInstence().attach(hudRetrunEventObserver);
    }

    @Override
    protected void onStart() {
        super.onStart();
        CazmearArManager.getInstance().getArEvent().nowGetAllPermissions();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        BleStatuEventSubscriptionSubject.getInstance().detach(bleStatuEventObserver);
        HudRetrunEventSubscriptionSubject.getInstence().detach(hudRetrunEventObserver);
    }
}