package ru.justmaxiz.saransk.uikit.components.timer;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Locale;

import ru.justmaxiz.saransk.uikit.R;

/**
 * Timer
 * Ответственность: Компонент таймера, предназначен для отсчета времени,
 * включает в себя логику работы, а также интерфейс слушателя при завершении
 * отсчёта
 * Дата создания: 30-03-2026
 * Автор: Участник № 209327
 */
public class ImecTimer extends FrameLayout {

    private TextView title, value;
    private CountDownTimer timer;
    private OnTimerFinishedListener listener;

    // Интерфейс слушателя окончания отсчёта таймера
    public interface OnTimerFinishedListener {
        void onFinished();
    }

    // Установка слушателя
    public void setOnTimerFinishedListener(OnTimerFinishedListener listener) {
        this.listener = listener;
    }

    // Конструкторы
    public ImecTimer(@NonNull Context context) {
        this(context, null);
    }
    public ImecTimer(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }
    public ImecTimer(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    // Инициализация компонента
    private void init(Context context, AttributeSet attrs) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_timer, this, true);
        title = findViewById(R.id.timer_title);
        value = findViewById(R.id.timer_count);

        // Установка параметров из аттрибутов
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.ImecTimer);
            String title = a.getString(R.styleable.ImecTimer_title_text);
            if (title != null) this.title.setText(title);

            int initialSeconds = a.getInt(R.styleable.ImecTimer_initial_seconds, 0);
            updateText(initialSeconds);

            a.recycle();
        }
    }

    // Запуск отсчета таймера
    public void start(int seconds) {
        if (timer != null) timer.cancel();

        // Использование встроенного в Android класса CountDownTimer
        timer = new CountDownTimer(seconds * 1000L, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                updateText((int) (millisUntilFinished / 1000));
            }

            @Override
            public void onFinish() {
                updateText(0);
                if (listener != null) listener.onFinished();
            }
        }.start();
    }

    // Остановка таймера
    public void stop() {
        if (timer != null) timer.cancel();
    }

    // Обновление текста таймера
    private void updateText(int initialSeconds) {
        int minutes = initialSeconds / 60;
        int seconds = initialSeconds % 60;

        value.setText(String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds));
    }


}
