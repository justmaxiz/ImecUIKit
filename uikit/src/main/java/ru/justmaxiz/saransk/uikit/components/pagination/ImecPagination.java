package ru.justmaxiz.saransk.uikit.components.pagination;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import ru.justmaxiz.saransk.uikit.R;

/**
 * Pagination
 * Ответственность: Компонент пагинации, предназначен
 * предназначен для отображения статуса экранов-страниц (текущий, остальные);
 * основное использование: экран Onboarding
 * Дата создания: 30-03-2026
 * Автор: Участник № 209327
 */
public class ImecPagination extends FrameLayout {

    private LinearLayout container;
    private int count = 0;

    // Конструкторы
    public ImecPagination(@NonNull Context context) {
        this(context, null);
    }
    public ImecPagination(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }
    public ImecPagination(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    // Инициализация компонента
    private void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_pagination, this, true);
        container = findViewById(R.id.pagination_container);
    }

    // Установка количества страниц
    public void setPageCount(int count) {
        this.count = count;
        container.removeAllViews();

        // Создание count View точек
        for (int i = 0; i < count; i++) {
            View dot = new View(getContext());
            // Установка параметров для View
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    dpToPx(8), dpToPx(8));
            params.setMargins(dpToPx(10), 0, dpToPx(10), 0);
            dot.setLayoutParams(params);
            dot.setBackgroundResource(R.drawable.bg_dot);
            dot.setAlpha(0.35f);
            container.addView(dot);
        }
        if (count > 0) setSelectedPage(0);
    }

    // Установка выбранной страницы
    public void setSelectedPage(int position) {
        // Смена прозрачности для каждой точки
        for (int i = 0; i < count; i++) {
            // Получение необходимого View точки
            View dot = container.getChildAt(i);
            dot.setBackgroundResource(R.drawable.bg_dot);
            // Анимированная смена прозрачности
            if (i == position) {
                dot.animate()
                        .alpha(1.0f)
                        .setDuration(250)
                        .start();
            } else {
                dot.animate()
                        .alpha(0.35f)
                        .setDuration(250)
                        .start();
            }
        }
    }

    // Конвертер dp в px
    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}
