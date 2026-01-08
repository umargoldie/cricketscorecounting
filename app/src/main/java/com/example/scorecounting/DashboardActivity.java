package com.example.scorecounting;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class DashboardActivity extends AppCompatActivity {

    TextView tvScore, tvTeamName, tvOvers;
    Button btn1, btn4, btn6, btnWicket, btnWide, btnNewMatch;
    int runs = 0, wickets = 0, balls = 0, teamAScore = -1;
    String currentTeam = "Team A";
    DatabaseHelper dbHelper;
    SharedPreferences themePref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        themePref = getSharedPreferences("ThemePref", MODE_PRIVATE);
        if (themePref.getBoolean("isDarkMode", false)) setTheme(R.style.AppTheme_Dark);
        else setTheme(R.style.AppTheme_Light);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvScore = findViewById(R.id.tvScore);
        tvTeamName = findViewById(R.id.tvTeamName);
        tvOvers = findViewById(R.id.tvOvers);
        btn1 = findViewById(R.id.btnAdd1);
        btn4 = findViewById(R.id.btnAdd4);
        btn6 = findViewById(R.id.btnAdd6);
        btnWicket = findViewById(R.id.btnAddWicket);
        btnWide = findViewById(R.id.btnWide);
        btnNewMatch = findViewById(R.id.btnNewMatch);

        dbHelper = new DatabaseHelper(this);
        fetchLiveScore();

        btn1.setOnClickListener(v -> addBall(1));
        btn4.setOnClickListener(v -> addBall(4));
        btn6.setOnClickListener(v -> addBall(6));
        btnWide.setOnClickListener(v -> { runs++; refreshDisplay(); checkTarget(); });
        btnWicket.setOnClickListener(v -> { if (wickets < 10) { wickets++; addBall(0); } });
        btnNewMatch.setOnClickListener(v -> showPopupMenu(v));
    }

    private void showPopupMenu(View view) {
        PopupMenu popup = new PopupMenu(this, view);
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());
        popup.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.pop_reset) {
                resetMatch();
                return true;
            }
            return false;
        });
        popup.show();
    }

    private void fetchLiveScore() {
        String url = "https://raw.githubusercontent.com/Anas93255/dummy-api/main/live_score.txt";
        StringRequest req = new StringRequest(Request.Method.GET, url,
                res -> { if (runs == 0 && balls == 0) tvScore.setText(res); },
                e -> refreshDisplay());
        Volley.newRequestQueue(this).add(req);
    }

    private void addBall(int run) {
        runs += run; balls++;
        refreshDisplay();
        checkTarget();
    }

    private void checkTarget() {
        if (currentTeam.equals("Team B") && teamAScore != -1) {
            if (runs > teamAScore) showWinner("Team B Won!");
            else if (wickets == 10 || balls == 12) {
                if (runs < teamAScore) showWinner("Team A Won!");
                else showWinner("Match Tied!");
            }
        } else if (wickets == 10 || balls == 12) switchInnings();
    }

    private void refreshDisplay() {
        tvScore.setText(runs + "/" + wickets);
        tvOvers.setText("Overs: " + (balls / 6) + "." + (balls % 6));
        tvTeamName.setText("Batting: " + currentTeam + (teamAScore != -1 ? " (Target: " + (teamAScore + 1) + ")" : ""));
    }

    private void switchInnings() {
        teamAScore = runs;
        dbHelper.insertMatch("Team A Final: " + runs + "/" + wickets, "Innings Over");
        currentTeam = "Team B"; runs = 0; wickets = 0; balls = 0;
        refreshDisplay();
    }

    private void showWinner(String message) {
        dbHelper.insertMatch(runs + "/" + wickets, message);
        new AlertDialog.Builder(this).setTitle("Match Result").setMessage(message)
                .setPositiveButton("OK", (d, w) -> resetMatch()).show();
    }

    private void resetMatch() {
        currentTeam = "Team A"; runs = 0; wickets = 0; balls = 0; teamAScore = -1;
        fetchLiveScore(); refreshDisplay();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_theme) {
            themePref.edit().putBoolean("isDarkMode", !themePref.getBoolean("isDarkMode", false)).apply();
            recreate();
            return true;
        } else if (id == R.id.action_history) {
            startActivity(new Intent(this, HistoryActivity.class));
            return true;
        } else if (id == R.id.action_rules) {
            // Step 7 Navigation
            startActivity(new Intent(this, WebViewActivity.class));
            return true;
        } else if (id == R.id.action_logout) {
            getSharedPreferences("UserPref", MODE_PRIVATE).edit().clear().apply();
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}