package v2;

import android.net.Uri;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class k0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13196h;

    /* renamed from: i, reason: collision with root package name */
    public int f13197i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f13198j;
    public final /* synthetic */ q0 k;
    public final /* synthetic */ Uri l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ I3.g f13199m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f13200n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(q0 q0Var, Uri uri, I3.g gVar, String str, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.k = q0Var;
        this.l = uri;
        this.f13199m = gVar;
        this.f13200n = str;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((k0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        k0 k0Var = new k0(this.k, this.l, this.f13199m, this.f13200n, interfaceC0829d);
        k0Var.f13198j = obj;
        return k0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r9) {
        /*
            r8 = this;
            e3.a r0 = e3.a.f9717d
            int r1 = r8.f13197i
            v2.q0 r2 = r8.k
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L33
            if (r1 == r6) goto L2b
            if (r1 == r5) goto L23
            if (r1 != r4) goto L1b
            int r0 = r8.f13196h
            P1.AbstractC0509w.c0(r9)     // Catch: java.lang.Throwable -> L18
            goto L86
        L18:
            r9 = move-exception
            goto L8c
        L1b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L23:
            java.lang.Object r1 = r8.f13198j
            v2.q0 r1 = (v2.q0) r1
            P1.AbstractC0509w.c0(r9)     // Catch: java.lang.Throwable -> L18
            goto L6c
        L2b:
            java.lang.Object r1 = r8.f13198j
            v2.q0 r1 = (v2.q0) r1
            P1.AbstractC0509w.c0(r9)     // Catch: java.lang.Throwable -> L18
            goto L4f
        L33:
            P1.AbstractC0509w.c0(r9)
            java.lang.Object r9 = r8.f13198j
            y3.x r9 = (y3.InterfaceC1783x) r9
            android.net.Uri r9 = r8.l
            F3.d r1 = y3.F.f14718b     // Catch: java.lang.Throwable -> L18
            v2.j0 r7 = new v2.j0     // Catch: java.lang.Throwable -> L18
            r7.<init>(r9, r3)     // Catch: java.lang.Throwable -> L18
            r8.f13198j = r2     // Catch: java.lang.Throwable -> L18
            r8.f13197i = r6     // Catch: java.lang.Throwable -> L18
            java.lang.Object r9 = y3.AbstractC1785z.A(r1, r7, r8)     // Catch: java.lang.Throwable -> L18
            if (r9 != r0) goto L4e
            return r0
        L4e:
            r1 = r2
        L4f:
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L18
            q2.a r6 = q2.C1234a.f11637a     // Catch: java.lang.Throwable -> L18
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L18
            java.util.ArrayList r9 = q2.C1234a.a(r6, r9)     // Catch: java.lang.Throwable -> L18
            n2.c r6 = r1.f13233b     // Catch: java.lang.Throwable -> L18
            s2.r r6 = r6.b()     // Catch: java.lang.Throwable -> L18
            r8.f13198j = r1     // Catch: java.lang.Throwable -> L18
            r8.f13197i = r5     // Catch: java.lang.Throwable -> L18
            java.lang.Object r9 = r6.k(r9, r8)     // Catch: java.lang.Throwable -> L18
            if (r9 != r0) goto L6c
            return r0
        L6c:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: java.lang.Throwable -> L18
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> L18
            n2.c r1 = r1.f13233b     // Catch: java.lang.Throwable -> L18
            s2.r r1 = r1.b()     // Catch: java.lang.Throwable -> L18
            r8.f13198j = r3     // Catch: java.lang.Throwable -> L18
            r8.f13196h = r9     // Catch: java.lang.Throwable -> L18
            r8.f13197i = r4     // Catch: java.lang.Throwable -> L18
            java.lang.Object r1 = r1.o(r8)     // Catch: java.lang.Throwable -> L18
            if (r1 != r0) goto L85
            return r0
        L85:
            r0 = r9
        L86:
            java.lang.Integer r9 = new java.lang.Integer     // Catch: java.lang.Throwable -> L18
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L18
            goto L90
        L8c:
            Z2.k r9 = P1.AbstractC0509w.t(r9)
        L90:
            boolean r0 = r9 instanceof Z2.k
            if (r0 != 0) goto Lab
            r0 = r9
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
            I3.g r0 = r8.f13199m
            java.lang.Object r0 = r0.j(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.f(r0)
        Lab:
            java.lang.Throwable r9 = Z2.l.a(r9)
            if (r9 == 0) goto Lce
            java.lang.String r9 = r9.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r8.f13200n
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r2.f(r9)
        Lce:
            Z2.y r9 = Z2.y.f7513a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.k0.q(java.lang.Object):java.lang.Object");
    }
}
