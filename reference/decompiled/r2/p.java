package r2;

import P.AbstractC0418n3;
import P.C0375g2;
import P.V3;
import P1.AbstractC0509w;
import S.C0550d;
import S.C0568m;
import S.C0571n0;
import S.C0576q;
import S.Q0;
import S.Z;
import X1.C0608l;
import X1.C0612p;
import X1.S;
import a.AbstractC0618a;
import a0.AbstractC0624f;
import a0.C0619a;
import a3.AbstractC0643l;
import a3.AbstractC0645n;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.ami.assistant.R;
import com.ami.assistant.delivery.ReminderCallActivity;
import com.sun.jna.Function;
import d.C0817f;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import l0.C1025Q;
import l0.C1048t;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import n0.C1102g;
import n0.InterfaceC1099d;
import p3.AbstractC1226a;
import r.C1259p;
import r0.AbstractC1270A;
import r0.C1277d;
import r0.C1278e;
import r0.C1291r;
import r1.AbstractC1300a;
import t2.EnumC1367c;
import u.AbstractC1372A;
import u.AbstractC1385d;
import u.H;
import u.InterfaceC1373B;
import u.y0;
import u0.C1414a;
import u2.N;
import v2.C1483a;
import v2.C1484b;
import v2.C1485c;
import v2.C1486d;
import v2.C1487e;
import v2.C1490h;
import v2.C1491i;
import v2.C1498p;
import v2.q0;
import v2.r0;
import w0.AbstractC1532n;
import w0.C1521c;
import w0.C1534p;
import w1.Y;
import x.W;
import x0.C1705a;
import x0.C1706b;
import x0.C1707c;

