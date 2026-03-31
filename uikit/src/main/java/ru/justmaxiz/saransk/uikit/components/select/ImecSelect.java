package ru.justmaxiz.saransk.uikit.components.select;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import ru.justmaxiz.saransk.uikit.R;

/**
 * Select
 * Ответственность: Компонент выбора, предназначен для получения данных от пользователя,
 * преимущественно используется для выбора даты и времени, лоигка работы (слушатель нажатий)
 * устанавливается при использовании компонента; реализована анимация открытия/закрытия
 * Дата создания: 30-03-2026
 * Автор: Участник № 209327
 */
public class ImecSelect extends FrameLayout {

    private TextView labelTv, valueTv;
    private ImageView dropdown;
    private View clickableArea;
    private boolean isExpanded = false;

    // Конструкторы
    public ImecSelect(@NonNull Context context) {
        this(context, null);
    }
    public ImecSelect(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }
    public ImecSelect(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    // Инициализация компонента
    private void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_select, this, true);
        labelTv = findViewById(R.id.select_label);
        valueTv = findViewById(R.id.select_value_text);
        clickableArea = findViewById(R.id.select_clickable_area);
        dropdown = findViewById(R.id.select_dropdown);

        // Установка параметров из аттрибутов
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.ImecSelect);

            // Установка текста и отображение оглавления селекта
            String label = a.getString(R.styleable.ImecSelect_select_label);
            if (label != null) {
                labelTv.setText(label);
                labelTv.setVisibility(VISIBLE);
            }

            // Установка текущего текста селекта
            String hint = a.getString(R.styleable.ImecSelect_select_hint);
            if (hint != null) valueTv.setText(hint);

            a.recycle();
        }

        // Установка слушателя нажатий
        clickableArea.setOnClickListener(v -> {
            setExpanded(!isExpanded);

            // Вызываем внешний клик, если он был установлен
            if (externalClickListener != null) {
                externalClickListener.onClick(this);
                Log.i("UIKit", "Select нажат");
            }
        });
    }

    private OnClickListener externalClickListener;

    // Анимация стрелки dropdown
    public void setExpanded(boolean expanded) {
        if (isExpanded == expanded) return;
        this.isExpanded = expanded;

        float rotationAngle = expanded ? 180F : 0F;
        dropdown.animate().
                rotation(rotationAngle)
                .setDuration(200)
                .start();
    }

    // Метод для обновления текста после выбора даты/времени
    public void setValue(String value) {
        valueTv.setText(value);
        setExpanded(false);
    }

    @Override
    public void setOnClickListener(@Nullable OnClickListener l) {
        // Пробрасываем клик на внутреннюю область
        this.externalClickListener = l;
    }
}