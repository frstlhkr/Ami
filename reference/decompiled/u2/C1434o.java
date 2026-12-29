package u2;

import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;

/* renamed from: u2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1434o {

    /* renamed from: a, reason: collision with root package name */
    public static final v3.l f12783a = r2.F.B("\\b(?:rappelle|rappel|rappels|demain|dans|heures?|annule|tous|toutes|chaque|lundi|mardi|mercredi|jeudi|vendredi|samedi|dimanche|aujourd'hui|soir|matin|oui|non|moi|mon|ma|mes|de|d'|à|le|la|les|et|décale|semaine|minutes|midi|minuit|ouais|d'accord|par|appel|prendre|appeler)\\b");

    /* renamed from: b, reason: collision with root package name */
    public static final v3.l f12784b = r2.F.B("\\b(?:remind|reminder|reminders|tomorrow|in|hours?|minutes?|cancel|every|monday|tuesday|wednesday|thursday|friday|saturday|sunday|today|tonight|morning|evening|yes|no|me|my|the|to|at|and|move|week|pm|am|noon|yeah|okay|by|call|take)\\b");

    /* renamed from: c, reason: collision with root package name */
    public static final v3.l f12785c = new v3.l("[éèêàçùâîôû]");

    /* renamed from: d, reason: collision with root package name */
    public static final v3.l f12786d = new v3.l("[,.;!?:()\\[\\]]+");

    /* renamed from: e, reason: collision with root package name */
    public static final v3.l f12787e = new v3.l("\\s+");

    public static String a(String str, L l) {
        n3.i.f("s", str);
        String obj = v3.n.r0(f12787e.e(f12786d.e(str, " "), " ")).toString();
        int i4 = 0;
        while (i4 < 4) {
            String obj2 = v3.n.r0(l.d().e(v3.n.r0(l.m().e(obj, "")).toString(), "")).toString();
            n3.i.a(obj2, obj);
            i4++;
            obj = obj2;
        }
        return obj;
    }

    public static EnumC1367c b(String str, EnumC1367c enumC1367c) {
        n3.i.f("normalized", str);
        n3.i.f("preferred", enumC1367c);
        v3.l lVar = a0.f12716a;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            if (1536 <= charAt && charAt < 1792) {
                return EnumC1367c.f12252h;
            }
        }
        int F4 = (u3.f.F(v3.l.c(f12785c, str)) * 2) + u3.f.F(v3.l.c(f12783a, str));
        int F5 = u3.f.F(v3.l.c(f12784b, str));
        return F4 > F5 ? EnumC1367c.g : (F5 <= F4 && enumC1367c != EnumC1367c.f12252h) ? enumC1367c : EnumC1367c.f12251f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0138, code lost:
    
        if (r5 >= 2) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static u2.InterfaceC1432m c(java.lang.String r12, t2.EnumC1367c r13) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u2.C1434o.c(java.lang.String, t2.c):u2.m");
    }

    public static C1433n d(String str, EnumC1367c enumC1367c) {
        L l;
        n3.i.f("input", str);
        String b4 = a0.b(str);
        int ordinal = enumC1367c.ordinal();
        if (ordinal == 0) {
            l = J.f12651a;
        } else if (ordinal == 1) {
            l = K.f12663a;
        } else {
            if (ordinal != 2) {
                throw new D3.z();
            }
            l = C1423d.f12725a;
        }
        String f4 = l.f(b4);
        D3.u uVar = new D3.u(f4, 3);
        T2.m mVar = new T2.m();
        uVar.g(l.c());
        EnumC1365a l4 = l.l(uVar);
        if (l4 == null) {
            l4 = l.e(f4);
        }
        EnumC1365a enumC1365a = l4;
        C1369e g = l.g(uVar, mVar);
        l.j(uVar, mVar);
        String s02 = v3.n.s0(v3.n.r0(f4).toString(), '.', '!', '?');
        return new C1433n(mVar.a(), g, enumC1365a, l.h().d(s02), l.k().a(s02), a(uVar.f1770e, l), a(f4, l));
    }
}
