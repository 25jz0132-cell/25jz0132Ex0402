package com.websarva.wings.android.ex0402;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private boolean isSongSelected = false;
    private boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvSongName = findViewById(R.id.tvSongName);
        ListView lvSong = findViewById(R.id.lvSong);
        Button btPlayPause = findViewById(R.id.btPlayPause);

        String[] songList = getResources().getStringArray(R.array.song_list);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                MainActivity.this,
                android.R.layout.simple_list_item_1,
                songList);

        lvSong.setAdapter(adapter);

        lvSong.setOnItemClickListener(new ListItemClickListener());

        btPlayPause.setOnClickListener(new PlayPauseButtonClickListener());
    }

    private class ListItemClickListener implements AdapterView.OnItemClickListener {
        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

            TextView tvSongName = findViewById(R.id.tvSongName);
            Button btPlayPause = findViewById(R.id.btPlayPause);

            String song = (String) parent.getItemAtPosition(position);

            tvSongName.setText(song);

            btPlayPause.setText(R.string.bt_pause);

            isSongSelected = true;
            isPlaying = true;

            // ここを修正
            Toast.makeText(MainActivity.this,
                    "\"" + song + "\"を再生します",
                    Toast.LENGTH_SHORT).show();
        }
    }


    private class PlayPauseButtonClickListener implements View.OnClickListener {
        @Override
        public void onClick(View view) {

            Button btPlayPause = (Button) view;

            if (!isSongSelected) {

                Toast.makeText(MainActivity.this,
                        R.string.toast_select,
                        Toast.LENGTH_SHORT).show();

            } else if (isPlaying) {

                // 一時停止
                btPlayPause.setText(R.string.bt_play);
                isPlaying = false;

                Toast.makeText(MainActivity.this,
                        "一時停止しました",
                        Toast.LENGTH_SHORT).show();

            } else {

                // 再生
                btPlayPause.setText(R.string.bt_pause);
                isPlaying = true;

                TextView tvSongName = findViewById(R.id.tvSongName);

                // ここも修正
                Toast.makeText(MainActivity.this,
                        "\"" + tvSongName.getText() + "\"を再生します",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }

}
