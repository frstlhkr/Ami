package com.ami.assistant;

import O3.b;
import O3.l;
import P1.AbstractC0509w;
import a3.AbstractC0645n;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import java.io.File;
import java.lang.Thread;
import k3.AbstractC1008i;
import n2.C1113a;
import n2.C1115c;
import n3.i;
import y3.AbstractC1785z;

/* loaded from: classes.dex */
public final class AmiApp extends Application {

    /* renamed from: e, reason: collision with root package name */
    public static AmiApp f9008e;

    /* renamed from: d, reason: collision with root package name */
    public C1115c f9009d;

    public final C1115c a() {
        C1115c c1115c = this.f9009d;
        if (c1115c != null) {
            return c1115c;
        }
        i.i("graph");
        throw null;
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        f9008e = this;
        final Context applicationContext = getApplicationContext();
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: n2.d
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                Context context = applicationContext;
                try {
                    File file = new File(context.getFilesDir(), "last_crash.txt");
                    String name = thread.getName();
                    i.e("getName(...)", name);
                    i.c(th);
                    AbstractC1008i.Y(file, l.X(context, name, th));
                } catch (Throwable th2) {
                    AbstractC0509w.t(th2);
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            }
        });
        this.f9009d = new C1115c(this);
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        AudioAttributes build = new AudioAttributes.Builder().setUsage(10).setContentType(4).build();
        AudioAttributes build2 = new AudioAttributes.Builder().setUsage(6).setContentType(4).build();
        NotificationChannel notificationChannel = new NotificationChannel("reminders_v1", getString(R.string.channel_reminders), 4);
        notificationChannel.setSound(RingtoneManager.getDefaultUri(2), build);
        notificationChannel.enableVibration(true);
        notificationChannel.setBypassDnd(false);
        NotificationChannel notificationChannel2 = new NotificationChannel("reminders_silent_v1", getString(R.string.channel_reminders_silent), 4);
        notificationChannel2.setSound(null, null);
        notificationChannel2.enableVibration(true);
        NotificationChannel notificationChannel3 = new NotificationChannel("reminder_calls_v1", getString(R.string.channel_calls), 4);
        notificationChannel3.setSound(RingtoneManager.getDefaultUri(1), build2);
        notificationChannel3.enableVibration(true);
        notificationChannel3.setVibrationPattern(new long[]{0, 800, 600, 800, 600, 800});
        NotificationChannel notificationChannel4 = new NotificationChannel("listening_v1", getString(R.string.channel_listening), 2);
        notificationChannel4.setSound(null, null);
        notificationChannel4.setShowBadge(false);
        NotificationChannel notificationChannel5 = new NotificationChannel("speaking_v1", getString(R.string.channel_speaking), 2);
        notificationChannel5.setSound(null, null);
        notificationChannel5.setShowBadge(false);
        notificationManager.createNotificationChannels(AbstractC0645n.f0(notificationChannel, notificationChannel2, notificationChannel3, notificationChannel4, notificationChannel5, new NotificationChannel("status_v1", getString(R.string.channel_status), 3)));
        try {
            b.l(this);
        } catch (Throwable th) {
            AbstractC0509w.t(th);
        }
        C1115c a4 = a();
        AbstractC1785z.s(a4.f11025b, null, null, new C1113a(this, null), 3);
    }
}
