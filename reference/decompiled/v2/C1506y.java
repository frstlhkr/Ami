package v2;

import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: v2.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1506y extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public C1507z f13261h;

    /* renamed from: i, reason: collision with root package name */
    public int f13262i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1507z f13263j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1506y(C1507z c1507z, String str, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13263j = c1507z;
        this.k = str;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1506y) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1506y(this.f13263j, this.k, interfaceC0829d);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a A[Catch: all -> 0x0013, CancellationException -> 0x0015, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0015, all -> 0x0013, blocks: (B:22:0x000f, B:11:0x0052, B:13:0x005a, B:7:0x0045), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r7) {
        /*
            r6 = this;
            e3.a r0 = e3.a.f9717d
            int r1 = r6.f13262i
            r2 = 2
            r3 = 1
            r4 = 0
            v2.z r5 = r6.f13263j
            if (r1 == 0) goto L26
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            P1.AbstractC0509w.c0(r7)     // Catch: java.lang.Throwable -> L13 java.util.concurrent.CancellationException -> L15
            goto L52
        L13:
            r7 = move-exception
            goto L72
        L15:
            r7 = move-exception
            goto Lab
        L18:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L20:
            v2.z r1 = r6.f13261h
            P1.AbstractC0509w.c0(r7)
            goto L3d
        L26:
            P1.AbstractC0509w.c0(r7)
            n2.c r7 = r5.f13264b
            p2.p r7 = r7.d()
            r6.f13261h = r5
            r6.f13262i = r3
            B3.p r7 = r7.f11606b
            java.lang.Object r7 = B3.L.k(r7, r6)
            if (r7 != r0) goto L3c
            return r0
        L3c:
            r1 = r5
        L3d:
            p2.b r7 = (p2.b) r7
            u2.p r7 = r7.a()
            r1.f13265c = r7
            java.lang.String r7 = r6.k     // Catch: java.lang.Throwable -> L13 java.util.concurrent.CancellationException -> L15
            r6.f13261h = r4     // Catch: java.lang.Throwable -> L13 java.util.concurrent.CancellationException -> L15
            r6.f13262i = r2     // Catch: java.lang.Throwable -> L13 java.util.concurrent.CancellationException -> L15
            java.lang.Object r7 = v2.C1507z.f(r5, r7, r6)     // Catch: java.lang.Throwable -> L13 java.util.concurrent.CancellationException -> L15
            if (r7 != r0) goto L52
            return r0
        L52:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L13 java.util.concurrent.CancellationException -> L15
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L13 java.util.concurrent.CancellationException -> L15
            if (r7 == 0) goto L5d
            r5.g()     // Catch: java.lang.Throwable -> L13 java.util.concurrent.CancellationException -> L15
        L5d:
            B3.a0 r7 = r5.f13267e
            java.lang.Object r7 = r7.getValue()
            v2.q r0 = v2.EnumC1499q.f13230e
            if (r7 == r0) goto La8
            v2.q r7 = v2.EnumC1499q.f13229d
            B3.a0 r0 = r5.f13267e
            r0.getClass()
            r0.l(r4, r7)
            goto La8
        L72:
            com.ami.assistant.AmiApp r0 = com.ami.assistant.AmiApp.f9008e     // Catch: java.lang.Throwable -> L8e
            com.ami.assistant.AmiApp r0 = P1.x.z()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "submitText"
            O3.l.U(r0, r1, r7)     // Catch: java.lang.Throwable -> L8e
            B3.a0 r0 = r5.f13275p     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = r7.getMessage()     // Catch: java.lang.Throwable -> L8e
            if (r1 != 0) goto L90
            java.lang.Class r7 = r7.getClass()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = r7.getSimpleName()     // Catch: java.lang.Throwable -> L8e
            goto L90
        L8e:
            r7 = move-exception
            goto Lac
        L90:
            r0.getClass()     // Catch: java.lang.Throwable -> L8e
            r0.l(r4, r1)     // Catch: java.lang.Throwable -> L8e
            B3.a0 r7 = r5.f13267e
            java.lang.Object r0 = r7.getValue()
            v2.q r1 = v2.EnumC1499q.f13230e
            if (r0 == r1) goto La8
            v2.q r0 = v2.EnumC1499q.f13229d
            r7.getClass()
            r7.l(r4, r0)
        La8:
            Z2.y r7 = Z2.y.f7513a
            return r7
        Lab:
            throw r7     // Catch: java.lang.Throwable -> L8e
        Lac:
            B3.a0 r0 = r5.f13267e
            java.lang.Object r0 = r0.getValue()
            v2.q r1 = v2.EnumC1499q.f13230e
            if (r0 == r1) goto Lc0
            v2.q r0 = v2.EnumC1499q.f13229d
            B3.a0 r1 = r5.f13267e
            r1.getClass()
            r1.l(r4, r0)
        Lc0:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.C1506y.q(java.lang.Object):java.lang.Object");
    }
}
