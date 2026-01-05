package com.example.app;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class ReviewActivity extends AppCompatActivity {

    TextView tvSite, tvNotes;
    ImageView imgSite;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review);

        tvSite = findViewById(R.id.tvSite);
        tvNotes = findViewById(R.id.tvNotes);
        imgSite = findViewById(R.id.imgSite);
        btnBack = findViewById(R.id.btnBack);

        String siteType = getIntent().getStringExtra("siteType");
        String notes = getIntent().getStringExtra("notes");
        Bitmap image = getIntent().getParcelableExtra("image");

        tvSite.setText(siteType);
        tvNotes.setText(notes);
        imgSite.setImageBitmap(image);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
