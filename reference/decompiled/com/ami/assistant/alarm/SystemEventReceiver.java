package com.ami.assistant.alarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import n3.i;
import o2.b;
import o2.f;
import y3.AbstractC1785z;

/* loaded from: classes.dex */
public final class SystemEventReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        i.f("context", context);
        i.f("intent", intent);
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        AbstractC1785z.s(b.f11448a, null, null, new f(context, action, intent, goAsync(), null), 3);
    }
}
