package o2;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.ami.assistant.alarm.AlarmReceiver;
import com.ami.assistant.ui.MainActivity;
import n3.i;
import s2.EnumC1317a;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11449a;

    /* renamed from: b, reason: collision with root package name */
    public final AlarmManager f11450b;

    public c(Context context) {
        this.f11449a = context;
        this.f11450b = (AlarmManager) context.getSystemService(AlarmManager.class);
    }

    public static int c(long j2, EnumC1317a enumC1317a) {
        return (int) (((j2 * 2) + enumC1317a.ordinal()) % Integer.MAX_VALUE);
    }

    public final void a(long j2, EnumC1317a enumC1317a) {
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f11449a, c(j2, enumC1317a), b(j2, enumC1317a, 0L), 603979776);
        if (broadcast == null) {
            return;
        }
        this.f11450b.cancel(broadcast);
        broadcast.cancel();
    }

    public final Intent b(long j2, EnumC1317a enumC1317a, long j4) {
        Intent putExtra = new Intent(this.f11449a, (Class<?>) AlarmReceiver.class).setAction("com.ami.assistant.action.FIRE").setData(Uri.parse("ami://reminder/" + j2 + "/" + enumC1317a.name())).putExtra("id", j2).putExtra("kind", enumC1317a.name()).putExtra("at", j4);
        i.e("putExtra(...)", putExtra);
        return putExtra;
    }

    public final void d(long j2, EnumC1317a enumC1317a, long j4) {
        AlarmManager alarmManager = this.f11450b;
        int c4 = c(j2, enumC1317a);
        Intent b4 = b(j2, enumC1317a, j4);
        Context context = this.f11449a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, c4, b4, 201326592);
        try {
            if (Build.VERSION.SDK_INT >= 31 ? alarmManager.canScheduleExactAlarms() : true) {
                alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j4, PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class), 201326592)), broadcast);
            } else {
                alarmManager.setAndAllowWhileIdle(0, j4, broadcast);
            }
        } catch (SecurityException e4) {
            Log.w("AmiAlarms", "Exact alarm refused, using inexact alarm", e4);
            alarmManager.setAndAllowWhileIdle(0, j4, broadcast);
        }
    }
}
