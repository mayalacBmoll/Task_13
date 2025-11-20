package com.example.scrollingtext;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button commentBtn;
    private EditText article;

    private boolean isEditing = false;

    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        commentBtn = findViewById(R.id.commentBtn);
        article = findViewById(R.id.article);

        commentBtn.setOnClickListener(view -> {

            if (!isEditing) {

                article.setEnabled(true);
                article.requestFocus();
                commentBtn.setText("Save");
                isEditing = true;

            } else {

                article.setEnabled(false);
                commentBtn.setText("Add comment");
                isEditing = false;
            }
        });

    }
}
