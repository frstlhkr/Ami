package v2;

import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: v2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1485c extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S.Z f13153h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1485c(S.Z z4, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13153h = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1485c c1485c = (C1485c) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        c1485c.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1485c(this.f13153h, interfaceC0829d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0042, code lost:
    
        if (r3 != null) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r6) {
        /*
            r5 = this;
            e3.a r0 = e3.a.f9717d
            P1.AbstractC0509w.c0(r6)
            S.Z r6 = r5.f13153h
            java.lang.Object r6 = r6.getValue()
            p2.b r6 = (p2.b) r6
            if (r6 == 0) goto L7a
            java.lang.String r6 = r6.f11497a
            if (r6 == 0) goto L7a
            java.lang.String r0 = "system"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1e
            s1.i r6 = s1.i.f11990b
            goto L22
        L1e:
            s1.i r6 = s1.i.a(r6)
        L22:
            n3.i.c(r6)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L40
            java.lang.Object r2 = j.AbstractC0946n.b()
            if (r2 == 0) goto L45
            android.os.LocaleList r2 = j.AbstractC0943k.a(r2)
            s1.i r3 = new s1.i
            s1.j r4 = new s1.j
            r4.<init>(r2)
            r3.<init>(r4)
            goto L47
        L40:
            s1.i r3 = j.AbstractC0946n.f10219f
            if (r3 == 0) goto L45
            goto L47
        L45:
            s1.i r3 = s1.i.f11990b
        L47:
            boolean r2 = n3.i.a(r3, r6)
            if (r2 != 0) goto L7a
            if (r0 < r1) goto L65
            java.lang.Object r0 = j.AbstractC0946n.b()
            if (r0 == 0) goto L7a
            s1.j r6 = r6.f11991a
            android.os.LocaleList r6 = r6.f11992a
            java.lang.String r6 = r6.toLanguageTags()
            android.os.LocaleList r6 = j.AbstractC0942j.a(r6)
            j.AbstractC0943k.b(r0, r6)
            goto L7a
        L65:
            s1.i r0 = j.AbstractC0946n.f10219f
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L7a
            java.lang.Object r0 = j.AbstractC0946n.k
            monitor-enter(r0)
            j.AbstractC0946n.f10219f = r6     // Catch: java.lang.Throwable -> L77
            j.AbstractC0946n.a()     // Catch: java.lang.Throwable -> L77
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L77
            goto L7a
        L77:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L77
            throw r6
        L7a:
            Z2.y r6 = Z2.y.f7513a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.C1485c.q(java.lang.Object):java.lang.Object");
    }
}
