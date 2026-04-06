package ru.justmaxiz.saransk.uikit.components.checkbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.checkbox.MaterialCheckBox;

import ru.justmaxiz.saransk.uikit.R;

/**
 * Checkbox
 * Ответственность: Компонент чекбокса
 * Дата создания: 30-03-2026
 * Автор: Участник № 209327
 */
public class ImecCheckbox extends FrameLayout {

    private MaterialCheckBox checkBox;

    // Конструкторы
    public ImecCheckbox(@NonNull Context context) {
        this(context, null);
    }
    public ImecCheckbox(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }
    public ImecCheckbox(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    // Инициализация компонента
    private void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_checkbox, this, true);
        checkBox = findViewById(R.id.imec_checkbox);

        // Установка параметров из аттрибутов
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.ImecCheckbox);

            boolean checked = a.getBoolean(R.styleable.ImecCheckbox_android_checked, false);
            checkBox.setChecked(checked);

            String text = a.getString(R.styleable.ImecCheckbox_android_text);
            checkBox.setText(text);

            a.recycle();
        }
    }

    public void setChecked(boolean checked) {
        if (checkBox != null) {
            checkBox.setChecked(checked);
        }
    }

    public boolean isChecked() {
        return checkBox != null && checkBox.isChecked();
    }

    public MaterialCheckBox getCheckBox() {
        return checkBox;
    }
}
