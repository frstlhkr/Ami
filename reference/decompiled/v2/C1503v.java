package v2;

import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: v2.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1503v extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public C1507z f13253h;

    /* renamed from: i, reason: collision with root package name */
    public int f13254i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1507z f13255j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1503v(C1507z c1507z, String str, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13255j = c1507z;
        this.k = str;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1503v) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1503v(this.f13255j, this.k, interfaceC0829d);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005b A[Catch: all -> 0x0015, CancellationException -> 0x0017, TRY_LEAVE, TryCatch #1 {all -> 0x0015, blocks: (B:6:0x0011, B:7:0x0053, B:9:0x005b, B:20:0x0046), top: B:2:0x000b, outer: #0 }] */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r8) {
        /*
            r7 = this;
            e3.a r0 = e3.a.f9717d
            int r1 = r7.f13254i
            v2.z r2 = r7.f13255j
            r3 = 2
            r4 = 1
            r5 = 0
            B3.a0 r6 = r2.f13267e
            if (r1 == 0) goto L27
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            P1.AbstractC0509w.c0(r8)     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            goto L53
        L15:
            r8 = move-exception
            goto L6b
        L17:
            r8 = move-exception
            goto L87
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L21:
            v2.z r1 = r7.f13253h
            P1.AbstractC0509w.c0(r8)
            goto L3e
        L27:
            P1.AbstractC0509w.c0(r8)
            n2.c r8 = r2.f13264b
            p2.p r8 = r8.d()
            r7.f13253h = r2
            r7.f13254i = r4
            B3.p r8 = r8.f11606b
            java.lang.Object r8 = B3.L.k(r8, r7)
            if (r8 != r0) goto L3d
            return r0
        L3d:
            r1 = r2
        L3e:
            p2.b r8 = (p2.b) r8
            u2.p r8 = r8.a()
            r1.f13265c = r8
            java.lang.String r8 = r7.k     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            r7.f13253h = r5     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            r7.f13254i = r3     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            java.lang.Object r8 = v2.C1507z.f(r2, r8, r7)     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            if (r8 != r0) goto L53
            return r0
        L53:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            if (r8 == 0) goto L62
            A3.c r8 = r2.f13277r     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            t2.c r0 = r2.f13281v     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
            r8.q(r0)     // Catch: java.lang.Throwable -> L15 java.util.concurrent.CancellationException -> L17
        L62:
            v2.q r8 = v2.EnumC1499q.f13229d
        L64:
            r6.getClass()
            r6.l(r5, r8)
            goto L82
        L6b:
            com.ami.assistant.AmiApp r0 = com.ami.assistant.AmiApp.f9008e     // Catch: java.lang.Throwable -> L85
            com.ami.assistant.AmiApp r0 = P1.x.z()     // Catch: java.lang.Throwable -> L85
            java.lang.String r1 = "dialog"
            O3.l.U(r0, r1, r8)     // Catch: java.lang.Throwable -> L85
            B3.a0 r0 = r2.f13275p     // Catch: java.lang.Throwable -> L85
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L85
            r0.j(r8)     // Catch: java.lang.Throwable -> L85
            v2.q r8 = v2.EnumC1499q.f13229d
            goto L64
        L82:
            Z2.y r8 = Z2.y.f7513a
            return r8
        L85:
            r8 = move-exception
            goto L88
        L87:
            throw r8     // Catch: java.lang.Throwable -> L85
        L88:
            v2.q r0 = v2.EnumC1499q.f13229d
            r6.getClass()
            r6.l(r5, r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.C1503v.q(java.lang.Object):java.lang.Object");
    }
}
