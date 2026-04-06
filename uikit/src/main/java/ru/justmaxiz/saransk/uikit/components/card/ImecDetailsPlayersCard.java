package ru.justmaxiz.saransk.uikit.components.card;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;

import ru.justmaxiz.saransk.uikit.R;

public class ImecDetailsPlayersCard extends FrameLayout {

    private TextView tvGameTitle, tvGamePrice, tvGameStatus;
    private TextView tvHostName, tvGuestName, tvVsText;
    private ConstraintLayout layoutGuest;

    public ImecDetailsPlayersCard(@NonNull Context context) {
        this(context, null);
    }

    public ImecDetailsPlayersCard(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ImecDetailsPlayersCard(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_details_players_card, this, true);

        tvGameTitle = findViewById(R.id.tv_game_title);
        tvGamePrice = findViewById(R.id.tv_game_price);
        tvGameStatus = findViewById(R.id.tv_game_status);

        tvHostName = findViewById(R.id.tv_host_name);
        tvGuestName = findViewById(R.id.tv_guest_name);
        tvVsText = findViewById(R.id.tv_vs_text);

        layoutGuest = findViewById(R.id.layout_guest);
    }

    /**
     * Заполняет шапку карточки
     */
    public void setHeader(String title, String price, String status) {
        tvGameTitle.setText(title);
        tvGamePrice.setText(price);
        tvGameStatus.setText(status);

        // Красим статус
        if ("Open".equalsIgnoreCase(status)) {
            tvGameStatus.setTextColor(Color.parseColor("#FA5176")); // Твой Primary
        } else if ("Cancelled".equalsIgnoreCase(status)) {
            tvGameStatus.setTextColor(Color.parseColor("#BDBDBD"));
        } else if ("Active".equalsIgnoreCase(status)) {
            tvGameStatus.setTextColor(Color.parseColor("#4CAF50"));
        }
    }

    /**
     * Устанавливает Хоста
     */
    public void setHost(String name) {
        tvHostName.setText(name);
    }

    /**
     * Устанавливает Гостя. Если null - скрывает блок с гостем.
     */
    public void setGuest(@Nullable String name) {
        if (name == null || name.isEmpty()) {
            layoutGuest.setVisibility(View.GONE);
            tvVsText.setVisibility(View.GONE); // Убираем VS, если противника нет
        } else {
            layoutGuest.setVisibility(View.VISIBLE);
            tvVsText.setVisibility(View.VISIBLE);
            tvGuestName.setText(name);
        }
    }
}