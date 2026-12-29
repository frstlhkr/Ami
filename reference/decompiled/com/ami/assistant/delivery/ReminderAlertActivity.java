package com.ami.assistant.delivery;

import O3.b;
import a0.C0619a;
import android.os.Bundle;
import androidx.lifecycle.S;
import androidx.lifecycle.U;
import c.AbstractC0769n;
import c2.d;
import c2.r;
import com.ami.assistant.data.AmiDatabase_Impl;
import d.AbstractC0814c;
import j.AbstractActivityC0940h;
import p2.i;
import p2.l;
import r1.AbstractC1300a;
import r2.C1306e;
import r2.C1308g;
import r2.F;
import r2.o;
import t2.EnumC1367c;
import y3.AbstractC1785z;

/* loaded from: classes.dex */
public final class ReminderAlertActivity extends AbstractActivityC0940h {

    /* renamed from: C, reason: collision with root package name */
    public static final /* synthetic */ int f9038C = 0;

    public static final void v(ReminderAlertActivity reminderAlertActivity, String str, long j2, int i4) {
        reminderAlertActivity.getClass();
        AbstractC1785z.s(U.i(reminderAlertActivity), null, null, new C1306e(reminderAlertActivity, str, j2, i4, null), 3);
    }

    @Override // j.AbstractActivityC0940h, c.AbstractActivityC0767l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i4 = 1;
        super.onCreate(bundle);
        AbstractC0769n.a(this);
        F.o(this);
        long longExtra = getIntent().getLongExtra("id", -1L);
        String stringExtra = getIntent().getStringExtra("msg");
        if (stringExtra == null) {
            stringExtra = "";
        }
        S s4 = EnumC1367c.f12250e;
        String stringExtra2 = getIntent().getStringExtra("lang");
        s4.getClass();
        EnumC1367c f4 = S.f(stringExtra2);
        if (bundle == null && getIntent().getBooleanExtra("speak", false)) {
            boolean z4 = SpeakService.g;
            if (!SpeakService.g) {
                AbstractC1300a.J(this, longExtra, stringExtra, f4, null);
            }
        }
        l a4 = b.H(this).a();
        a4.getClass();
        r a5 = r.a(1, "SELECT * FROM reminders WHERE id = ?");
        a5.j(1, longExtra);
        i iVar = new i(a4, a5, i4);
        AbstractC0814c.a(this, new C0619a(-1202743366, new o(this, new C1308g(new C1308g(new d((AmiDatabase_Impl) a4.f11561b, new String[]{"reminders"}, iVar, null)), 0), longExtra, stringExtra, f4), true));
    }
}
