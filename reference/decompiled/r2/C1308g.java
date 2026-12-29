package r2;

import B3.InterfaceC0074g;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;

/* renamed from: r2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1308g implements InterfaceC0074g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11926d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f11927e;

    public /* synthetic */ C1308g(C1308g c1308g, int i4) {
        this.f11926d = i4;
        this.f11927e = c1308g;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Type inference failed for: r7v12, types: [f3.i, m3.e] */
    @Override // B3.InterfaceC0074g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(B3.InterfaceC0075h r7, d3.InterfaceC0829d r8) {
        /*
            r6 = this;
            int r0 = r6.f11926d
            switch(r0) {
                case 0: goto L80;
                case 1: goto L6a;
                default: goto L5;
            }
        L5:
            boolean r0 = r8 instanceof B3.C0068a
            if (r0 == 0) goto L18
            r0 = r8
            B3.a r0 = (B3.C0068a) r0
            int r1 = r0.f619j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L18
            int r1 = r1 - r2
            r0.f619j = r1
            goto L1d
        L18:
            B3.a r0 = new B3.a
            r0.<init>(r6, r8)
        L1d:
            java.lang.Object r8 = r0.f617h
            e3.a r1 = e3.a.f9717d
            int r2 = r0.f619j
            Z2.y r3 = Z2.y.f7513a
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            C3.v r7 = r0.g
            P1.AbstractC0509w.c0(r8)     // Catch: java.lang.Throwable -> L30
            goto L5b
        L30:
            r8 = move-exception
            goto L66
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            P1.AbstractC0509w.c0(r8)
            C3.v r8 = new C3.v
            d3.i r2 = r0.f9780e
            n3.i.c(r2)
            r8.<init>(r7, r2)
            r0.g = r8     // Catch: java.lang.Throwable -> L64
            r0.f619j = r4     // Catch: java.lang.Throwable -> L64
            java.lang.Object r7 = r6.f11927e     // Catch: java.lang.Throwable -> L64
            f3.i r7 = (f3.AbstractC0870i) r7     // Catch: java.lang.Throwable -> L64
            java.lang.Object r7 = r7.g(r8, r0)     // Catch: java.lang.Throwable -> L64
            if (r7 != r1) goto L56
            goto L57
        L56:
            r7 = r3
        L57:
            if (r7 != r1) goto L5a
            goto L5f
        L5a:
            r7 = r8
        L5b:
            r7.r()
            r1 = r3
        L5f:
            return r1
        L60:
            r5 = r8
            r8 = r7
            r7 = r5
            goto L66
        L64:
            r7 = move-exception
            goto L60
        L66:
            r7.r()
            throw r8
        L6a:
            G1.y r0 = new G1.y
            r1 = 2
            r0.<init>(r7, r1)
            java.lang.Object r7 = r6.f11927e
            r2.g r7 = (r2.C1308g) r7
            java.lang.Object r7 = r7.d(r0, r8)
            e3.a r8 = e3.a.f9717d
            if (r7 != r8) goto L7d
            goto L7f
        L7d:
            Z2.y r7 = Z2.y.f7513a
        L7f:
            return r7
        L80:
            G1.y r0 = new G1.y
            r1 = 1
            r0.<init>(r7, r1)
            java.lang.Object r7 = r6.f11927e
            r2.g r7 = (r2.C1308g) r7
            java.lang.Object r7 = r7.d(r0, r8)
            e3.a r8 = e3.a.f9717d
            if (r7 != r8) goto L93
            goto L95
        L93:
            Z2.y r7 = Z2.y.f7513a
        L95:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.C1308g.d(B3.h, d3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1308g(InterfaceC1088e interfaceC1088e) {
        this.f11926d = 2;
        this.f11927e = (AbstractC0870i) interfaceC1088e;
    }
}
