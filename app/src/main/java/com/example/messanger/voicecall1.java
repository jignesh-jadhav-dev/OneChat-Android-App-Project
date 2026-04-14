package com.example.messanger;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.zegocloud.uikit.prebuilt.call.invite.widget.ZegoSendCallInvitationButton;
import com.zegocloud.uikit.service.defines.ZegoUIKitUser;

import java.util.Collections;

public class voicecall1 extends AppCompatActivity {

    EditText voiceuserIdEditText;
    TextView voiceheyUser;
    ZegoSendCallInvitationButton voiceCallBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_voicecall1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        voiceuserIdEditText = findViewById(R.id.voiceuserId);
        voiceheyUser = findViewById(R.id.voiceheyuser);
        voiceCallBtn = findViewById(R.id.voiceCall_btn);

        String voiceuserId = getIntent().getStringExtra("voiceuserId");
        voiceheyUser.setText(voiceuserId);


        voiceuserIdEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String voiceTargetUser = voiceuserIdEditText.getText().toString().trim();
                setVoiceCall(voiceTargetUser);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });


    }
    void setVoiceCall(String voicetargetUser){
        voiceCallBtn.setIsVideoCall(false);
        voiceCallBtn.setResourceID("zego_uikit_call"); // Please fill in the resource ID name that has been configured in the ZEGOCLOUD's console here.
        voiceCallBtn.setInvitees(Collections.singletonList(new ZegoUIKitUser(voicetargetUser,voicetargetUser)));
    }


}
