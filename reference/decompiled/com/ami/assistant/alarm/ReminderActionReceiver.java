package com.ami.assistant.alarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.S;
import n3.i;
import o2.b;
import o2.e;
import y3.AbstractC1785z;

/* loaded from: classes.dex */
public final class ReminderActionReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final S f9010a = new S(14);

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        i.f("context", context);
        i.f("intent", intent);
        long longExtra = intent.getLongExtra("id", -1L);
        if (longExtra >= 0 && (action = intent.getAction()) != null) {
            AbstractC1785z.s(b.f11448a, null, null, new e(context, action, longExtra, intent.getIntExtra("minutes", 0), goAsync(), null), 3);
        }
    }
}
