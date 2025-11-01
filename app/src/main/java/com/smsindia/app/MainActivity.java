package com.smsindia.app;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.smsindia.app.ui.ProfileFragment;
import com.smsindia.app.ui.SMSFragment;
import com.smsindia.app.ui.TaskFragment;

public class MainActivity extends AppCompatActivity {
    private ActivityResultLauncher<String> smsPermissionLauncher;
    private ActivityResultLauncher<String> phonePermissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        smsPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                granted -> { if (!granted) Toast.makeText(this, "SMS permission denied", Toast.LENGTH_SHORT).show(); });

        phonePermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                granted -> { if (!granted) Toast.makeText(this, "Phone permission denied", Toast.LENGTH_SHORT).show(); });

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) { Toast.makeText(this, "Please login first", Toast.LENGTH_SHORT).show(); finish(); return; }

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigationView);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected;
            int id = item.getItemId();
            if (id == R.id.nav_sms) selected = new SMSFragment();
            else if (id == R.id.nav_task) selected = new TaskFragment();
            else if (id == R.id.nav_profile) selected = new ProfileFragment();
            else selected = new SMSFragment();

            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, selected).commit();
            return true;
        });

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new SMSFragment()).commit();
        }
    }

    public void requestSmsAndPhonePermissions() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED)
            smsPermissionLauncher.launch(Manifest.permission.SEND_SMS);
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_PHONE_STATE) != PackageManager.PERMISSION_GRANTED)
            phonePermissionLauncher.launch(Manifest.permission.READ_PHONE_STATE);
    }
}
