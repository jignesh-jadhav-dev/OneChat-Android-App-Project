package com.example.messanger;

import static im.zego.connection.internal.ZegoConnectionImpl.context;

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

public class Profile extends AppCompatActivity {

    EditText userIdEditText;
    TextView heyUser;
    ZegoSendCallInvitationButton  videoCallBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        userIdEditText = findViewById(R.id.userId);
        heyUser = findViewById(R.id.heyuser);
        videoCallBtn = findViewById(R.id.videoCall_btn);

        String userId = getIntent().getStringExtra("userId");
        heyUser.setText(userId);

        userIdEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String TargetUser = userIdEditText.getText().toString().trim();
                setVideoCall(TargetUser);

            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

    }
    void setVideoCall(String targetUser){
        videoCallBtn.setIsVideoCall(true);
        videoCallBtn.setResourceID("zego_uikit_call"); // Please fill in the resource ID name that has been configured in the ZEGOCLOUD's console here.
        videoCallBtn.setInvitees(Collections.singletonList(new ZegoUIKitUser(targetUser,targetUser)));
    }
}