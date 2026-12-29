package u2;

import A.AbstractC0008e;
import a3.C0630D;
import com.sun.jna.Platform;
import java.time.DayOfWeek;
import m3.InterfaceC1086c;
import r2.AbstractC1305d;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T2.m f12650e;

    public /* synthetic */ I(T2.m mVar, int i4) {
        this.f12649d = i4;
        this.f12650e = mVar;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, java.util.Map] */
    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        Integer num;
        T2.m mVar = this.f12650e;
        v3.i iVar = (v3.i) obj;
        switch (this.f12649d) {
            case 0:
                n3.i.f("it", iVar);
                mVar.f6896e = Integer.valueOf(Integer.parseInt((String) ((C0630D) iVar.a()).get(1)));
                break;
            case 1:
                n3.i.f("it", iVar);
                mVar.f6896e = Integer.valueOf(Integer.parseInt((String) ((C0630D) iVar.a()).get(1)));
                mVar.f6897f = (Integer) K.f12665c.get(((C0630D) iVar.a()).get(2));
                mVar.g = v3.u.Q((String) ((C0630D) iVar.a()).get(3));
                break;
            case 2:
                n3.i.f("it", iVar);
                mVar.f6896e = Integer.valueOf(Integer.parseInt((String) ((C0630D) iVar.a()).get(1)));
                mVar.f6897f = Integer.valueOf(Integer.parseInt((String) ((C0630D) iVar.a()).get(2)));
                Integer Q3 = v3.u.Q((String) ((C0630D) iVar.a()).get(3));
                if (Q3 != null) {
                    int intValue = Q3.intValue();
                    if (intValue < 100) {
                        intValue += 2000;
                    }
                    num = Integer.valueOf(intValue);
                } else {
                    num = null;
                }
                mVar.g = num;
                break;
            case 3:
                n3.i.f("it", iVar);
                mVar.f6895d = (DayOfWeek) K.f12664b.get(((C0630D) iVar.a()).get(1));
                mVar.f6892a = ((CharSequence) ((C0630D) iVar.a()).get(2)).length() > 0;
                break;
            case 4:
                n3.i.f("m", iVar);
                K k = K.f12663a;
                break;
            case 5:
                n3.i.f("m", iVar);
                K k4 = K.f12663a;
                break;
            case 6:
                n3.i.f("m", iVar);
                K k5 = K.f12663a;
                break;
            case 7:
                n3.i.f("it", iVar);
                mVar.k = n3.i.a(((C0630D) iVar.a()).get(1), "midi") ? H.f12644e : H.f12647i;
                break;
            case 8:
                n3.i.f("m", iVar);
                K k6 = K.f12663a;
                break;
            case 9:
                n3.i.f("it", iVar);
                K k7 = K.f12663a;
                mVar.k = K.a((String) ((C0630D) iVar.a()).get(1));
                break;
            case 10:
                n3.i.f("it", iVar);
                int i4 = (Integer) mVar.f6894c;
                if (i4 == null) {
                    i4 = 0;
                }
                mVar.f6894c = i4;
                mVar.k = H.g;
                break;
            case Platform.NETBSD /* 11 */:
                n3.i.f("it", iVar);
                int i5 = (Integer) mVar.f6894c;
                if (i5 == null) {
                    i5 = 0;
                }
                mVar.f6894c = i5;
                mVar.k = H.f12646h;
                break;
            case 12:
                n3.i.f("it", iVar);
                int i6 = (Integer) mVar.f6894c;
                if (i6 == null) {
                    i6 = 0;
                }
                mVar.f6894c = i6;
                break;
            case 13:
                n3.i.f("it", iVar);
                mVar.f6893b = Long.valueOf(Long.parseLong((String) ((C0630D) iVar.a()).get(2)) + (Long.parseLong((String) ((C0630D) iVar.a()).get(1)) * 60));
                break;
            case 14:
                n3.i.f("it", iVar);
                Long I4 = AbstractC1305d.I(Double.parseDouble(v3.u.N((String) ((C0630D) iVar.a()).get(1), ',', '.')), (String) ((C0630D) iVar.a()).get(2));
                if (I4 != null) {
                    long longValue = I4.longValue();
                    Long R3 = v3.u.R((String) ((C0630D) iVar.a()).get(3));
                    mVar.f6893b = Long.valueOf(longValue + (R3 != null ? R3.longValue() : 0L));
                    r1 = true;
                }
                break;
            case AbstractC0008e.g /* 15 */:
                n3.i.f("it", iVar);
                mVar.f6894c = AbstractC1305d.C(Integer.parseInt((String) ((C0630D) iVar.a()).get(1)), (String) ((C0630D) iVar.a()).get(2));
                break;
            default:
                n3.i.f("it", iVar);
                mVar.l = AbstractC1305d.I(Double.parseDouble((String) ((C0630D) iVar.a()).get(1)), (String) ((C0630D) iVar.a()).get(2));
                break;
        }
        return Boolean.TRUE;
    }
}
