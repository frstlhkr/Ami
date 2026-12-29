package com.ami.assistant.delivery;

import O3.b;
import P1.AbstractC0509w;
import S.C0550d;
import S.C0557g0;
import S.T;
import a0.C0619a;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.lifecycle.S;
import androidx.lifecycle.U;
import c.AbstractC0769n;
import c2.d;
import c2.r;
import com.ami.assistant.data.AmiDatabase_Impl;
import d.AbstractC0814c;
import j.AbstractActivityC0940h;
import k1.w;
import p2.i;
import p2.l;
import r1.AbstractC1300a;
import r2.C1308g;
import r2.F;
import r2.q;
import r2.v;
import t2.EnumC1367c;
import y3.AbstractC1785z;
import y3.q0;

/* loaded from: classes.dex */
public final class ReminderCallActivity extends AbstractActivityC0940h {

    /* renamed from: I, reason: collision with root package name */
    public static final /* synthetic */ int f9039I = 0;

    /* renamed from: C, reason: collision with root package name */
    public final C0557g0 f9040C;

    /* renamed from: D, reason: collision with root package name */
    public final C0557g0 f9041D;

    /* renamed from: E, reason: collision with root package name */
    public q0 f9042E;

    /* renamed from: F, reason: collision with root package name */
    public long f9043F;

    /* renamed from: G, reason: collision with root package name */
    public String f9044G;

    /* renamed from: H, reason: collision with root package name */
    public EnumC1367c f9045H;

    public ReminderCallActivity() {
        Boolean bool = Boolean.FALSE;
        T t4 = T.f6538i;
        this.f9040C = C0550d.M(bool, t4);
        this.f9041D = C0550d.M(bool, t4);
        this.f9043F = -1L;
        this.f9044G = "";
        this.f9045H = EnumC1367c.f12251f;
    }

    public static final void v(ReminderCallActivity reminderCallActivity, String str) {
        q0 q0Var = reminderCallActivity.f9042E;
        if (q0Var != null) {
            q0Var.a(null);
        }
        b.H(reminderCallActivity).e().e();
        MediaPlayer mediaPlayer = AbstractC1300a.f11893e;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Throwable th) {
                AbstractC0509w.t(th);
            }
            try {
                mediaPlayer.release();
            } catch (Throwable th2) {
                AbstractC0509w.t(th2);
            }
        }
        AbstractC1300a.f11893e = null;
        AbstractC1785z.s(U.i(reminderCallActivity), null, null, new q(reminderCallActivity, str, null), 3);
    }

    @Override // j.AbstractActivityC0940h, c.AbstractActivityC0767l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractC0769n.a(this);
        F.o(this);
        this.f9043F = getIntent().getLongExtra("id", -1L);
        String stringExtra = getIntent().getStringExtra("msg");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f9044G = stringExtra;
        S s4 = EnumC1367c.f12250e;
        String stringExtra2 = getIntent().getStringExtra("lang");
        s4.getClass();
        this.f9045H = S.f(stringExtra2);
        if (getIntent().getBooleanExtra("answer", false)) {
            w();
        }
        l a4 = b.H(this).a();
        long j2 = this.f9043F;
        a4.getClass();
        r a5 = r.a(1, "SELECT * FROM reminders WHERE id = ?");
        a5.j(1, j2);
        i iVar = new i(a4, a5, 1);
        AbstractC0814c.a(this, new C0619a(1038203066, new v(this, 0, new C1308g(new C1308g(new d((AmiDatabase_Impl) a4.f11561b, new String[]{"reminders"}, iVar, null)), 1)), true));
    }

    @Override // j.AbstractActivityC0940h, android.app.Activity
    public final void onDestroy() {
        if (isFinishing()) {
            b.H(this).e().e();
        }
        super.onDestroy();
    }

    @Override // c.AbstractActivityC0767l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        n3.i.f("intent", intent);
        super.onNewIntent(intent);
        if (!intent.getBooleanExtra("answer", false) || x()) {
            return;
        }
        w();
    }

    public final void w() {
        this.f9040C.setValue(Boolean.TRUE);
        new w(this).f10375b.cancel(null, (((int) (this.f9043F % 1000000)) * 4) + 2);
        q0 q0Var = this.f9042E;
        if (q0Var != null) {
            q0Var.a(null);
        }
        this.f9042E = AbstractC1785z.s(U.i(this), null, null, new r2.w(this, null), 3);
    }

    public final boolean x() {
        return ((Boolean) this.f9040C.getValue()).booleanValue();
    }
}
