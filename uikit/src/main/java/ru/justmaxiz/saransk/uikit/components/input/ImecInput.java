package ru.justmaxiz.saransk.uikit.components.input;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.InputType;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;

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

    TextView tvError;
    private TextInputEditText editText;
    private TextInputLayout textInputLayout;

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
        textInputLayout = findViewById(R.id.input_layout);
        tvError = findViewById(R.id.tv_error_message);

        // Установка параметров из аттрибутов
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.ImecInput);

            String hint = a.getString(R.styleable.ImecInput_android_hint);
            if (hint != null) editText.setHint(hint);

            int maxLines = a.getInt(R.styleable.ImecInput_android_maxLines, 1);
            editText.setMaxLines(maxLines);
            editText.setSingleLine(maxLines == 1);

            int inputType = a.getInt(R.styleable.ImecInput_inputType, 0);
            applyInputType(textInputLayout, editText, inputType);

            a.recycle();
        }
    }

    @SuppressLint("ResourceAsColor")
    private void applyInputType(TextInputLayout layout, TextInputEditText editText, int type) {
        switch (type) {
            case 1: // password
                // Устанавливаем тип ввода "пароль"
                editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                // Включаем встроенную кнопку показа/скрытия пароля (глазик)
                layout.setEndIconMode(TextInputLayout.END_ICON_PASSWORD_TOGGLE);
                // Можно задать свой глазик, если есть в drawable
                layout.setEndIconDrawable(R.drawable.ic_eye);
                layout.setEndIconTintList(ColorStateList.valueOf(R.color.color_black));
                break;
            case 2: // email
                editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
                break;
            case 3: // phone
                editText.setInputType(InputType.TYPE_CLASS_PHONE);
                break;
            default: // text
                editText.setInputType(InputType.TYPE_CLASS_TEXT);
                layout.setEndIconMode(TextInputLayout.END_ICON_NONE);
                break;
        }
    }

    public void setText(String text) {
        if (editText != null) editText.setText(text);
    }

    public void setError(@Nullable CharSequence error) {
        if (error != null && error.length() > 0) {
            tvError.setText(error);
            tvError.setVisibility(TextView.VISIBLE);

            Log.d("ImecInput", "[ImecInput]: Валидация — Отображена ошибка: " + error);
        } else {
            tvError.setVisibility(TextView.GONE);
            tvError.setText("");
            Log.d("ImecInput", "[ImecInput]: Валидация — Ошибка очищена");
        }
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
