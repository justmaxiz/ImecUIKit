package ru.justmaxiz.saransk.uikit.components.input;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import ru.justmaxiz.saransk.uikit.R;

/**
 * Input
 * Ответственность: Компонент для ввода текста,
 * предназначен для получения данных от пользователя
 * Дата создания: 30-03-2026
 * Автор: Участник № 209327
 */
public class ImecInput extends FrameLayout {

    private TextInputEditText editText;

    // Конструкторы
    public ImecInput(@NonNull Context context) {
        this(context, null);
    }
    public ImecInput(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }
    public ImecInput(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    // Инициализация компонента
    private void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_input, this, true);
        editText = findViewById(R.id.imec_edit_text);

        // Установка параметров из аттрибутов
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.ImecInput);

            String hint = a.getString(R.styleable.ImecInput_android_hint);
            if (hint != null) editText.setHint(hint);

            int maxLines = a.getInt(R.styleable.ImecInput_android_maxLines, 1);
            editText.setMaxLines(maxLines);
            editText.setSingleLine(maxLines == 1);

            a.recycle();
        }
    }

    public void setText(String text) {
        if (editText != null) editText.setText(text);
    }

    public String getText() {
        if (editText != null) return editText.getText().toString();
        return "";
    }

    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (editText != null) editText.setEnabled(enabled);
    }

    public TextInputEditText getEditText() {
        return editText;
    }
}
