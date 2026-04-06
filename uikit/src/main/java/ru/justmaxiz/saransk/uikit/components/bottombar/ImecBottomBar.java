package ru.justmaxiz.saransk.uikit.components.bottombar;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationBarView;

import ru.justmaxiz.saransk.uikit.R;

/**
 * Компонент нижней навигации.
 * Ответственность: Переключение между основными разделами приложения.
 * Дата создания: 30-03-2026
 * Автор: Участник № 209327
 */
public class ImecBottomBar extends FrameLayout {

    private BottomNavigationView navView;
    private ImageButton fab;

    // Конструкторы
    public ImecBottomBar(@NonNull Context context) {
        this(context, null);
    }
    public ImecBottomBar(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }
    public ImecBottomBar(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    // Инициализация компонента
    private void init(Context context) {
        LayoutInflater.from(context).inflate(R.layout.view_imec_bottom_bar, this, true);
        navView = findViewById(R.id.bottom_navigation);
        fab = findViewById(R.id.fab_schedule);
        setClipChildren(false);
        setClipToPadding(false);

        // Клик по центральной кнопке
        fab.setOnClickListener(v -> {
            if (onScheduleListener != null) {
                onScheduleListener.onClick(v);
                Log.i("UIKit", "Schedule нажат");
            }
        });
    }

    // Слушатель для кнопки календаря
    private OnClickListener onScheduleListener;
    public void setOnScheduleClickListener(OnClickListener l) {
        this.onScheduleListener = l;
    }

    // Слушатель для остальных вкладок
    public void setOnNavigationListener(NavigationBarView.OnItemSelectedListener l) {
        navView.setOnItemSelectedListener(l);
    }

    public BottomNavigationView getStandardNavView() {
        return navView;
    }

    public void clearSelection() {
        if (navView != null && navView.getMenu() != null) {
            // Временно отключаем эксклюзивное выделение
            navView.getMenu().setGroupCheckable(0, true, false);

            // Снимаем выбор со всех пунктов
            for (int i = 0; i < navView.getMenu().size(); i++) {
                navView.getMenu().getItem(i).setChecked(false);
            }

            // Включаем обратно
            navView.getMenu().setGroupCheckable(0, true, true);
        }
    }
}