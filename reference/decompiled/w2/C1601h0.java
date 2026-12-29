package w2;

import P.AbstractC0382h3;
import P.C0469w1;
import S.C0568m;
import S.C0576q;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;

/* renamed from: w2.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1601h0 implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0469w1 f14019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.Z f14020f;
    public final /* synthetic */ S.Z g;

    public /* synthetic */ C1601h0(C0469w1 c0469w1, S.Z z4, S.Z z5, int i4) {
        this.f14018d = i4;
        this.f14019e = c0469w1;
        this.f14020f = z4;
        this.g = z5;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f14018d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    c0576q.X(562675309);
                    final C0469w1 c0469w1 = this.f14019e;
                    boolean f4 = c0576q.f(c0469w1);
                    Object M = c0576q.M();
                    if (f4 || M == C0568m.f6589a) {
                        final S.Z z4 = this.f14020f;
                        final S.Z z5 = this.g;
                        final int i4 = 0;
                        M = new InterfaceC1084a() { // from class: w2.g0
                            @Override // m3.InterfaceC1084a
                            public final Object b() {
                                LocalTime of;
                                switch (i4) {
                                    case 0:
                                        Long b4 = c0469w1.b();
                                        if (b4 != null) {
                                            z4.setValue(Instant.ofEpochMilli(b4.longValue()).atZone(ZoneOffset.UTC).toLocalDate());
                                        }
                                        z5.setValue(Boolean.FALSE);
                                        break;
                                    default:
                                        Long b5 = c0469w1.b();
                                        if (b5 != null) {
                                            LocalDate localDate = Instant.ofEpochMilli(b5.longValue()).atZone(ZoneOffset.UTC).toLocalDate();
                                            S.Z z6 = z4;
                                            LocalDateTime localDateTime = (LocalDateTime) z6.getValue();
                                            if (localDateTime == null || (of = localDateTime.toLocalTime()) == null) {
                                                of = LocalTime.of(9, 0);
                                            }
                                            z6.setValue(localDate.atTime(of));
                                        }
                                        z5.setValue(Boolean.FALSE);
                                        break;
                                }
                                return Z2.y.f7513a;
                            }
                        };
                        c0576q.h0(M);
                    }
                    c0576q.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M, null, false, null, null, null, null, null, null, AbstractC1598g.f13960D, c0576q, 805306368, 510);
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    c0576q2.X(755149377);
                    final C0469w1 c0469w12 = this.f14019e;
                    boolean f5 = c0576q2.f(c0469w12);
                    Object M4 = c0576q2.M();
                    if (f5 || M4 == C0568m.f6589a) {
                        final S.Z z6 = this.f14020f;
                        final S.Z z7 = this.g;
                        final int i5 = 1;
                        M4 = new InterfaceC1084a() { // from class: w2.g0
                            @Override // m3.InterfaceC1084a
                            public final Object b() {
                                LocalTime of;
                                switch (i5) {
                                    case 0:
                                        Long b4 = c0469w12.b();
                                        if (b4 != null) {
                                            z6.setValue(Instant.ofEpochMilli(b4.longValue()).atZone(ZoneOffset.UTC).toLocalDate());
                                        }
                                        z7.setValue(Boolean.FALSE);
                                        break;
                                    default:
                                        Long b5 = c0469w12.b();
                                        if (b5 != null) {
                                            LocalDate localDate = Instant.ofEpochMilli(b5.longValue()).atZone(ZoneOffset.UTC).toLocalDate();
                                            S.Z z62 = z6;
                                            LocalDateTime localDateTime = (LocalDateTime) z62.getValue();
                                            if (localDateTime == null || (of = localDateTime.toLocalTime()) == null) {
                                                of = LocalTime.of(9, 0);
                                            }
                                            z62.setValue(localDate.atTime(of));
                                        }
                                        z7.setValue(Boolean.FALSE);
                                        break;
                                }
                                return Z2.y.f7513a;
                            }
                        };
                        c0576q2.h0(M4);
                    }
                    c0576q2.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M4, null, false, null, null, null, null, null, null, AbstractC1604j.g, c0576q2, 805306368, 510);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
