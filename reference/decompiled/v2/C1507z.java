package v2;

import B3.C0069b;
import P1.AbstractC0509w;
import android.app.Application;
import android.media.ToneGenerator;
import androidx.lifecycle.AbstractC0677a;
import com.ami.assistant.AmiApp;
import com.ami.assistant.voice.WakeWordService;
import n2.C1115c;
import t2.EnumC1365a;
import t2.EnumC1367c;
import u2.C1435p;
import y2.C1740f;
import y2.InterfaceC1755v;
import y3.AbstractC1785z;

/* renamed from: v2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1507z extends AbstractC0677a {

    /* renamed from: b, reason: collision with root package name */
    public final C1115c f13264b;

    /* renamed from: c, reason: collision with root package name */
    public C1435p f13265c;

    /* renamed from: d, reason: collision with root package name */
    public final C.v f13266d;

    /* renamed from: e, reason: collision with root package name */
    public final B3.a0 f13267e;

    /* renamed from: f, reason: collision with root package name */
    public final B3.G f13268f;
    public final B3.a0 g;

    /* renamed from: h, reason: collision with root package name */
    public final B3.G f13269h;

    /* renamed from: i, reason: collision with root package name */
    public final B3.a0 f13270i;

    /* renamed from: j, reason: collision with root package name */
    public final B3.G f13271j;
    public final B3.a0 k;
    public final B3.G l;

    /* renamed from: m, reason: collision with root package name */
    public final B3.a0 f13272m;

    /* renamed from: n, reason: collision with root package name */
    public final B3.G f13273n;

    /* renamed from: o, reason: collision with root package name */
    public final B3.a0 f13274o;

    /* renamed from: p, reason: collision with root package name */
    public final B3.a0 f13275p;

    /* renamed from: q, reason: collision with root package name */
    public final B3.G f13276q;

    /* renamed from: r, reason: collision with root package name */
    public final A3.c f13277r;

    /* renamed from: s, reason: collision with root package name */
    public final C0069b f13278s;

    /* renamed from: t, reason: collision with root package name */
    public y3.q0 f13279t;

    /* renamed from: u, reason: collision with root package name */
    public InterfaceC1755v f13280u;

    /* renamed from: v, reason: collision with root package name */
    public EnumC1367c f13281v;

    /* JADX WARN: Multi-variable type inference failed */
    public C1507z(Application application) {
        n3.i.f("app", application);
        AmiApp amiApp = AmiApp.f9008e;
        C1115c a4 = P1.x.z().a();
        this.f13264b = a4;
        EnumC1367c enumC1367c = EnumC1367c.f12251f;
        this.f13265c = new C1435p(enumC1367c, null, EnumC1365a.g, false, true, false, new u2.P(null, null, null, null));
        this.f13266d = new C.v((C1740f) a4.f11031i.getValue(), new r(this, 0), new L3.n(6));
        B3.a0 c4 = B3.L.c(EnumC1499q.f13229d);
        this.f13267e = c4;
        this.f13268f = new B3.G(c4);
        B3.a0 c5 = B3.L.c("");
        this.g = c5;
        this.f13269h = new B3.G(c5);
        B3.a0 c6 = B3.L.c(Float.valueOf(0.0f));
        this.f13270i = c6;
        this.f13271j = new B3.G(c6);
        B3.a0 c7 = B3.L.c(a3.v.f7629d);
        this.k = c7;
        this.l = new B3.G(c7);
        B3.a0 c8 = B3.L.c(null);
        this.f13272m = c8;
        this.f13273n = new B3.G(c8);
        this.f13274o = B3.L.c(Boolean.TRUE);
        B3.a0 c9 = B3.L.c(null);
        this.f13275p = c9;
        this.f13276q = new B3.G(c9);
        A3.c a5 = A3.j.a(-1, 6, null);
        this.f13277r = a5;
        this.f13278s = new C0069b(a5, 0 == true ? 1 : 0);
        this.f13281v = enumC1367c;
    }

    public static final void e(C1507z c1507z) {
        c1507z.getClass();
        try {
            ToneGenerator toneGenerator = new ToneGenerator(3, 70);
            toneGenerator.startTone(24, 120);
            AbstractC1785z.s(androidx.lifecycle.U.k(c1507z), null, null, new C1500s(toneGenerator, null), 3);
        } catch (Throwable th) {
            AbstractC0509w.t(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(v2.C1507z r11, java.lang.String r12, f3.AbstractC0864c r13) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.C1507z.f(v2.z, java.lang.String, f3.c):java.lang.Object");
    }

    @Override // androidx.lifecycle.a0
    public final void d() {
        h();
    }

    public final void g() {
        y3.q0 q0Var = this.f13279t;
        if (q0Var != null) {
            q0Var.a(null);
        }
        this.f13279t = AbstractC1785z.s(androidx.lifecycle.U.k(this), null, null, new C1502u(this, null), 3);
    }

    public final void h() {
        y3.q0 q0Var = this.f13279t;
        if (q0Var != null) {
            q0Var.a(null);
        }
        InterfaceC1755v interfaceC1755v = this.f13280u;
        if (interfaceC1755v != null) {
            interfaceC1755v.cancel();
        }
        this.f13264b.e().e();
        EnumC1499q enumC1499q = EnumC1499q.f13229d;
        B3.a0 a0Var = this.f13267e;
        a0Var.getClass();
        a0Var.l(null, enumC1499q);
        Float valueOf = Float.valueOf(0.0f);
        B3.a0 a0Var2 = this.f13270i;
        a0Var2.getClass();
        a0Var2.l(null, valueOf);
        B3.a0 a0Var3 = WakeWordService.l;
        Boolean bool = Boolean.FALSE;
        a0Var3.getClass();
        a0Var3.l(null, bool);
    }

    public final void i(String str) {
        n3.i.f("text", str);
        if (v3.n.a0(str)) {
            return;
        }
        y3.q0 q0Var = this.f13279t;
        if (q0Var != null) {
            q0Var.a(null);
        }
        this.f13279t = AbstractC1785z.s(androidx.lifecycle.U.k(this), null, null, new C1506y(this, str, null), 3);
    }
}
