package com.example.eventregistrationscreen;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

public class RegistrationDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_details);

        TextView detailsNameText = findViewById(R.id.detailsNameText);
        TextView detailsEmailText = findViewById(R.id.detailsEmailText);

        String name = getExtraOrFallback(MainActivity.EXTRA_NAME, R.string.fallback_name_not_provided);
        String email = getExtraOrFallback(MainActivity.EXTRA_EMAIL, R.string.fallback_email_not_provided);

        detailsNameText.setText(getString(R.string.registered_name_format, name));
        detailsEmailText.setText(email);

        Button shareButton = findViewById(R.id.shareButton);
        shareButton.setOnClickListener(v -> {
            String shareName = getExtraOrFallback(
                    MainActivity.EXTRA_NAME,
                    R.string.fallback_name_not_provided
            );
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    getString(R.string.registered_name_format, shareName)
            );
            try {
                startActivity(Intent.createChooser(shareIntent, getString(R.string.share_chooser_title)));
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, R.string.error_no_share_app, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String getExtraOrFallback(String extraKey, @StringRes int fallbackResId) {
        String value = getIntent().getStringExtra(extraKey);
        if (value == null) {
            return getString(fallbackResId);
        }
        return value;
    }
}
