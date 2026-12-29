package w2;

import P.AbstractC0431p4;
import S.C0576q;
import com.ami.assistant.R;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import m3.InterfaceC1088e;

/* renamed from: w2.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1619q0 implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2.e f14081e;

    public /* synthetic */ C1619q0(p2.e eVar, int i4) {
        this.f14080d = i4;
        this.f14081e = eVar;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        switch (this.f14080d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    AbstractC0431p4.b(this.f14081e.f11531b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    AbstractC0431p4.b(this.f14081e.f11531b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                }
                break;
            default:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q3.D()) {
                    c0576q3.R();
                } else {
                    p2.e eVar = this.f14081e;
                    Long l = eVar.f11544r;
                    String format = Instant.ofEpochMilli(l != null ? l.longValue() : eVar.f11532c).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT));
                    n3.i.e("format(...)", format);
                    AbstractC0431p4.b(u0.c.N(R.string.delivered_at, new Object[]{format}, c0576q3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q3, 0, 0, 131070);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
