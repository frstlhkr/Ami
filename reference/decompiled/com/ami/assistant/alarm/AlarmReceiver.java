package com.ami.assistant.alarm;

import P1.AbstractC0509w;
import Z2.k;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import n3.i;
import o2.a;
import o2.b;
import s2.EnumC1317a;
import y3.AbstractC1785z;

/* loaded from: classes.dex */
public final class AlarmReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object t4;
        i.f("context", context);
        i.f("intent", intent);
        if (i.a(intent.getAction(), "com.ami.assistant.action.FIRE")) {
            long longExtra = intent.getLongExtra("id", -1L);
            try {
                String stringExtra = intent.getStringExtra("kind");
                if (stringExtra == null) {
                    stringExtra = "MAIN";
                }
                t4 = EnumC1317a.valueOf(stringExtra);
            } catch (Throwable th) {
                t4 = AbstractC0509w.t(th);
            }
            Object obj = EnumC1317a.f11994d;
            if (t4 instanceof k) {
                t4 = obj;
            }
            EnumC1317a enumC1317a = (EnumC1317a) t4;
            long longExtra2 = intent.getLongExtra("at", 0L);
            if (longExtra < 0) {
                return;
            }
            AbstractC1785z.s(b.f11448a, null, null, new a(context, longExtra, enumC1317a, longExtra2, goAsync(), null), 3);
        }
    }
}
