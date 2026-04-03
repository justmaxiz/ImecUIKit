package ru.justmaxiz.saransk.uikit.components.button;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.button.MaterialButton;

import ru.justmaxiz.saransk.uikit.R;

/**
 * TertiaryButton
 * Ответственность: Компонент кнопки с низким визуальным приоритетом,
 * предназначен для второстепенных действий, чтобы не перегружать интерфейс
 * и не конфликтовать с основной кнопкой Button визуально
 * Дата создания: 30-03-2026
 * Автор: Участник № 209327
 */
public class ImecTertiaryButton extends FrameLayout {

    private MaterialButton button;

    // Конструкторы
    public ImecTertiaryButton(@NonNull Context context) {
        this(context, null);
    }
    public ImecTertiaryButton(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }
    public ImecTertiaryButton(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    // Инициализация элемента
    @SuppressLint("ResourceAsColor")
    private void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_tertiary_button, this, true);
        button = findViewById(R.id.imec_tertiary_button);

        // Установка параметров из аттрибутов
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.ImecTertiaryButton);

            String text = a.getString(R.styleable.ImecTertiaryButton_android_text);
            if (text != null) {
                button.setText(text);
            }

            int textColor = a.getColor(R.styleable.ImecTertiaryButton_android_textColor, R.color.text_primary);
            button.setTextColor(textColor);

            // Поддержка иконки
            int iconRes = a.getResourceId(R.styleable.ImecTertiaryButton_icon, 0);
            if (iconRes != 0) {
                button.setIconResource(iconRes);
            }

            // iconGravity
            int gravity = a.getInt(R.styleable.ImecTertiaryButton_iconGravity, 1);
            button.setIconGravity(gravity);

            int iconPadding = a.getDimensionPixelSize(R.styleable.ImecTertiaryButton_iconPadding, 8);
            button.setIconPadding(iconPadding);

            a.recycle();
        }
    }

    public void setText(String text) {
        if (button != null) button.setText(text);
    }

    public void setIcon(int iconRes) {
        if (button != null) button.setIconResource(iconRes);
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (button != null) button.setEnabled(enabled);
    }

    // Слушатель нажатия
    @Override
    public void setOnClickListener(@Nullable OnClickListener l) {
        if (button != null) {
            button.setOnClickListener(l);
            Log.i("UIKit", "TertiaryButton нажат");
        }
    }
}