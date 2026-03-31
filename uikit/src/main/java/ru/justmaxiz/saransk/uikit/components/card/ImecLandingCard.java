package ru.justmaxiz.saransk.uikit.components.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.card.MaterialCardView;

import ru.justmaxiz.saransk.uikit.R;

/**
 * Landing Card
 * Ответственность: Компонент Dashboard карточки с высоким визуальным приоритетом,
 * предназначен для переходов на другие экраны
 * Дата создания: 30-03-2026
 * Автор: Участник № 209327
 */
public class ImecLandingCard extends FrameLayout {

    private TextView title, subtitle;
    private ImageView image;
    private MaterialCardView cardRoot;

    // Конструкторы
    public ImecLandingCard(@NonNull Context context) {
        this(context, null);
    }
    public ImecLandingCard(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }
    public ImecLandingCard(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    // Инициализация компонента
    private void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_landing_card, this, true);
        title = findViewById(R.id.landing_title);
        subtitle = findViewById(R.id.landing_subtitle);
        image = findViewById(R.id.landing_image);
        cardRoot = findViewById(R.id.landing_card_root);

        // Установка параметров из аттрибутов
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.ImecLandingCard);

            String titleText = a.getString(R.styleable.ImecLandingCard_landing_title);
            if (title != null) title.setText(titleText);

            String subtitleText = a.getString(R.styleable.ImecLandingCard_landing_subtitle);
            if (subtitle != null) subtitle.setText(subtitleText);

            int imageRes = a.getResourceId(R.styleable.ImecLandingCard_landing_image, 0);
            if (image != null) image.setImageResource(imageRes);

            a.recycle();
        }
    }

    // Слушатель нажатия
    @Override
    public void setOnClickListener(@Nullable OnClickListener l) {
        if (cardRoot != null) cardRoot.setOnClickListener(l);
        Log.i("UIKit", "LandingCard нажат");
    }
}
