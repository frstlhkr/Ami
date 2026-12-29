package r2;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.lifecycle.S;
import com.ami.assistant.R;
import com.ami.assistant.alarm.ReminderActionReceiver;
import com.ami.assistant.delivery.SpeakService;
import com.ami.assistant.ui.MainActivity;
import com.ami.assistant.voice.WakeWordService;

/* renamed from: r2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1304c {

    /* renamed from: a, reason: collision with root package name */
    public static final C1304c f11920a = new C1304c();

    public static boolean a(Context context) {
        n3.i.f("context", context);
        return (Build.VERSION.SDK_INT < 33 || O3.b.s(context, "android.permission.POST_NOTIFICATIONS") == 0) && k1.r.a(new k1.w(context).f10375b);
    }

    public static Notification d(WakeWordService wakeWordService, String str, PendingIntent pendingIntent) {
        n3.i.f("stopIntent", pendingIntent);
        k1.i iVar = new k1.i(wakeWordService, "listening_v1");
        iVar.f10353q.icon = R.drawable.ic_stat_ami;
        iVar.f10344e = k1.i.c(wakeWordService.getString(R.string.listening_title));
        iVar.f10345f = k1.i.c(str);
        iVar.d(2);
        iVar.f10354r = true;
        iVar.g = f(wakeWordService, 9001, "voice");
        iVar.a(wakeWordService.getString(R.string.action_stop_listening), pendingIntent);
        Notification b4 = iVar.b();
        n3.i.e("build(...)", b4);
        return b4;
    }

    public static PendingIntent f(Context context, int i4, String str) {
        Intent addFlags = new Intent(context, (Class<?>) MainActivity.class).addFlags(335544320);
        n3.i.e("addFlags(...)", addFlags);
        addFlags.putExtra("route", str);
        PendingIntent activity = PendingIntent.getActivity(context, i4, addFlags, 201326592);
        n3.i.e("getActivity(...)", activity);
        return activity;
    }

    public static void g(Context context, int i4, Notification notification) {
        if (a(context)) {
            try {
                new k1.w(context).a(i4, notification);
            } catch (SecurityException unused) {
            }
        }
    }

    public static int h(long j2) {
        return (((int) (j2 % 1000000)) * 4) + 1;
    }

    public static void i(Context context, p2.e eVar, String str, boolean z4, Intent intent, boolean z5, Intent intent2, int i4) {
        PendingIntent f4;
        boolean z6 = false;
        if ((i4 & 16) != 0) {
            intent = null;
        }
        if ((i4 & 32) != 0) {
            z5 = false;
        }
        if ((i4 & 64) != 0) {
            intent2 = null;
        }
        n3.i.f("context", context);
        n3.i.f("r", eVar);
        n3.i.f("message", str);
        k1.i iVar = new k1.i(context, z4 ? "reminders_silent_v1" : "reminders_v1");
        Notification notification = iVar.f10353q;
        notification.icon = R.drawable.ic_stat_ami;
        iVar.f10344e = k1.i.c(context.getString(z5 ? R.string.notif_missed_title : R.string.notif_reminder_title));
        String str2 = eVar.f11531b;
        iVar.f10345f = k1.i.c(str2);
        J.u uVar = new J.u(27, z6);
        if (z5) {
            str = str2;
        }
        uVar.f2720e = k1.i.c(str);
        iVar.e(uVar);
        iVar.f10347i = 1;
        iVar.l = z5 ? "reminder" : "alarm";
        iVar.d(16);
        long j2 = eVar.f11530a;
        if (intent == null || (f4 = PendingIntent.getActivity(context, h(j2), intent, 201326592)) == null) {
            f4 = f(context, h(j2), "reminders");
        }
        iVar.g = f4;
        S s4 = ReminderActionReceiver.f9010a;
        notification.deleteIntent = S.i(context, "com.ami.assistant.action.DISMISS", j2, 0);
        if (intent2 != null) {
            iVar.a(context.getString(R.string.action_play), PendingIntent.getForegroundService(context, h(j2) + 3, intent2, 201326592));
        }
        iVar.a(context.getString(R.string.action_done), S.i(context, "com.ami.assistant.action.DONE", j2, 0));
        iVar.a(context.getString(R.string.action_snooze), S.i(context, "com.ami.assistant.action.SNOOZE", j2, 0));
        iVar.a(context.getString(R.string.action_open), f(context, h(j2) + 1, "reminders"));
        if (intent != null && !z5) {
            iVar.f10346h = PendingIntent.getActivity(context, h(j2) + 2, intent, 201326592);
            iVar.d(128);
        }
        int h4 = h(j2);
        Notification b4 = iVar.b();
        n3.i.e("build(...)", b4);
        g(context, h4, b4);
    }

    public static void j(Context context) {
        n3.i.f("context", context);
        Intent addFlags = new Intent(context, (Class<?>) MainActivity.class).putExtra("resume_listening", true).addFlags(335544320);
        n3.i.e("addFlags(...)", addFlags);
        k1.i iVar = new k1.i(context, "status_v1");
        iVar.f10353q.icon = R.drawable.ic_stat_ami;
        iVar.f10344e = k1.i.c(context.getString(R.string.resume_listening_title));
        iVar.f10345f = k1.i.c(context.getString(R.string.resume_listening_text));
        iVar.d(16);
        iVar.g = PendingIntent.getActivity(context, 9003, addFlags, 201326592);
        Notification b4 = iVar.b();
        n3.i.e("build(...)", b4);
        g(context, 9003, b4);
    }

    public static Notification k(SpeakService speakService, long j2, String str) {
        k1.i iVar = new k1.i(speakService, "speaking_v1");
        iVar.f10353q.icon = R.drawable.ic_stat_ami;
        iVar.f10344e = k1.i.c(speakService.getString(R.string.speaking_title));
        iVar.f10345f = k1.i.c(str);
        iVar.d(2);
        iVar.f10354r = true;
        iVar.g = f(speakService, 9002, "reminders");
        String string = speakService.getString(R.string.action_done);
        S s4 = ReminderActionReceiver.f9010a;
        iVar.a(string, S.i(speakService, "com.ami.assistant.action.DONE", j2, 0));
        iVar.a(speakService.getString(R.string.action_snooze), S.i(speakService, "com.ami.assistant.action.SNOOZE", j2, 0));
        iVar.a(speakService.getString(R.string.action_stop), S.i(speakService, "com.ami.assistant.action.DISMISS", j2, 0));
        Notification b4 = iVar.b();
        n3.i.e("build(...)", b4);
        return b4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(android.content.Context r24, s2.b r25, f3.AbstractC0864c r26) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.C1304c.b(android.content.Context, s2.b, f3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(android.content.Context r11, s2.b r12, f3.AbstractC0864c r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof r2.y
            if (r0 == 0) goto L13
            r0 = r13
            r2.y r0 = (r2.y) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            r2.y r0 = new r2.y
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f11977i
            e3.a r1 = e3.a.f9717d
            int r2 = r0.k
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            s2.b r12 = r0.f11976h
            android.content.Context r11 = r0.g
            P1.AbstractC0509w.c0(r13)
        L2a:
            r2 = r11
            goto L46
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            P1.AbstractC0509w.c0(r13)
            p2.e r13 = r12.f11997a
            r0.g = r11
            r0.f11976h = r12
            r0.k = r3
            java.io.Serializable r13 = r10.e(r11, r13, r0)
            if (r13 != r1) goto L2a
            return r1
        L46:
            Z2.i r13 = (Z2.i) r13
            java.lang.Object r11 = r13.f7492d
            r4 = r11
            java.lang.String r4 = (java.lang.String) r4
            p2.e r3 = r12.f11997a
            r7 = 1
            r8 = 0
            r5 = 0
            r6 = 0
            r9 = 80
            i(r2, r3, r4, r5, r6, r7, r8, r9)
            Z2.y r11 = Z2.y.f7513a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.C1304c.c(android.content.Context, s2.b, f3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.io.Serializable e(android.content.Context r5, p2.e r6, f3.AbstractC0864c r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof r2.z
            if (r0 == 0) goto L13
            r0 = r7
            r2.z r0 = (r2.z) r0
            int r1 = r0.f11981j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11981j = r1
            goto L18
        L13:
            r2.z r0 = new r2.z
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f11979h
            e3.a r1 = e3.a.f9717d
            int r2 = r0.f11981j
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p2.e r6 = r0.g
            P1.AbstractC0509w.c0(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            P1.AbstractC0509w.c0(r7)
            n2.c r5 = O3.b.H(r5)
            p2.p r5 = r5.d()
            r0.g = r6
            r0.f11981j = r3
            B3.p r5 = r5.f11606b
            java.lang.Object r7 = B3.L.k(r5, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            p2.b r7 = (p2.b) r7
            t2.c r5 = r7.f11499c
            if (r5 != 0) goto L5d
            r6.getClass()
            androidx.lifecycle.S r5 = t2.EnumC1367c.f12250e
            r5.getClass()
            java.lang.String r5 = r6.f11540n
            t2.c r5 = androidx.lifecycle.S.f(r5)
        L5d:
            boolean r0 = r6.d()
            if (r0 == 0) goto L82
            int r6 = r5.ordinal()
            if (r6 == 0) goto L7a
            if (r6 == r3) goto L77
            r7 = 2
            if (r6 != r7) goto L71
            java.lang.String r6 = "أهلاً يا صديقي! هذا هو التذكير الذي سجّلته بصوتك."
            goto L7c
        L71:
            D3.z r5 = new D3.z
            r5.<init>()
            throw r5
        L77:
            java.lang.String r6 = "Coucou ! Voici le rappel que tu as enregistré toi-même."
            goto L7c
        L7a:
            java.lang.String r6 = "Hey buddy! Here's the reminder you recorded for yourself."
        L7c:
            Z2.i r7 = new Z2.i
            r7.<init>(r6, r5)
            return r7
        L82:
            java.util.List r0 = u2.O.f12678a
            java.lang.String r0 = r7.f11488B
            boolean r1 = v3.n.a0(r0)
            if (r1 == 0) goto L8d
            r0 = 0
        L8d:
            q3.c r1 = q3.d.f11640d
            java.lang.String r6 = r6.f11531b
            u2.Z r7 = r7.f11487A
            java.lang.String r6 = u2.O.b(r6, r5, r7, r0, r1)
            Z2.i r7 = new Z2.i
            r7.<init>(r6, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.C1304c.e(android.content.Context, p2.e, f3.c):java.io.Serializable");
    }
}
