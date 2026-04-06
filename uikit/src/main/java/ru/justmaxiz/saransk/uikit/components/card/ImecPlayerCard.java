package ru.justmaxiz.saransk.uikit.components.card;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import ru.justmaxiz.saransk.uikit.R;

public class ImecPlayerCard extends FrameLayout {

    private TextView tvName, tvRank, tvStatus, tvCategories;
    private ImageView ivAvatar, ivCrown;

    public ImecPlayerCard(@NonNull Context context) {
        this(context, null);
    }

    public ImecPlayerCard(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ImecPlayerCard(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_player_card, this, true);

        tvName = findViewById(R.id.tv_player_name);
        tvRank = findViewById(R.id.tv_player_rank);
        tvStatus = findViewById(R.id.tv_player_status);
        tvCategories = findViewById(R.id.tv_player_categories);

        ivAvatar = findViewById(R.id.iv_player_avatar);
        ivCrown = findViewById(R.id.iv_rank_crown);
    }

    /**
     * Заполнение карточки данными
     */
    public void setPlayerData(String name, String rank, String status, String categories) {
        tvName.setText(name);
        tvCategories.setText(categories);

        // Установка ранга и покраска (Корона + Текст)
        tvRank.setText(rank);
        if (rank.toLowerCase().contains("gold")) {
            setRankColor("#FACC15"); // Золотой
        } else if (rank.toLowerCase().contains("silver")) {
            setRankColor("#A1A1AA"); // Серебряный (Серый)
        } else if (rank.toLowerCase().contains("bronze")) {
            setRankColor("#B45309"); // Бронзовый
        } else {
            setRankColor("#000000"); // Дефолт
        }

        // Установка статуса и покраска
        tvStatus.setText(status);
        if ("Online".equalsIgnoreCase(status)) {
            tvStatus.setTextColor(Color.parseColor("#22C55E")); // Зеленый
        } else if ("Away".equalsIgnoreCase(status)) {
            tvStatus.setTextColor(Color.parseColor("#F97316")); // Оранжевый
        } else {
            tvStatus.setTextColor(Color.parseColor("#9CA3AF")); // Серый (Offline и др.)
        }
    }

    // Вспомогательный метод для покраски ранга (чтобы не дублировать код)
    private void setRankColor(String hexColor) {
        int color = Color.parseColor(hexColor);
        tvRank.setTextColor(color);
        ivCrown.setColorFilter(color); // Красим саму картинку короны!
    }
}