/* loaded from: classes.dex */
public abstract class p {
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r1.d() != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r1.d() != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static y2.InterfaceC1755v A(android.content.Context r3, y2.C1753t r4, p2.d r5, t2.EnumC1367c r6) {
        /*
            java.lang.String r0 = "context"
            n3.i.f(r0, r3)
            java.lang.String r0 = "models"
            n3.i.f(r0, r4)
            java.lang.String r0 = "pref"
            n3.i.f(r0, r5)
            java.lang.String r0 = "lang"
            n3.i.f(r0, r6)
            e.a r0 = new e.a
            r0.<init>(r4)
            y2.A r1 = new y2.A
            r1.<init>(r3)
            int r3 = r5.ordinal()
            r5 = 0
            if (r3 == 0) goto L44
            r2 = 1
            if (r3 == r2) goto L3d
            r4 = 2
            if (r3 == r4) goto L36
            r4 = 3
            if (r3 != r4) goto L30
        L2e:
            r0 = r5
            goto L5a
        L30:
            D3.z r3 = new D3.z
            r3.<init>()
            throw r3
        L36:
            boolean r3 = r1.d()
            if (r3 == 0) goto L2e
            goto L4a
        L3d:
            boolean r3 = r4.c(r6)
            if (r3 == 0) goto L2e
            goto L5a
        L44:
            boolean r3 = r1.e()
            if (r3 == 0) goto L4c
        L4a:
            r0 = r1
            goto L5a
        L4c:
            boolean r3 = r4.c(r6)
            if (r3 == 0) goto L53
            goto L5a
        L53:
            boolean r3 = r1.d()
            if (r3 == 0) goto L2e
            goto L4a
        L5a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.p.A(android.content.Context, y2.t, p2.d, t2.c):y2.v");
    }

    public static final void B(float[] fArr, float[] fArr2, int i4, float[] fArr3) {
        if (i4 == 0) {
            AbstractC1305d.L("At least one point must be provided");
            throw null;
        }
        int i5 = 2 >= i4 ? i4 - 1 : 2;
        int i6 = i5 + 1;
        float[][] fArr4 = new float[i6][];
        for (int i7 = 0; i7 < i6; i7++) {
            fArr4[i7] = new float[i4];
        }
        for (int i8 = 0; i8 < i4; i8++) {
            fArr4[0][i8] = 1.0f;
            for (int i9 = 1; i9 < i6; i9++) {
                fArr4[i9][i8] = fArr4[i9 - 1][i8] * fArr[i8];
            }
        }
        float[][] fArr5 = new float[i6][];
        for (int i10 = 0; i10 < i6; i10++) {
            fArr5[i10] = new float[i4];
        }
        float[][] fArr6 = new float[i6][];
        for (int i11 = 0; i11 < i6; i11++) {
            fArr6[i11] = new float[i6];
        }
        int i12 = 0;
        while (i12 < i6) {
            float[] fArr7 = fArr5[i12];
            float[] fArr8 = fArr4[i12];
            n3.i.f("<this>", fArr8);
            n3.i.f("destination", fArr7);
            System.arraycopy(fArr8, 0, fArr7, 0, i4);
            for (int i13 = 0; i13 < i12; i13++) {
                float[] fArr9 = fArr5[i13];
                float r4 = r(fArr7, fArr9);
                for (int i14 = 0; i14 < i4; i14++) {
                    fArr7[i14] = fArr7[i14] - (fArr9[i14] * r4);
                }
            }
            float sqrt = (float) Math.sqrt(r(fArr7, fArr7));
            if (sqrt < 1.0E-6f) {
                sqrt = 1.0E-6f;
            }
            float f4 = 1.0f / sqrt;
            for (int i15 = 0; i15 < i4; i15++) {
                fArr7[i15] = fArr7[i15] * f4;
            }
            float[] fArr10 = fArr6[i12];
            int i16 = 0;
            while (i16 < i6) {
                fArr10[i16] = i16 < i12 ? 0.0f : r(fArr7, fArr4[i16]);
                i16++;
            }
            i12++;
        }
        for (int i17 = i5; -1 < i17; i17--) {
            float r5 = r(fArr5[i17], fArr2);
            float[] fArr11 = fArr6[i17];
            int i18 = i17 + 1;
            if (i18 <= i5) {
                int i19 = i5;
                while (true) {
                    r5 -= fArr11[i19] * fArr3[i19];
                    if (i19 != i18) {
                        i19--;
                    }
                }
            }
            fArr3[i17] = r5 / fArr11[i17];
        }
    }

    public static void C(Window window, boolean z4) {
        if (Build.VERSION.SDK_INT >= 30) {
            Y.a(window, z4);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z4 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static final long D(long j2, w3.c cVar) {
        n3.i.f("unit", cVar);
        w3.c cVar2 = w3.c.f14159e;
        n3.i.f("sourceUnit", cVar2);
        TimeUnit timeUnit = cVar.f14164d;
        TimeUnit timeUnit2 = cVar2.f14164d;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-convert) > j2 || j2 > convert) {
            w3.c cVar3 = w3.c.f14160f;
            n3.i.f("targetUnit", cVar3);
            return s(AbstractC1300a.s(cVar3.f14164d.convert(j2, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long convert2 = timeUnit2.convert(j2, timeUnit) << 1;
        int i4 = w3.a.g;
        int i5 = w3.b.f14158a;
        return convert2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final r0.C1278e r21, final java.lang.String r22, final e0.q r23, final long r24, java.lang.String r26, final m3.InterfaceC1084a r27, S.C0576q r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.p.a(r0.e, java.lang.String, e0.q, long, java.lang.String, m3.a, S.q, int, int):void");
    }

    public static final void b(q0 q0Var, String str, InterfaceC1084a interfaceC1084a, C0576q c0576q, int i4) {
        int i5;
        V3 v32;
        X1.x xVar;
        int i6 = 2;
        int i7 = 4;
        boolean z4 = false;
        n3.i.f("onRouteConsumed", interfaceC1084a);
        c0576q.Z(-1593025416);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.h(q0Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.f(str) ? 32 : 16;
        }
        if ((i4 & Function.USE_VARARGS) == 0) {
            i5 |= c0576q.h(interfaceC1084a) ? Function.MAX_NARGS : 128;
        }
        int i8 = i5;
        if ((i8 & 147) == 146 && c0576q.D()) {
            c0576q.R();
        } else {
            Object obj = (Context) c0576q.k(AndroidCompositionLocals_androidKt.f8000b);
            Object[] copyOf = Arrays.copyOf(new S[0], 0);
            Y1.p pVar = Y1.p.f7399e;
            B.D d4 = new B.D(29, obj);
            J.u uVar = b0.m.f8496a;
            J.u uVar2 = new J.u(pVar, 19, d4);
            boolean h4 = c0576q.h(obj);
            Object M = c0576q.M();
            Object obj2 = C0568m.f6589a;
            if (h4 || M == obj2) {
                M = new C0612p(i6, obj);
                c0576q.h0(M);
            }
            X1.D d5 = (X1.D) O3.b.V(copyOf, uVar2, null, (InterfaceC1084a) M, c0576q, 0, 4);
            c0576q.X(831137242);
            Object M4 = c0576q.M();
            if (M4 == obj2) {
                M4 = new V3();
                c0576q.h0(M4);
            }
            V3 v33 = (V3) M4;
            c0576q.q(false);
            Z o4 = AbstractC0509w.o(q0Var.f13238h, c0576q);
            Z o5 = AbstractC0509w.o(q0Var.f13234c, c0576q);
            P1.F f4 = new P1.F(i7, z4);
            c0576q.X(831148637);
            Object M5 = c0576q.M();
            if (M5 == obj2) {
                M5 = new N(3);
                c0576q.h0(M5);
            }
            c0576q.q(false);
            C0817f N = P1.x.N(f4, (InterfaceC1086c) M5, c0576q, 48);
            p2.b bVar = (p2.b) o5.getValue();
            Boolean valueOf = bVar != null ? Boolean.valueOf(bVar.f11492F) : null;
            c0576q.X(831150473);
            boolean f5 = c0576q.f(o5) | c0576q.h(N) | c0576q.h(q0Var);
            Object M6 = c0576q.M();
            if (f5 || M6 == obj2) {
                M6 = new C1484b(N, q0Var, o5, null);
                c0576q.h0(M6);
            }
            c0576q.q(false);
            C0550d.e(c0576q, valueOf, (InterfaceC1088e) M6);
            p2.b bVar2 = (p2.b) o5.getValue();
            String str2 = bVar2 != null ? bVar2.f11497a : null;
            c0576q.X(831160274);
            boolean f6 = c0576q.f(o5);
            Object M7 = c0576q.M();
            if (f6 || M7 == obj2) {
                M7 = new C1485c(o5, null);
                c0576q.h0(M7);
            }
            c0576q.q(false);
            C0550d.e(c0576q, str2, (InterfaceC1088e) M7);
            String str3 = (String) o4.getValue();
            c0576q.X(831163017);
            boolean f7 = c0576q.f(o4) | c0576q.h(q0Var);
            Object M8 = c0576q.M();
            if (f7 || M8 == obj2) {
                M8 = new C1486d(o4, v33, q0Var, null);
                c0576q.h0(M8);
            }
            c0576q.q(false);
            C0550d.e(c0576q, str3, (InterfaceC1088e) M8);
            c0576q.X(831166926);
            boolean h5 = ((i8 & 112) == 32) | c0576q.h(d5) | ((i8 & 896) == 256);
            Object M9 = c0576q.M();
            if (h5 || M9 == obj2) {
                M9 = new C1487e(str, d5, interfaceC1084a, null);
                c0576q.h0(M9);
            }
            c0576q.q(false);
            C0550d.e(c0576q, str, (InterfaceC1088e) M9);
            C1278e c1278e = u0.c.g;
            if (c1278e == null) {
                C1277d c1277d = new C1277d("Filled.Home", false);
                int i9 = AbstractC1270A.f11751a;
                C1025Q c1025q = new C1025Q(C1048t.f10580b);
                Q0 q0 = new Q0(1);
                q0.h(10.0f, 20.0f);
                q0.l(-6.0f);
                q0.e(4.0f);
                q0.l(6.0f);
                q0.e(5.0f);
                q0.l(-8.0f);
                q0.e(3.0f);
                q0.f(12.0f, 3.0f);
                q0.f(2.0f, 12.0f);
                q0.e(3.0f);
                q0.l(8.0f);
                q0.a();
                C1277d.a(c1277d, q0.f6533d, c1025q);
                c1278e = c1277d.b();
                u0.c.g = c1278e;
            }
            r0 r0Var = new r0("home", R.string.tab_home, c1278e);
            C1278e c1278e2 = AbstractC1226a.k;
            if (c1278e2 != null) {
                v32 = v33;
            } else {
                C1277d c1277d2 = new C1277d("Filled.ListAlt", false);
                int i10 = AbstractC1270A.f11751a;
                v32 = v33;
                C1025Q c1025q2 = new C1025Q(C1048t.f10580b);
                Q0 q02 = new Q0(1);
                q02.h(19.0f, 5.0f);
                q02.l(14.0f);
                q02.f(5.0f, 19.0f);
                q02.f(5.0f, 5.0f);
                q02.e(14.0f);
                ArrayList arrayList = q02.f6533d;
                arrayList.add(new C1291r(1.1f, -2.0f));
                q02.f(3.9f, 3.0f);
                q02.c(-0.5f, 0.0f, -0.9f, 0.4f, -0.9f, 0.9f);
                q02.l(16.2f);
                q02.c(0.0f, 0.4f, 0.4f, 0.9f, 0.9f, 0.9f);
                q02.e(16.2f);
                q02.c(0.4f, 0.0f, 0.9f, -0.5f, 0.9f, -0.9f);
                q02.f(21.0f, 3.9f);
                q02.c(0.0f, -0.5f, -0.5f, -0.9f, -0.9f, -0.9f);
                q02.a();
                q02.h(11.0f, 7.0f);
                q02.e(6.0f);
                q02.l(2.0f);
                q02.e(-6.0f);
                q02.f(11.0f, 7.0f);
                q02.a();
                q02.h(11.0f, 11.0f);
                q02.e(6.0f);
                q02.l(2.0f);
                q02.e(-6.0f);
                q02.l(-2.0f);
                q02.a();
                q02.h(11.0f, 15.0f);
                q02.e(6.0f);
                q02.l(2.0f);
                q02.e(-6.0f);
                q02.a();
                q02.h(7.0f, 7.0f);
                q02.e(2.0f);
                q02.l(2.0f);
                q02.f(7.0f, 9.0f);
                q02.a();
                q02.h(7.0f, 11.0f);
                q02.e(2.0f);
                q02.l(2.0f);
                q02.f(7.0f, 13.0f);
                q02.a();
                q02.h(7.0f, 15.0f);
                q02.e(2.0f);
                q02.l(2.0f);
                q02.f(7.0f, 17.0f);
                q02.a();
                C1277d.a(c1277d2, arrayList, c1025q2);
                c1278e2 = c1277d2.b();
                AbstractC1226a.k = c1278e2;
            }
            r0 r0Var2 = new r0("reminders", R.string.tab_reminders, c1278e2);
            C1278e c1278e3 = AbstractC1226a.f11620j;
            if (c1278e3 == null) {
                C1277d c1277d3 = new C1277d("Filled.History", false);
                int i11 = AbstractC1270A.f11751a;
                C1025Q c1025q3 = new C1025Q(C1048t.f10580b);
                Q0 q03 = new Q0(1);
                q03.h(13.0f, 3.0f);
                q03.c(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
                q03.f(1.0f, 12.0f);
                q03.g(3.89f, 3.89f);
                q03.g(0.07f, 0.14f);
                q03.f(9.0f, 12.0f);
                q03.f(6.0f, 12.0f);
                q03.c(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
                q03.j(7.0f, 3.13f, 7.0f, 7.0f);
                q03.j(-3.13f, 7.0f, -7.0f, 7.0f);
                q03.c(-1.93f, 0.0f, -3.68f, -0.79f, -4.94f, -2.06f);
                q03.g(-1.42f, 1.42f);
                q03.b(8.27f, 19.99f, 10.51f, 21.0f, 13.0f, 21.0f);
                q03.c(4.97f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
                q03.j(-4.03f, -9.0f, -9.0f, -9.0f);
                q03.a();
                q03.h(12.0f, 8.0f);
                q03.l(5.0f);
                q03.g(4.28f, 2.54f);
                q03.g(0.72f, -1.21f);
                q03.g(-3.5f, -2.08f);
                q03.f(13.5f, 8.0f);
                q03.f(12.0f, 8.0f);
                q03.a();
                C1277d.a(c1277d3, q03.f6533d, c1025q3);
                c1278e3 = c1277d3.b();
                AbstractC1226a.f11620j = c1278e3;
            }
            r0 r0Var3 = new r0("history", R.string.tab_history, c1278e3);
            C1278e c1278e4 = AbstractC0618a.f7526o;
            if (c1278e4 == null) {
                C1277d c1277d4 = new C1277d("Filled.Settings", false);
                int i12 = AbstractC1270A.f11751a;
                C1025Q c1025q4 = new C1025Q(C1048t.f10580b);
                Q0 q04 = new Q0(1);
                q04.h(19.14f, 12.94f);
                q04.c(0.04f, -0.3f, 0.06f, -0.61f, 0.06f, -0.94f);
                q04.c(0.0f, -0.32f, -0.02f, -0.64f, -0.07f, -0.94f);
                q04.g(2.03f, -1.58f);
                q04.c(0.18f, -0.14f, 0.23f, -0.41f, 0.12f, -0.61f);
                q04.g(-1.92f, -3.32f);
                q04.c(-0.12f, -0.22f, -0.37f, -0.29f, -0.59f, -0.22f);
                q04.g(-2.39f, 0.96f);
                q04.c(-0.5f, -0.38f, -1.03f, -0.7f, -1.62f, -0.94f);
                q04.f(14.4f, 2.81f);
                q04.c(-0.04f, -0.24f, -0.24f, -0.41f, -0.48f, -0.41f);
                q04.e(-3.84f);
                q04.c(-0.24f, 0.0f, -0.43f, 0.17f, -0.47f, 0.41f);
                q04.f(9.25f, 5.35f);
                q04.b(8.66f, 5.59f, 8.12f, 5.92f, 7.63f, 6.29f);
                q04.f(5.24f, 5.33f);
                q04.c(-0.22f, -0.08f, -0.47f, 0.0f, -0.59f, 0.22f);
                q04.f(2.74f, 8.87f);
                q04.b(2.62f, 9.08f, 2.66f, 9.34f, 2.86f, 9.48f);
                q04.g(2.03f, 1.58f);
                q04.b(4.84f, 11.36f, 4.8f, 11.69f, 4.8f, 12.0f);
                q04.j(0.02f, 0.64f, 0.07f, 0.94f);
                q04.g(-2.03f, 1.58f);
                q04.c(-0.18f, 0.14f, -0.23f, 0.41f, -0.12f, 0.61f);
                q04.g(1.92f, 3.32f);
                q04.c(0.12f, 0.22f, 0.37f, 0.29f, 0.59f, 0.22f);
                q04.g(2.39f, -0.96f);
                q04.c(0.5f, 0.38f, 1.03f, 0.7f, 1.62f, 0.94f);
                q04.g(0.36f, 2.54f);
                q04.c(0.05f, 0.24f, 0.24f, 0.41f, 0.48f, 0.41f);
                q04.e(3.84f);
                q04.c(0.24f, 0.0f, 0.44f, -0.17f, 0.47f, -0.41f);
                q04.g(0.36f, -2.54f);
                q04.c(0.59f, -0.24f, 1.13f, -0.56f, 1.62f, -0.94f);
                q04.g(2.39f, 0.96f);
                q04.c(0.22f, 0.08f, 0.47f, 0.0f, 0.59f, -0.22f);
                q04.g(1.92f, -3.32f);
                q04.c(0.12f, -0.22f, 0.07f, -0.47f, -0.12f, -0.61f);
                q04.f(19.14f, 12.94f);
                q04.a();
                q04.h(12.0f, 15.6f);
                q04.c(-1.98f, 0.0f, -3.6f, -1.62f, -3.6f, -3.6f);
                q04.j(1.62f, -3.6f, 3.6f, -3.6f);
                q04.j(3.6f, 1.62f, 3.6f, 3.6f);
                q04.i(13.98f, 15.6f, 12.0f, 15.6f);
                q04.a();
                C1277d.a(c1277d4, q04.f6533d, c1025q4);
                c1278e4 = c1277d4.b();
                AbstractC0618a.f7526o = c1278e4;
            }
            List f02 = AbstractC0645n.f0(r0Var, r0Var2, r0Var3, new r0("settings", R.string.tab_settings, c1278e4));
            V3 v34 = v32;
            C0608l c0608l = (C0608l) C0550d.u(d5.f7213D, null, null, c0576q, 48, 2).getValue();
            int i13 = 0;
            AbstractC0418n3.a(null, null, AbstractC0624f.b(-1567824941, new C1490h(f02, (c0608l == null || (xVar = c0608l.f7291e) == null) ? null : xVar.f7343j, d5, i13), c0576q), AbstractC0624f.b(-486016654, new C1491i(i13, v34), c0576q), null, 0, 0L, 0L, null, AbstractC0624f.b(1616572233, new C1498p(d5, i13, q0Var), c0576q), c0576q, 805309824);
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new C1483a(q0Var, str, interfaceC1084a, i4, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x036d, code lost:
    
        if (n3.i.a(r77.M(), java.lang.Integer.valueOf(r1)) == false) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final v2.q0 r72, final boolean r73, final java.lang.String r74, final m3.InterfaceC1084a r75, final m3.InterfaceC1086c r76, S.C0576q r77, final int r78) {
        /*
            Method dump skipped, instructions count: 1804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.p.c(v2.q0, boolean, java.lang.String, m3.a, m3.c, S.q, int):void");
    }

    public static final void d(C1259p c1259p, e0.q qVar, InterfaceC1373B interfaceC1373B, String str, C0619a c0619a, C0576q c0576q, int i4) {
        int i5;
        String str2;
        c0576q.Z(-310686752);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0576q.f(c1259p) : c0576q.h(c1259p) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.f(qVar) ? 32 : 16;
        }
        if ((i4 & Function.USE_VARARGS) == 0) {
            i5 |= c0576q.h(interfaceC1373B) ? Function.MAX_NARGS : 128;
        }
        int i6 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i6 |= c0576q.h(c0619a) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0576q.D()) {
            c0576q.R();
            str2 = str;
        } else {
            e(y0.d(c1259p, "Crossfade", c0576q, (i6 & 14) | ((i6 >> 6) & 112)), qVar, interfaceC1373B, null, c0619a, c0576q, i6 & 58352);
            str2 = "Crossfade";
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new C0375g2(c1259p, qVar, interfaceC1373B, str2, c0619a, i4, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0189, code lost:
    
        if (((r10 & ((~r10) << 6)) & (-9187201950435737472L)) == 0) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x018b, code lost:
    
        r20 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(u.u0 r23, e0.q r24, u.InterfaceC1373B r25, m3.InterfaceC1086c r26, a0.C0619a r27, S.C0576q r28, int r29) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.p.e(u.u0, e0.q, u.B, m3.c, a0.a, S.q, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0212, code lost:
    
        if (n3.i.a(r72.M(), java.lang.Integer.valueOf(r12)) == false) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0619 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x071a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x08a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x09ea  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0a0a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0aa6  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0abc  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0b2d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0b7c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0c7b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0c84 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0cf8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0d00 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0d2f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0c7d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0ba9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0648 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(v2.q0 r69, m3.InterfaceC1088e r70, m3.InterfaceC1086c r71, S.C0576q r72, int r73) {
        /*
            Method dump skipped, instructions count: 3493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.p.f(v2.q0, m3.e, m3.c, S.q, int):void");
    }

    public static final void g(InterfaceC1086c interfaceC1086c, C0817f c0817f, Z z4, Context context) {
        z4.setValue(Boolean.TRUE);
        if (O3.b.s(context, "android.permission.RECORD_AUDIO") == 0) {
            interfaceC1086c.j("memo");
        } else {
            c0817f.W("android.permission.RECORD_AUDIO");
        }
    }

    public static final long h(int i4) {
        long j2 = (i4 << 32) | (0 & 4294967295L);
        int i5 = C1414a.f12596n;
        return j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final m3.InterfaceC1084a r37, final java.lang.String r38, float r39, boolean r40, float r41, final r0.C1278e r42, long r43, long r45, long r47, S.C0576q r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.p.i(m3.a, java.lang.String, float, boolean, float, r0.e, long, long, long, S.q, int, int):void");
    }

    public static final void j(final float f4, final boolean z4, final long j2, final e0.q qVar, C0576q c0576q, final int i4) {
        int i5;
        c0576q.Z(-427492631);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.c(f4) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.g(z4) ? 32 : 16;
        }
        if ((i4 & Function.USE_VARARGS) == 0) {
            i5 |= c0576q.e(j2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0576q.f(qVar) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0576q.D()) {
            c0576q.R();
        } else {
            final H f5 = AbstractC1385d.f(AbstractC1385d.n("wave", c0576q, 0), 0.0f, 6.2831855f, AbstractC1385d.m(AbstractC1385d.p(1200, 0, AbstractC1372A.f12276d, 2), 0, 6), "ph", c0576q, 28728, 0);
            c0576q.X(651765461);
            boolean f6 = ((i5 & 14) == 4) | ((i5 & 112) == 32) | c0576q.f(f5) | ((i5 & 896) == 256);
            Object M = c0576q.M();
            if (f6 || M == C0568m.f6589a) {
                M = new InterfaceC1086c() { // from class: w2.z
                    @Override // m3.InterfaceC1086c
                    public final Object j(Object obj) {
                        float f7;
                        InterfaceC1099d interfaceC1099d = (InterfaceC1099d) obj;
                        n3.i.f("$this$Canvas", interfaceC1099d);
                        float d4 = k0.f.d(interfaceC1099d.h()) / (28 * 2.0f);
                        int i6 = 0;
                        while (i6 < 28) {
                            if (z4) {
                                f7 = ((f4 + 0.35f) * Math.abs((float) Math.sin((i6 * 0.45f) + ((Number) f5.f12307f.getValue()).floatValue())) * 0.5f) + 0.18f;
                            } else {
                                f7 = 0.08f;
                            }
                            float b4 = k0.f.b(interfaceC1099d.h()) * AbstractC1300a.q(f7, 0.06f, 1.0f);
                            float f8 = 2;
                            float f9 = d4 / f8;
                            interfaceC1099d.k(j2, AbstractC0509w.c((i6 * 2 * d4) + f9, (k0.f.b(interfaceC1099d.h()) - b4) / f8), O3.l.e(d4, b4), O3.b.c(f9, f9), C1102g.f10973a, 1.0f, null, 3);
                            i6++;
                            d4 = d4;
                        }
                        return Z2.y.f7513a;
                    }
                };
                c0576q.h0(M);
            }
            c0576q.q(false);
            AbstractC1305d.f(qVar, (InterfaceC1086c) M, c0576q, (i5 >> 9) & 14);
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new InterfaceC1088e() { // from class: w2.A
                @Override // m3.InterfaceC1088e
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Y3 = C0550d.Y(i4 | 1);
                    long j4 = j2;
                    e0.q qVar2 = qVar;
                    r2.p.j(f4, z4, j4, qVar2, (C0576q) obj, Y3);
                    return Z2.y.f7513a;
                }
            };
        }
    }

    public static final void k(String str, C0817f c0817f, q0 q0Var, String str2, EnumC1367c enumC1367c) {
        String str3;
        Intent putExtra = new Intent("android.speech.action.RECOGNIZE_SPEECH").putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        int ordinal = enumC1367c.ordinal();
        if (ordinal == 0) {
            str3 = "en-US";
        } else if (ordinal == 1) {
            str3 = "fr-FR";
        } else {
            if (ordinal != 2) {
                throw new D3.z();
            }
            str3 = "ar";
        }
        Intent putExtra2 = putExtra.putExtra("android.speech.extra.LANGUAGE", str3).putExtra("android.speech.extra.PREFER_OFFLINE", true).putExtra("android.speech.extra.PROMPT", str);
        n3.i.e("putExtra(...)", putExtra2);
        try {
            c0817f.W(putExtra2);
        } catch (ActivityNotFoundException unused) {
            q0Var.f(str2);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(w0.y r8, f3.AbstractC0862a r9) {
        /*
            boolean r0 = r9 instanceof w.C1510c
            if (r0 == 0) goto L13
            r0 = r9
            w.c r0 = (w.C1510c) r0
            int r1 = r0.f13322i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13322i = r1
            goto L18
        L13:
            w.c r0 = new w.c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f13321h
            e3.a r1 = e3.a.f9717d
            int r2 = r0.f13322i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            w0.y r8 = r0.g
            P1.AbstractC0509w.c0(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            P1.AbstractC0509w.c0(r9)
        L34:
            r0.g = r8
            r0.f13322i = r3
            w0.h r9 = w0.EnumC1526h.f13380e
            java.lang.Object r9 = r8.a(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            w0.g r9 = (w0.C1525g) r9
            int r2 = r9.f13377b
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.lang.Object r9 = r9.f13376a
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            w0.p r6 = (w0.C1534p) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L34
            boolean r7 = r6.f13395h
            if (r7 != 0) goto L34
            boolean r6 = r6.f13392d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.p.l(w0.y, f3.a):java.lang.Object");
    }

    public static final boolean m(String str) {
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            if (n3.i.g(charAt, 128) >= 0 || Character.isLetter(charAt)) {
                return true;
            }
        }
        return false;
    }

    public static final long n(String str) {
        w3.c cVar;
        long t4;
        char charAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int i4 = w3.a.g;
        char charAt2 = str.charAt(0);
        int i5 = (charAt2 == '+' || charAt2 == '-') ? 1 : 0;
        boolean z4 = i5 > 0 && str.length() > 0 && AbstractC1305d.D(str.charAt(0), '-', false);
        if (length <= i5) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i5) != 'P') {
            throw new IllegalArgumentException();
        }
        int i6 = i5 + 1;
        if (i6 == length) {
            throw new IllegalArgumentException();
        }
        w3.c cVar2 = null;
        long j2 = 0;
        boolean z5 = false;
        while (i6 < length) {
            if (str.charAt(i6) != 'T') {
                int i7 = i6;
                while (i7 < str.length() && (('0' <= (charAt = str.charAt(i7)) && charAt < ':') || v3.n.T("+-.", charAt))) {
                    i7++;
                }
                String substring = str.substring(i6, i7);
                n3.i.e("substring(...)", substring);
                if (substring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = substring.length() + i6;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(substring));
                }
                char charAt3 = str.charAt(length2);
                int i8 = length2 + 1;
                if (z5) {
                    if (charAt3 == 'H') {
                        cVar = w3.c.f14162i;
                    } else if (charAt3 == 'M') {
                        cVar = w3.c.f14161h;
                    } else {
                        if (charAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + charAt3);
                        }
                        cVar = w3.c.g;
                    }
                } else {
                    if (charAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + charAt3);
                    }
                    cVar = w3.c.f14163j;
                }
                if (cVar2 != null && cVar2.compareTo(cVar) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int Y3 = v3.n.Y(substring, '.', 0, false, 6);
                if (cVar != w3.c.g || Y3 <= 0) {
                    j2 = w3.a.e(j2, D(z(substring), cVar));
                } else {
                    String substring2 = substring.substring(0, Y3);
                    n3.i.e("substring(...)", substring2);
                    long e4 = w3.a.e(j2, D(z(substring2), cVar));
                    String substring3 = substring.substring(Y3);
                    n3.i.e("substring(...)", substring3);
                    double parseDouble = Double.parseDouble(substring3);
                    double s4 = F.s(parseDouble, cVar, w3.c.f14159e);
                    if (Double.isNaN(s4)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    long M = AbstractC1226a.M(s4);
                    if (-4611686018426999999L > M || M >= 4611686018427000000L) {
                        t4 = t(AbstractC1226a.M(F.s(parseDouble, cVar, w3.c.f14160f)));
                    } else {
                        t4 = M << 1;
                        int i9 = w3.a.g;
                        int i10 = w3.b.f14158a;
                    }
                    j2 = w3.a.e(e4, t4);
                }
                cVar2 = cVar;
                i6 = i8;
            } else {
                if (z5 || (i6 = i6 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z5 = true;
            }
        }
        if (!z4) {
            return j2;
        }
        long j4 = ((-(j2 >> 1)) << 1) + (((int) j2) & 1);
        int i11 = w3.b.f14158a;
        return j4;
    }

    public static final void o(C1707c c1707c, C1534p c1534p) {
        boolean a4 = AbstractC1532n.a(c1534p);
        C1706b c1706b = c1707c.f14473b;
        C1706b c1706b2 = c1707c.f14472a;
        if (a4) {
            C1705a[] c1705aArr = c1706b2.f14468d;
            AbstractC0643l.g0(c1705aArr, 0, c1705aArr.length);
            c1706b2.f14469e = 0;
            C1705a[] c1705aArr2 = c1706b.f14468d;
            AbstractC0643l.g0(c1705aArr2, 0, c1705aArr2.length);
            c1706b.f14469e = 0;
            c1707c.f14474c = 0L;
        }
        boolean c4 = AbstractC1532n.c(c1534p);
        long j2 = c1534p.f13390b;
        if (!c4) {
            List list = c1534p.k;
            if (list == null) {
                list = a3.v.f7629d;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C1521c c1521c = (C1521c) list.get(i4);
                long j4 = c1521c.f13359a;
                long j5 = c1521c.f13361c;
                c1706b2.a(j4, k0.c.d(j5));
                c1706b.a(j4, k0.c.e(j5));
            }
            long j6 = c1534p.l;
            c1706b2.a(j2, k0.c.d(j6));
            c1706b.a(j2, k0.c.e(j6));
        }
        if (AbstractC1532n.c(c1534p) && j2 - c1707c.f14474c > 40) {
            C1705a[] c1705aArr3 = c1706b2.f14468d;
            AbstractC0643l.g0(c1705aArr3, 0, c1705aArr3.length);
            c1706b2.f14469e = 0;
            C1705a[] c1705aArr4 = c1706b.f14468d;
            AbstractC0643l.g0(c1705aArr4, 0, c1705aArr4.length);
            c1706b.f14469e = 0;
            c1707c.f14474c = 0L;
        }
        c1707c.f14474c = j2;
    }

    public static final void p(long j2, W w4) {
        if (w4 == W.f14296d) {
            if (X0.a.g(j2) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
            }
        } else if (X0.a.h(j2) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static Handler q(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return s1.f.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e5) {
            e = e5;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e6) {
            e = e6;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final float r(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f4 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            f4 += fArr[i4] * fArr2[i4];
        }
        return f4;
    }

    public static final long s(long j2) {
        long j4 = (j2 << 1) + 1;
        int i4 = w3.a.g;
        int i5 = w3.b.f14158a;
        return j4;
    }

    public static final long t(long j2) {
        if (-4611686018426L > j2 || j2 >= 4611686018427L) {
            return s(AbstractC1300a.s(j2, -4611686018427387903L, 4611686018427387903L));
        }
        long j4 = (j2 * 1000000) << 1;
        int i4 = w3.a.g;
        int i5 = w3.b.f14158a;
        return j4;
    }

    public static Intent u(Context context, long j2, String str, EnumC1367c enumC1367c, boolean z4) {
        n3.i.f("context", context);
        n3.i.f("message", str);
        n3.i.f("lang", enumC1367c);
        Intent putExtra = new Intent(context, (Class<?>) ReminderCallActivity.class).addFlags(805306368).putExtra("id", j2).putExtra("msg", str).putExtra("lang", enumC1367c.f12255d).putExtra("answer", z4);
        n3.i.e("putExtra(...)", putExtra);
        return putExtra;
    }

    public static final boolean v(Context context) {
        Object t4;
        boolean isRoleHeld;
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                isRoleHeld = v.D.b(context.getSystemService(v.D.j())).isRoleHeld("android.app.role.ASSISTANT");
                t4 = Boolean.valueOf(isRoleHeld);
            } catch (Throwable th) {
                t4 = AbstractC0509w.t(th);
            }
            Object obj = Boolean.FALSE;
            if (t4 instanceof Z2.k) {
                t4 = obj;
            }
            if (((Boolean) t4).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static u3.e w(InterfaceC1088e interfaceC1088e) {
        u3.e eVar = new u3.e();
        eVar.f12821f = AbstractC0509w.s(eVar, eVar, interfaceC1088e);
        return eVar;
    }

    public static final int x(C.q qVar, W w4) {
        return (int) (w4 == W.f14296d ? qVar.f752p & 4294967295L : qVar.f752p >> 32);
    }

    public static final void y(Context context) {
        Object t4;
        Iterator it = AbstractC0645n.f0(new Intent("android.settings.MANAGE_DEFAULT_APPS_SETTINGS"), new Intent("android.settings.VOICE_INPUT_SETTINGS"), new Intent("android.settings.SETTINGS")).iterator();
        while (it.hasNext()) {
            try {
                context.startActivity(((Intent) it.next()).addFlags(268435456));
                t4 = Z2.y.f7513a;
            } catch (Throwable th) {
                t4 = AbstractC0509w.t(th);
            }
            if (!(t4 instanceof Z2.k)) {
                return;
            }
        }
    }

    public static final long z(String str) {
        int length = str.length();
        int i4 = (length <= 0 || !v3.n.T("+-", str.charAt(0))) ? 0 : 1;
        if (length - i4 > 16) {
            Iterable dVar = new s3.d(i4, v3.n.W(str), 1);
            if (!(dVar instanceof Collection) || !((Collection) dVar).isEmpty()) {
                s3.c it = dVar.iterator();
                while (it.f12097f) {
                    char charAt = str.charAt(it.a());
                    if ('0' <= charAt && charAt < ':') {
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (v3.u.P(str, "+")) {
            str = v3.n.U(1, str);
        }
        return Long.parseLong(str);
    }
}
