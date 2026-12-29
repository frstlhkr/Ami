package y2;

import java.time.format.DateTimeFormatter;

/* renamed from: y2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1740f {

    /* renamed from: a, reason: collision with root package name */
    public final s2.r f14663a;

    /* renamed from: b, reason: collision with root package name */
    public final p2.l f14664b;

    static {
        DateTimeFormatter dateTimeFormatter = s2.r.f12082e;
    }

    public C1740f(s2.r rVar, p2.l lVar) {
        n3.i.f("manager", rVar);
        n3.i.f("dao", lVar);
        this.f14663a = rVar;
        this.f14664b = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(f3.AbstractC0864c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof y2.C1735a
            if (r0 == 0) goto L13
            r0 = r5
            y2.a r0 = (y2.C1735a) r0
            int r1 = r0.f14642i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14642i = r1
            goto L18
        L13:
            y2.a r0 = new y2.a
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.g
            e3.a r1 = e3.a.f9717d
            int r2 = r0.f14642i
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            P1.AbstractC0509w.c0(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            P1.AbstractC0509w.c0(r5)
            r0.f14642i = r3
            s2.r r5 = r4.f14663a
            java.lang.Object r5 = r5.c(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            p2.e r5 = (p2.e) r5
            if (r5 == 0) goto L46
            u2.U r5 = r2.F.D(r5)
            goto L47
        L46:
            r5 = 0
        L47:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.C1740f.a(f3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(u2.T r19, f3.AbstractC0864c r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            boolean r3 = r2 instanceof y2.C1736b
            if (r3 == 0) goto L19
            r3 = r2
            y2.b r3 = (y2.C1736b) r3
            int r4 = r3.f14649i
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f14649i = r4
            goto L1e
        L19:
            y2.b r3 = new y2.b
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.g
            e3.a r4 = e3.a.f9717d
            int r5 = r3.f14649i
            r6 = 1
            if (r5 == 0) goto L35
            if (r5 != r6) goto L2d
            P1.AbstractC0509w.c0(r2)
            goto L6c
        L2d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L35:
            P1.AbstractC0509w.c0(r2)
            s2.c r2 = new s2.c
            java.lang.String r8 = r1.f12691a
            boolean r5 = r1.f12696f
            if (r5 == 0) goto L48
            java.time.ZonedDateTime r5 = r1.f12692b
            java.time.Instant r5 = r5.toInstant()
        L46:
            r15 = r5
            goto L4a
        L48:
            r5 = 0
            goto L46
        L4a:
            java.time.LocalDate r9 = r1.f12694d
            java.time.LocalTime r10 = r1.f12693c
            java.time.ZoneId r11 = r1.f12695e
            t2.c r14 = r1.f12698i
            r16 = 0
            t2.e r12 = r1.g
            t2.a r13 = r1.f12697h
            r17 = 256(0x100, float:3.59E-43)
            r7 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3.f14649i = r6
            java.time.format.DateTimeFormatter r1 = s2.r.f12082e
            r1 = 0
            s2.r r5 = r0.f14663a
            java.lang.Object r2 = r5.e(r2, r1, r3)
            if (r2 != r4) goto L6c
            return r4
        L6c:
            s2.v r2 = (s2.v) r2
            boolean r1 = r2 instanceof s2.u
            if (r1 == 0) goto L7e
            u2.D r1 = new u2.D
            s2.u r2 = (s2.u) r2
            p2.e r2 = r2.f12089a
            long r2 = r2.f11530a
            r1.<init>(r2)
            goto L94
        L7e:
            boolean r1 = r2 instanceof s2.s
            if (r1 == 0) goto L8e
            u2.E r1 = new u2.E
            s2.s r2 = (s2.s) r2
            p2.e r2 = r2.f12087a
            long r2 = r2.f11530a
            r1.<init>(r2)
            goto L94
        L8e:
            boolean r1 = r2 instanceof s2.t
            if (r1 == 0) goto L95
            u2.F r1 = u2.F.f12642a
        L94:
            return r1
        L95:
            D3.z r1 = new D3.z
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.C1740f.b(u2.T, f3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(f3.AbstractC0864c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof y2.C1737c
            if (r0 == 0) goto L13
            r0 = r7
            y2.c r0 = (y2.C1737c) r0
            int r1 = r0.f14652i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14652i = r1
            goto L18
        L13:
            y2.c r0 = new y2.c
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.g
            e3.a r1 = e3.a.f9717d
            int r2 = r0.f14652i
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            P1.AbstractC0509w.c0(r7)
            goto L56
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L2f:
            P1.AbstractC0509w.c0(r7)
            r0.f14652i = r3
            p2.l r7 = r6.f14664b
            r7.getClass()
            java.lang.String r2 = "SELECT * FROM reminders WHERE status = 'ACTIVE' ORDER BY createdAt DESC, id DESC LIMIT 1"
            r3 = 0
            c2.r r2 = c2.r.a(r3, r2)
            android.os.CancellationSignal r3 = new android.os.CancellationSignal
            r3.<init>()
            p2.i r4 = new p2.i
            r5 = 6
            r4.<init>(r7, r2, r5)
            java.lang.Object r7 = r7.f11561b
            com.ami.assistant.data.AmiDatabase_Impl r7 = (com.ami.assistant.data.AmiDatabase_Impl) r7
            java.lang.Object r7 = c2.g.a(r7, r3, r4, r0)
            if (r7 != r1) goto L56
            return r1
        L56:
            p2.e r7 = (p2.e) r7
            if (r7 == 0) goto L5f
            u2.U r7 = r2.F.D(r7)
            goto L60
        L5f:
            r7 = 0
        L60:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.C1740f.c(f3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(long r5, java.time.ZonedDateTime r7, f3.AbstractC0864c r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof y2.C1738d
            if (r0 == 0) goto L13
            r0 = r8
            y2.d r0 = (y2.C1738d) r0
            int r1 = r0.f14656i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14656i = r1
            goto L18
        L13:
            y2.d r0 = new y2.d
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.g
            e3.a r1 = e3.a.f9717d
            int r2 = r0.f14656i
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            P1.AbstractC0509w.c0(r8)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            P1.AbstractC0509w.c0(r8)
            r0.f14656i = r3
            s2.r r8 = r4.f14663a
            java.lang.Object r8 = r8.p(r5, r7, r0)
            if (r8 != r1) goto L3d
            return r1
        L3d:
            p2.e r8 = (p2.e) r8
            if (r8 == 0) goto L46
            u2.U r5 = r2.F.D(r8)
            goto L47
        L46:
            r5 = 0
        L47:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.C1740f.d(long, java.time.ZonedDateTime, f3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066 A[LOOP:0: B:11:0x0060->B:13:0x0066, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable e(int r5, f3.AbstractC0864c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof y2.C1739e
            if (r0 == 0) goto L13
            r0 = r6
            y2.e r0 = (y2.C1739e) r0
            int r1 = r0.f14662j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14662j = r1
            goto L18
        L13:
            y2.e r0 = new y2.e
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f14660h
            e3.a r1 = e3.a.f9717d
            int r2 = r0.f14662j
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            int r5 = r0.g
            P1.AbstractC0509w.c0(r6)
            goto L41
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            P1.AbstractC0509w.c0(r6)
            r0.g = r5
            r0.f14662j = r3
            p2.l r6 = r4.f14664b
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            N2.l r0 = new N2.l
            r1 = 5
            r0.<init>(r1)
            java.util.List r6 = a3.AbstractC0644m.F0(r6, r0)
            java.util.List r5 = a3.AbstractC0644m.G0(r5, r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = a3.AbstractC0646o.i0(r5, r0)
            r6.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L60:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r5.next()
            p2.e r0 = (p2.e) r0
            u2.U r0 = r2.F.D(r0)
            r6.add(r0)
            goto L60
        L74:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.C1740f.e(int, f3.c):java.io.Serializable");
    }
}
