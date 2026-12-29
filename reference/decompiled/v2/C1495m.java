package v2;

import S.C0568m;
import S.C0576q;
import X1.C0608l;
import android.net.Uri;
import android.os.Bundle;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import m3.InterfaceC1090g;
import r1.AbstractC1300a;
import r2.AbstractC1305d;
import t.C1340h;

/* renamed from: v2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1495m implements InterfaceC1090g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f13209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X1.D f13210f;

    public /* synthetic */ C1495m(q0 q0Var, X1.D d4, int i4) {
        this.f13208d = i4;
        this.f13209e = q0Var;
        this.f13210f = d4;
    }

    @Override // m3.InterfaceC1090g
    public final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f13208d) {
            case 0:
                C0576q c0576q = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("it", (C0608l) obj2);
                c0576q.X(1266184394);
                final X1.D d4 = this.f13210f;
                boolean h4 = c0576q.h(d4);
                Object M = c0576q.M();
                if (h4 || M == C0568m.f6589a) {
                    final int i4 = 1;
                    M = new InterfaceC1086c() { // from class: v2.l
                        @Override // m3.InterfaceC1086c
                        public final Object j(Object obj5) {
                            switch (i4) {
                                case 0:
                                    String str = (String) obj5;
                                    n3.i.f("it", str);
                                    X1.D.m(d4, str, null, 6);
                                    break;
                                case 1:
                                    String str2 = (String) obj5;
                                    n3.i.f("it", str2);
                                    X1.D.m(d4, str2, null, 6);
                                    break;
                                case 2:
                                    String str3 = (String) obj5;
                                    n3.i.f("it", str3);
                                    X1.D.m(d4, str3, null, 6);
                                    break;
                                case 3:
                                    String str4 = (String) obj5;
                                    n3.i.f("it", str4);
                                    X1.D.m(d4, str4, null, 6);
                                    break;
                                default:
                                    X1.D.m(d4, "edit/" + ((Long) obj5).longValue(), null, 6);
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q.h0(M);
                }
                c0576q.q(false);
                AbstractC1300a.e(this.f13209e, (InterfaceC1086c) M, c0576q, 0);
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("it", (C0608l) obj2);
                c0576q2.X(1266187660);
                final X1.D d5 = this.f13210f;
                boolean h5 = c0576q2.h(d5);
                Object M4 = c0576q2.M();
                S.T t4 = C0568m.f6589a;
                if (h5 || M4 == t4) {
                    final int i5 = 0;
                    M4 = new InterfaceC1084a() { // from class: v2.n
                        @Override // m3.InterfaceC1084a
                        public final Object b() {
                            switch (i5) {
                                case 0:
                                    d5.n();
                                    break;
                                case 1:
                                    d5.n();
                                    break;
                                case 2:
                                    d5.n();
                                    break;
                                case 3:
                                    d5.n();
                                    break;
                                case 4:
                                    d5.n();
                                    break;
                                case 5:
                                    d5.n();
                                    break;
                                case 6:
                                    d5.n();
                                    break;
                                default:
                                    d5.n();
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q2.h0(M4);
                }
                InterfaceC1084a interfaceC1084a = (InterfaceC1084a) M4;
                c0576q2.q(false);
                c0576q2.X(1266188714);
                boolean h6 = c0576q2.h(d5);
                Object M5 = c0576q2.M();
                if (h6 || M5 == t4) {
                    final int i6 = 2;
                    M5 = new InterfaceC1086c() { // from class: v2.l
                        @Override // m3.InterfaceC1086c
                        public final Object j(Object obj5) {
                            switch (i6) {
                                case 0:
                                    String str = (String) obj5;
                                    n3.i.f("it", str);
                                    X1.D.m(d5, str, null, 6);
                                    break;
                                case 1:
                                    String str2 = (String) obj5;
                                    n3.i.f("it", str2);
                                    X1.D.m(d5, str2, null, 6);
                                    break;
                                case 2:
                                    String str3 = (String) obj5;
                                    n3.i.f("it", str3);
                                    X1.D.m(d5, str3, null, 6);
                                    break;
                                case 3:
                                    String str4 = (String) obj5;
                                    n3.i.f("it", str4);
                                    X1.D.m(d5, str4, null, 6);
                                    break;
                                default:
                                    X1.D.m(d5, "edit/" + ((Long) obj5).longValue(), null, 6);
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q2.h0(M5);
                }
                c0576q2.q(false);
                AbstractC1300a.g(this.f13209e, interfaceC1084a, (InterfaceC1086c) M5, c0576q2, 0);
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("it", (C0608l) obj2);
                c0576q3.X(1266192012);
                final X1.D d6 = this.f13210f;
                boolean h7 = c0576q3.h(d6);
                Object M6 = c0576q3.M();
                if (h7 || M6 == C0568m.f6589a) {
                    final int i7 = 1;
                    M6 = new InterfaceC1084a() { // from class: v2.n
                        @Override // m3.InterfaceC1084a
                        public final Object b() {
                            switch (i7) {
                                case 0:
                                    d6.n();
                                    break;
                                case 1:
                                    d6.n();
                                    break;
                                case 2:
                                    d6.n();
                                    break;
                                case 3:
                                    d6.n();
                                    break;
                                case 4:
                                    d6.n();
                                    break;
                                case 5:
                                    d6.n();
                                    break;
                                case 6:
                                    d6.n();
                                    break;
                                default:
                                    d6.n();
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q3.h0(M6);
                }
                c0576q3.q(false);
                AbstractC1300a.d(this.f13209e, (InterfaceC1084a) M6, c0576q3, 0);
                break;
            case 3:
                C0576q c0576q4 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("it", (C0608l) obj2);
                c0576q4.X(1266195468);
                final X1.D d7 = this.f13210f;
                boolean h8 = c0576q4.h(d7);
                Object M7 = c0576q4.M();
                if (h8 || M7 == C0568m.f6589a) {
                    final int i8 = 2;
                    M7 = new InterfaceC1084a() { // from class: v2.n
                        @Override // m3.InterfaceC1084a
                        public final Object b() {
                            switch (i8) {
                                case 0:
                                    d7.n();
                                    break;
                                case 1:
                                    d7.n();
                                    break;
                                case 2:
                                    d7.n();
                                    break;
                                case 3:
                                    d7.n();
                                    break;
                                case 4:
                                    d7.n();
                                    break;
                                case 5:
                                    d7.n();
                                    break;
                                case 6:
                                    d7.n();
                                    break;
                                default:
                                    d7.n();
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q4.h0(M7);
                }
                c0576q4.q(false);
                AbstractC1300a.c(this.f13209e, (InterfaceC1084a) M7, c0576q4, 0);
                break;
            case 4:
                C0576q c0576q5 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("it", (C0608l) obj2);
                c0576q5.X(1266198860);
                final X1.D d8 = this.f13210f;
                boolean h9 = c0576q5.h(d8);
                Object M8 = c0576q5.M();
                if (h9 || M8 == C0568m.f6589a) {
                    final int i9 = 3;
                    M8 = new InterfaceC1084a() { // from class: v2.n
                        @Override // m3.InterfaceC1084a
                        public final Object b() {
                            switch (i9) {
                                case 0:
                                    d8.n();
                                    break;
                                case 1:
                                    d8.n();
                                    break;
                                case 2:
                                    d8.n();
                                    break;
                                case 3:
                                    d8.n();
                                    break;
                                case 4:
                                    d8.n();
                                    break;
                                case 5:
                                    d8.n();
                                    break;
                                case 6:
                                    d8.n();
                                    break;
                                default:
                                    d8.n();
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q5.h0(M8);
                }
                c0576q5.q(false);
                AbstractC1305d.i(this.f13209e, (InterfaceC1084a) M8, c0576q5, 0);
                break;
            case 5:
                C0576q c0576q6 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("it", (C0608l) obj2);
                c0576q6.X(1266201996);
                final X1.D d9 = this.f13210f;
                boolean h10 = c0576q6.h(d9);
                Object M9 = c0576q6.M();
                if (h10 || M9 == C0568m.f6589a) {
                    final int i10 = 4;
                    M9 = new InterfaceC1084a() { // from class: v2.n
                        @Override // m3.InterfaceC1084a
                        public final Object b() {
                            switch (i10) {
                                case 0:
                                    d9.n();
                                    break;
                                case 1:
                                    d9.n();
                                    break;
                                case 2:
                                    d9.n();
                                    break;
                                case 3:
                                    d9.n();
                                    break;
                                case 4:
                                    d9.n();
                                    break;
                                case 5:
                                    d9.n();
                                    break;
                                case 6:
                                    d9.n();
                                    break;
                                default:
                                    d9.n();
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q6.h0(M9);
                }
                c0576q6.q(false);
                AbstractC1305d.k(this.f13209e, (InterfaceC1084a) M9, c0576q6, 0);
                break;
            case 6:
                C0576q c0576q7 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("it", (C0608l) obj2);
                c0576q7.X(1266140405);
                final X1.D d10 = this.f13210f;
                boolean h11 = c0576q7.h(d10);
                Object M10 = c0576q7.M();
                S.T t5 = C0568m.f6589a;
                if (h11 || M10 == t5) {
                    M10 = new InterfaceC1088e() { // from class: v2.k
                        @Override // m3.InterfaceC1088e
                        public final Object g(Object obj5, Object obj6) {
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            String str = (String) obj6;
                            n3.i.f("text", str);
                            X1.D.m(X1.D.this, "assistant?auto=" + booleanValue + "&text=" + Uri.encode(str), null, 6);
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q7.h0(M10);
                }
                InterfaceC1088e interfaceC1088e = (InterfaceC1088e) M10;
                c0576q7.q(false);
                c0576q7.X(1266144714);
                boolean h12 = c0576q7.h(d10);
                Object M11 = c0576q7.M();
                if (h12 || M11 == t5) {
                    final int i11 = 0;
                    M11 = new InterfaceC1086c() { // from class: v2.l
                        @Override // m3.InterfaceC1086c
                        public final Object j(Object obj5) {
                            switch (i11) {
                                case 0:
                                    String str = (String) obj5;
                                    n3.i.f("it", str);
                                    X1.D.m(d10, str, null, 6);
                                    break;
                                case 1:
                                    String str2 = (String) obj5;
                                    n3.i.f("it", str2);
                                    X1.D.m(d10, str2, null, 6);
                                    break;
                                case 2:
                                    String str3 = (String) obj5;
                                    n3.i.f("it", str3);
                                    X1.D.m(d10, str3, null, 6);
                                    break;
                                case 3:
                                    String str4 = (String) obj5;
                                    n3.i.f("it", str4);
                                    X1.D.m(d10, str4, null, 6);
                                    break;
                                default:
                                    X1.D.m(d10, "edit/" + ((Long) obj5).longValue(), null, 6);
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q7.h0(M11);
                }
                c0576q7.q(false);
                r2.p.f(this.f13209e, interfaceC1088e, (InterfaceC1086c) M11, c0576q7, 0);
                break;
            case 7:
                C0608l c0608l = (C0608l) obj2;
                C0576q c0576q8 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("e", c0608l);
                Bundle d11 = c0608l.d();
                boolean z4 = d11 != null ? d11.getBoolean("auto") : false;
                Bundle d12 = c0608l.d();
                String string = d12 != null ? d12.getString("text") : null;
                if (string == null) {
                    string = "";
                }
                String str = string;
                c0576q8.X(1266163468);
                final X1.D d13 = this.f13210f;
                boolean h13 = c0576q8.h(d13);
                Object M12 = c0576q8.M();
                Object obj5 = C0568m.f6589a;
                if (h13 || M12 == obj5) {
                    final int i12 = 5;
                    M12 = new InterfaceC1084a() { // from class: v2.n
                        @Override // m3.InterfaceC1084a
                        public final Object b() {
                            switch (i12) {
                                case 0:
                                    d13.n();
                                    break;
                                case 1:
                                    d13.n();
                                    break;
                                case 2:
                                    d13.n();
                                    break;
                                case 3:
                                    d13.n();
                                    break;
                                case 4:
                                    d13.n();
                                    break;
                                case 5:
                                    d13.n();
                                    break;
                                case 6:
                                    d13.n();
                                    break;
                                default:
                                    d13.n();
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q8.h0(M12);
                }
                InterfaceC1084a interfaceC1084a2 = (InterfaceC1084a) M12;
                c0576q8.q(false);
                c0576q8.X(1266164522);
                boolean h14 = c0576q8.h(d13);
                Object M13 = c0576q8.M();
                if (h14 || M13 == obj5) {
                    final int i13 = 3;
                    M13 = new InterfaceC1086c() { // from class: v2.l
                        @Override // m3.InterfaceC1086c
                        public final Object j(Object obj52) {
                            switch (i13) {
                                case 0:
                                    String str2 = (String) obj52;
                                    n3.i.f("it", str2);
                                    X1.D.m(d13, str2, null, 6);
                                    break;
                                case 1:
                                    String str22 = (String) obj52;
                                    n3.i.f("it", str22);
                                    X1.D.m(d13, str22, null, 6);
                                    break;
                                case 2:
                                    String str3 = (String) obj52;
                                    n3.i.f("it", str3);
                                    X1.D.m(d13, str3, null, 6);
                                    break;
                                case 3:
                                    String str4 = (String) obj52;
                                    n3.i.f("it", str4);
                                    X1.D.m(d13, str4, null, 6);
                                    break;
                                default:
                                    X1.D.m(d13, "edit/" + ((Long) obj52).longValue(), null, 6);
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q8.h0(M13);
                }
                c0576q8.q(false);
                r2.p.c(this.f13209e, z4, str, interfaceC1084a2, (InterfaceC1086c) M13, c0576q8, 0);
                break;
            case 8:
                C0576q c0576q9 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("it", (C0608l) obj2);
                c0576q9.X(1266168402);
                final X1.D d14 = this.f13210f;
                boolean h15 = c0576q9.h(d14);
                Object M14 = c0576q9.M();
                if (h15 || M14 == C0568m.f6589a) {
                    final int i14 = 4;
                    M14 = new InterfaceC1086c() { // from class: v2.l
                        @Override // m3.InterfaceC1086c
                        public final Object j(Object obj52) {
                            switch (i14) {
                                case 0:
                                    String str2 = (String) obj52;
                                    n3.i.f("it", str2);
                                    X1.D.m(d14, str2, null, 6);
                                    break;
                                case 1:
                                    String str22 = (String) obj52;
                                    n3.i.f("it", str22);
                                    X1.D.m(d14, str22, null, 6);
                                    break;
                                case 2:
                                    String str3 = (String) obj52;
                                    n3.i.f("it", str3);
                                    X1.D.m(d14, str3, null, 6);
                                    break;
                                case 3:
                                    String str4 = (String) obj52;
                                    n3.i.f("it", str4);
                                    X1.D.m(d14, str4, null, 6);
                                    break;
                                default:
                                    X1.D.m(d14, "edit/" + ((Long) obj52).longValue(), null, 6);
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q9.h0(M14);
                }
                c0576q9.q(false);
                r2.F.j(this.f13209e, (InterfaceC1086c) M14, c0576q9, 0);
                break;
            case 9:
                C0576q c0576q10 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("it", (C0608l) obj2);
                c0576q10.X(1266174124);
                final X1.D d15 = this.f13210f;
                boolean h16 = c0576q10.h(d15);
                Object M15 = c0576q10.M();
                if (h16 || M15 == C0568m.f6589a) {
                    final int i15 = 6;
                    M15 = new InterfaceC1084a() { // from class: v2.n
                        @Override // m3.InterfaceC1084a
                        public final Object b() {
                            switch (i15) {
                                case 0:
                                    d15.n();
                                    break;
                                case 1:
                                    d15.n();
                                    break;
                                case 2:
                                    d15.n();
                                    break;
                                case 3:
                                    d15.n();
                                    break;
                                case 4:
                                    d15.n();
                                    break;
                                case 5:
                                    d15.n();
                                    break;
                                case 6:
                                    d15.n();
                                    break;
                                default:
                                    d15.n();
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q10.h0(M15);
                }
                c0576q10.q(false);
                AbstractC1305d.l(this.f13209e, (InterfaceC1084a) M15, c0576q10, 0);
                break;
            default:
                C0608l c0608l2 = (C0608l) obj2;
                C0576q c0576q11 = (C0576q) obj3;
                ((Number) obj4).intValue();
                n3.i.f("$this$composable", (C1340h) obj);
                n3.i.f("e", c0608l2);
                Bundle d16 = c0608l2.d();
                long j2 = d16 != null ? d16.getLong("id") : 0L;
                c0576q11.X(1266181100);
                final X1.D d17 = this.f13210f;
                boolean h17 = c0576q11.h(d17);
                Object M16 = c0576q11.M();
                if (h17 || M16 == C0568m.f6589a) {
                    final int i16 = 7;
                    M16 = new InterfaceC1084a() { // from class: v2.n
                        @Override // m3.InterfaceC1084a
                        public final Object b() {
                            switch (i16) {
                                case 0:
                                    d17.n();
                                    break;
                                case 1:
                                    d17.n();
                                    break;
                                case 2:
                                    d17.n();
                                    break;
                                case 3:
                                    d17.n();
                                    break;
                                case 4:
                                    d17.n();
                                    break;
                                case 5:
                                    d17.n();
                                    break;
                                case 6:
                                    d17.n();
                                    break;
                                default:
                                    d17.n();
                                    break;
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q11.h0(M16);
                }
                c0576q11.q(false);
                r2.F.e(this.f13209e, j2, (InterfaceC1084a) M16, c0576q11, 0);
                break;
        }
        return Z2.y.f7513a;
    }
}
