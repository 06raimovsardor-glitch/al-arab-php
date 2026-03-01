package com.alarab.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.alarab.models.*;

@Database(entities = {
    User.class,
    Unit.class,
    Book.class,
    Lesson.class,
    UserProgress.class,
    Quiz.class,
    QuizAnswer.class
}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    
    private static volatile AppDatabase INSTANCE;
    
    public abstract UserDao userDao();
    public abstract UnitDao unitDao();
    public abstract BookDao bookDao();
    public abstract LessonDao lessonDao();
    public abstract UserProgressDao userProgressDao();
    public abstract QuizDao quizDao();
    
    public static AppDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                        context.getApplicationContext(),
                        AppDatabase.class,
                        "al_arab_database"
                    ).createFromAsset("databases/al_arab_preloaded.db")
                     .build();
                }
            }
        }
        return INSTANCE;
    }
}