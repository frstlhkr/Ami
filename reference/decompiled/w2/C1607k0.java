package w2;

import P.AbstractC0382h3;
import P.R4;
import S.C0568m;
import S.C0576q;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;

/* renamed from: w2.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1607k0 implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ R4 f14045e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.Z f14046f;
    public final /* synthetic */ S.Z g;

    public /* synthetic */ C1607k0(R4 r4, S.Z z4, S.Z z5, int i4) {
        this.f14044d = i4;
        this.f14045e = r4;
        this.f14046f = z4;
        this.g = z5;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f14044d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    c0576q.X(562696157);
                    final R4 r4 = this.f14045e;
                    boolean h4 = c0576q.h(r4);
                    Object M = c0576q.M();
                    if (h4 || M == C0568m.f6589a) {
                        final S.Z z4 = this.f14046f;
                        final S.Z z5 = this.g;
                        final int i4 = 0;
                        M = new InterfaceC1084a() { // from class: w2.j0
                            @Override // m3.InterfaceC1084a
                            public final Object b() {
                                LocalDate now;
                                switch (i4) {
                                    case 0:
                                        R4 r42 = r4;
                                        z4.setValue(LocalTime.of(r42.a(), r42.f4476e.g()));
                                        z5.setValue(Boolean.FALSE);
                                        break;
                                    default:
                                        R4 r43 = r4;
                                        LocalTime of = LocalTime.of(r43.a(), r43.f4476e.g());
                                        S.Z z6 = z4;
                                        LocalDateTime localDateTime = (LocalDateTime) z6.getValue();
                                        if (localDateTime == null || (now = localDateTime.toLocalDate()) == null) {
                                            now = LocalDate.now();
                                        }
                                        LocalDateTime atTime = now.atTime(of);
                                        if (((LocalDateTime) z6.getValue()) == null && !atTime.isAfter(LocalDateTime.now())) {
                                            atTime = atTime.plusDays(1L);
                                        }
                                        z6.setValue(atTime);
                                        z5.setValue(Boolean.FALSE);
                                        break;
                                }
                                return Z2.y.f7513a;
                            }
                        };
                        c0576q.h0(M);
                    }
                    c0576q.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M, null, false, null, null, null, null, null, null, AbstractC1598g.f13962F, c0576q, 805306368, 510);
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    c0576q2.X(755177278);
                    final R4 r42 = this.f14045e;
                    boolean h5 = c0576q2.h(r42);
                    Object M4 = c0576q2.M();
                    if (h5 || M4 == C0568m.f6589a) {
                        final S.Z z6 = this.f14046f;
                        final S.Z z7 = this.g;
                        final int i5 = 1;
                        M4 = new InterfaceC1084a() { // from class: w2.j0
                            @Override // m3.InterfaceC1084a
                            public final Object b() {
                                LocalDate now;
                                switch (i5) {
                                    case 0:
                                        R4 r422 = r42;
                                        z6.setValue(LocalTime.of(r422.a(), r422.f4476e.g()));
                                        z7.setValue(Boolean.FALSE);
                                        break;
                                    default:
                                        R4 r43 = r42;
                                        LocalTime of = LocalTime.of(r43.a(), r43.f4476e.g());
                                        S.Z z62 = z6;
                                        LocalDateTime localDateTime = (LocalDateTime) z62.getValue();
                                        if (localDateTime == null || (now = localDateTime.toLocalDate()) == null) {
                                            now = LocalDate.now();
                                        }
                                        LocalDateTime atTime = now.atTime(of);
                                        if (((LocalDateTime) z62.getValue()) == null && !atTime.isAfter(LocalDateTime.now())) {
                                            atTime = atTime.plusDays(1L);
                                        }
                                        z62.setValue(atTime);
                                        z7.setValue(Boolean.FALSE);
                                        break;
                                }
                                return Z2.y.f7513a;
                            }
                        };
                        c0576q2.h0(M4);
                    }
                    c0576q2.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M4, null, false, null, null, null, null, null, null, AbstractC1604j.f14036i, c0576q2, 805306368, 510);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
