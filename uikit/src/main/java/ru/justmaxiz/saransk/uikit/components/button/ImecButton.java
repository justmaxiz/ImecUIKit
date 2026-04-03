package ru.justmaxiz.saransk.uikit.components.button;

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
 * Button
 * Ответственность: Компонент Primary кнопки с высоким визуальным приоритетом,
 * предназначен для основных действий
 * Дата создания: 30-03-2026
 * Автор: Участник № 209327
 */
public class ImecButton extends FrameLayout {

    private MaterialButton button;

    // Конструкторы
    public ImecButton(@NonNull Context context) {
        this(context, null);
    }
    public ImecButton(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }
    public ImecButton(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    // Инициализация элемента
    private void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_button, this, true);
        button = findViewById(R.id.imec_button);

        // Установка параметров из аттрибутов
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.ImecButton);

            boolean isEnabled = a.getBoolean(R.styleable.ImecButton_android_enabled, true);
            setEnabled(isEnabled);

            // Поддержка android:text прямо в XML
            String text = a.getString(R.styleable.ImecButton_android_text);
            if (text != null) {
                button.setText(text);
            }
            a.recycle();
        }
    }

    // Для программного использования
    public void setText(String text) {
        if (button != null) button.setText(text);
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
            Log.i("UIKit", "Button нажат");
        }
    }
}