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
import androidx.core.content.ContextCompat;

import ru.justmaxiz.saransk.uikit.R;

public class ImecGameCard extends FrameLayout {

    private TextView tvHostName, tvGuestName, tvExtraGuests, tvGuestBadge;
    private TextView tvGameName, tvStatus, tvWinningPrice;
    private ImageView ivHostAvatar, ivGuestAvatar;

    public ImecGameCard(@NonNull Context context) {
        this(context, null);
    }

    public ImecGameCard(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ImecGameCard(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_game_card, this, true);

        tvHostName = findViewById(R.id.tv_host_name);
        tvGuestName = findViewById(R.id.tv_guest_name);
        tvExtraGuests = findViewById(R.id.tv_extra_guests);
        tvGuestBadge = findViewById(R.id.tv_guest_badge);

        tvGameName = findViewById(R.id.tv_game_name);
        tvStatus = findViewById(R.id.tv_game_status);
        tvWinningPrice = findViewById(R.id.tv_winning_price);

        ivHostAvatar = findViewById(R.id.iv_host_avatar);
        ivGuestAvatar = findViewById(R.id.iv_guest_avatar);
    }

    /**
     * Основной метод для заполнения карточки данными.
     */
    public void setGameData(String hostName, String guestName, int extraGuests,
                            String gameName, String status, String winningPrice) {

        tvHostName.setText(hostName);
        tvGuestName.setText(guestName);
        tvGameName.setText(gameName);
        tvWinningPrice.setText(winningPrice);

        // Логика дополнительных гостей
        if (extraGuests > 0) {
            tvExtraGuests.setVisibility(VISIBLE);
            tvExtraGuests.setText("+" + extraGuests);
            tvGuestBadge.setText("Guests");
        } else {
            tvExtraGuests.setVisibility(GONE);
            tvGuestBadge.setText("Guest");
        }

        // Установка статуса и его цвета
        tvStatus.setText(status);
        if ("Open".equalsIgnoreCase(status)) {
            // Розовый
            tvStatus.setTextColor(ContextCompat.getColor(getContext(), R.color.color_primary));
        } else if ("Cancelled".equalsIgnoreCase(status)) {
            // Серый
            tvStatus.setTextColor(Color.parseColor("#BDBDBD"));
        } else if ("Active".equalsIgnoreCase(status)) {
            // Ярко-зеленый
            tvStatus.setTextColor(Color.parseColor("#4CAF50"));
        } else {
            tvStatus.setTextColor(Color.BLACK);
        }
    }
}