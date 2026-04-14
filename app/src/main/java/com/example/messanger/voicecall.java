package com.example.messanger;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.zegocloud.uikit.prebuilt.call.ZegoUIKitPrebuiltCallService;
import com.zegocloud.uikit.prebuilt.call.invite.ZegoUIKitPrebuiltCallInvitationConfig;
import com.zegocloud.uikit.prebuilt.call.invite.ZegoUIKitPrebuiltCallInvitationService;

public class voicecall extends AppCompatActivity {

    TextView voiceuserId;
    Button voiceuserLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_voicecall);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        voiceuserId = findViewById(R.id.voiceuserId);
        voiceuserLogin = findViewById(R.id.voiceuser_login);

        voiceuserLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String voiceuserID = voiceuserId.getText().toString();
                if (voiceuserID.isEmpty()){
                    return;

                }
                //start the service
                startZegoservice(voiceuserID);
                Intent intent = new Intent(voicecall.this,voicecall1.class);
                intent.putExtra("voiceuserId", voiceuserID);
                startActivity(intent);
            }
        });
    }

    void startZegoservice(String userId){
        Application application = getApplication(); // Android's application context
        long appID = 745002024;   // yourAppID
        String appSign ="3e704f14423b3d5a4dfc1a2662186e34227d1b5e1d21cd0d4aad5d2879658040";  // yourAppSign
        String userID =userId; // yourUserID, userID should only contain numbers, English characters, and '_'.
        String userName =userId;   // yourUserName

        ZegoUIKitPrebuiltCallInvitationConfig callInvitationConfig = new ZegoUIKitPrebuiltCallInvitationConfig();

        ZegoUIKitPrebuiltCallService.init(getApplication(), appID, appSign, userID, userName,callInvitationConfig);

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        ZegoUIKitPrebuiltCallInvitationService.unInit();
    }
}