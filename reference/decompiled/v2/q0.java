package v2;

import B3.C0083p;
import android.app.Application;
import androidx.lifecycle.AbstractC0677a;
import com.ami.assistant.AmiApp;
import com.ami.assistant.data.AmiDatabase_Impl;
import java.util.LinkedHashMap;
import m3.InterfaceC1086c;
import n2.C1115c;
import r2.C1308g;
import y2.C1751q;
import y3.AbstractC1785z;
import y3.InterfaceC1761a0;

/* loaded from: classes.dex */
public final class q0 extends AbstractC0677a {

    /* renamed from: b, reason: collision with root package name */
    public final C1115c f13233b;

    /* renamed from: c, reason: collision with root package name */
    public final B3.G f13234c;

    /* renamed from: d, reason: collision with root package name */
    public final B3.G f13235d;

    /* renamed from: e, reason: collision with root package name */
    public final B3.G f13236e;

    /* renamed from: f, reason: collision with root package name */
    public final B3.G f13237f;
    public final B3.a0 g;

    /* renamed from: h, reason: collision with root package name */
    public final B3.G f13238h;

    /* renamed from: i, reason: collision with root package name */
    public final B3.a0 f13239i;

    /* renamed from: j, reason: collision with root package name */
    public final B3.G f13240j;
    public final LinkedHashMap k;
    public final B3.a0 l;

    public q0(Application application) {
        n3.i.f("app", application);
        AmiApp amiApp = AmiApp.f9008e;
        C1115c a4 = P1.x.z().a();
        this.f13233b = a4;
        C0083p c0083p = a4.d().f11606b;
        V1.a k = androidx.lifecycle.U.k(this);
        B3.S s4 = B3.P.f598a;
        this.f13234c = B3.L.m(c0083p, k, s4, null);
        p2.l a5 = a4.a();
        a5.getClass();
        p2.i iVar = new p2.i(a5, c2.r.a(0, "SELECT * FROM reminders WHERE status = 'ACTIVE' ORDER BY COALESCE(snoozeUntil, triggerAt) ASC"), 2);
        C1308g c1308g = new C1308g(new c2.d((AmiDatabase_Impl) a5.f11561b, new String[]{"reminders"}, iVar, null));
        V1.a k4 = androidx.lifecycle.U.k(this);
        a3.v vVar = a3.v.f7629d;
        this.f13235d = B3.L.m(c1308g, k4, s4, vVar);
        p2.l a6 = a4.a();
        a6.getClass();
        p2.i iVar2 = new p2.i(a6, c2.r.a(0, "SELECT * FROM reminders WHERE status = 'FIRED' ORDER BY lastFiredAt DESC"), 3);
        this.f13236e = B3.L.m(new C1308g(new c2.d((AmiDatabase_Impl) a6.f11561b, new String[]{"reminders"}, iVar2, null)), androidx.lifecycle.U.k(this), s4, vVar);
        p2.l a7 = a4.a();
        a7.getClass();
        p2.i iVar3 = new p2.i(a7, c2.r.a(0, "SELECT * FROM history ORDER BY eventAt DESC LIMIT 1000"), 8);
        this.f13237f = B3.L.m(new C1308g(new c2.d((AmiDatabase_Impl) a7.f11561b, new String[]{"history"}, iVar3, null)), androidx.lifecycle.U.k(this), s4, vVar);
        B3.a0 c4 = B3.L.c(null);
        this.g = c4;
        this.f13238h = new B3.G(c4);
        B3.a0 c5 = B3.L.c(a3.w.f7630d);
        this.f13239i = c5;
        this.f13240j = new B3.G(c5);
        this.k = new LinkedHashMap();
        this.l = B3.L.c(0);
    }

    public final void e(C1751q c1751q, String str) {
        n3.i.f("failText", str);
        LinkedHashMap linkedHashMap = this.k;
        String str2 = c1751q.f14679b;
        InterfaceC1761a0 interfaceC1761a0 = (InterfaceC1761a0) linkedHashMap.get(str2);
        if (interfaceC1761a0 == null || !interfaceC1761a0.c()) {
            linkedHashMap.put(str2, AbstractC1785z.s(androidx.lifecycle.U.k(this), null, null, new g0(this, c1751q, str, null), 3));
        }
    }

    public final void f(String str) {
        n3.i.f("m", str);
        B3.a0 a0Var = this.g;
        a0Var.getClass();
        a0Var.l(null, str);
    }

    public final void g(InterfaceC1086c interfaceC1086c) {
        AbstractC1785z.s(androidx.lifecycle.U.k(this), null, null, new p0(this, interfaceC1086c, null), 3);
    }
}
