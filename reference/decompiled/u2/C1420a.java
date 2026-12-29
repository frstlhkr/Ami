package u2;

import A.AbstractC0008e;
import a3.AbstractC0631E;
import a3.C0630D;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.time.DayOfWeek;
import m3.InterfaceC1086c;
import r2.AbstractC1305d;

/* renamed from: u2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1420a implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T2.m f12715e;

    public /* synthetic */ C1420a(T2.m mVar, int i4) {
        this.f12714d = i4;
        this.f12715e = mVar;
    }

    /* JADX WARN: Type inference failed for: r3v123, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v138, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v63, types: [java.lang.Object, java.util.Map] */
    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        Integer num;
        int i4 = 4;
        T2.m mVar = this.f12715e;
        switch (this.f12714d) {
            case 0:
                v3.i iVar = (v3.i) obj;
                n3.i.f("it", iVar);
                mVar.l = AbstractC1305d.I(Double.parseDouble((String) ((C0630D) iVar.a()).get(1)), (String) ((C0630D) iVar.a()).get(2));
                break;
            case 1:
                v3.i iVar2 = (v3.i) obj;
                n3.i.f("it", iVar2);
                mVar.f6896e = Integer.valueOf(Integer.parseInt((String) ((C0630D) iVar2.a()).get(1)));
                String str = (String) ((C0630D) iVar2.a()).get(2);
                if (AbstractC0631E.j0("يناير", "جانفي", "كانون الثاني").contains(str)) {
                    i4 = 1;
                } else if (AbstractC0631E.j0("فبراير", "فيفري", "شباط").contains(str)) {
                    i4 = 2;
                } else if (AbstractC0631E.j0("مارس", "آذار").contains(str)) {
                    i4 = 3;
                } else if (!v3.n.S(str, "بريل", false) && !v3.n.S(str, "فريل", false) && !str.equals("نيسان")) {
                    i4 = AbstractC0631E.j0("مايو", "ماي", "أيار", "ايار").contains(str) ? 5 : AbstractC0631E.j0("يونيو", "يونيه", "جوان", "حزيران").contains(str) ? 6 : AbstractC0631E.j0("يوليو", "يوليه", "جويلية", "تموز").contains(str) ? 7 : (v3.n.S(str, "غسطس", false) || str.equals("أوت") || str.equals("اوت") || str.equals("آب")) ? 8 : (str.equals("سبتمبر") || v3.n.S(str, "يلول", false)) ? 9 : (v3.n.S(str, "كتوبر", false) || v3.u.P(str, "تشرين الأول") || v3.u.P(str, "تشرين الاول")) ? 10 : (str.equals("نوفمبر") || str.equals("تشرين الثاني")) ? 11 : 12;
                }
                mVar.f6897f = Integer.valueOf(i4);
                mVar.g = v3.u.Q((String) ((C0630D) iVar2.a()).get(3));
                break;
            case 2:
                v3.i iVar3 = (v3.i) obj;
                n3.i.f("it", iVar3);
                mVar.f6896e = Integer.valueOf(Integer.parseInt((String) ((C0630D) iVar3.a()).get(1)));
                mVar.f6897f = Integer.valueOf(Integer.parseInt((String) ((C0630D) iVar3.a()).get(2)));
                Integer Q3 = v3.u.Q((String) ((C0630D) iVar3.a()).get(3));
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
                v3.i iVar4 = (v3.i) obj;
                n3.i.f("it", iVar4);
                C1423d c1423d = C1423d.f12725a;
                mVar.f6895d = C1423d.q((String) ((C0630D) iVar4.a()).get(1));
                mVar.f6892a = ((CharSequence) ((C0630D) iVar4.a()).get(2)).length() > 0;
                break;
            case 4:
                v3.i iVar5 = (v3.i) obj;
                n3.i.f("m", iVar5);
                C1423d c1423d2 = C1423d.f12725a;
                break;
            case 5:
                v3.i iVar6 = (v3.i) obj;
                n3.i.f("m", iVar6);
                C1423d c1423d3 = C1423d.f12725a;
                break;
            case 6:
                v3.i iVar7 = (v3.i) obj;
                n3.i.f("m", iVar7);
                C1423d c1423d4 = C1423d.f12725a;
                break;
            case 7:
                v3.i iVar8 = (v3.i) obj;
                n3.i.f("it", iVar8);
                C1423d c1423d5 = C1423d.f12725a;
                mVar.k = C1423d.r((String) ((C0630D) iVar8.a()).get(1));
                break;
            case 8:
                n3.i.f("it", (v3.i) obj);
                int i5 = (Integer) mVar.f6894c;
                if (i5 == null) {
                    i5 = 0;
                }
                mVar.f6894c = i5;
                mVar.k = H.f12646h;
                break;
            case 9:
                n3.i.f("it", (v3.i) obj);
                int i6 = (Integer) mVar.f6894c;
                if (i6 == null) {
                    i6 = 0;
                }
                mVar.f6894c = i6;
                mVar.k = H.g;
                break;
            case 10:
                n3.i.f("it", (v3.i) obj);
                int i7 = (Integer) mVar.f6894c;
                if (i7 == null) {
                    i7 = 0;
                }
                mVar.f6894c = i7;
                break;
            case Platform.NETBSD /* 11 */:
                v3.i iVar9 = (v3.i) obj;
                n3.i.f("it", iVar9);
                Long I4 = AbstractC1305d.I(Double.parseDouble((String) ((C0630D) iVar9.a()).get(1)), (String) ((C0630D) iVar9.a()).get(2));
                if (I4 != null) {
                    long longValue = I4.longValue();
                    Long R3 = v3.u.R((String) ((C0630D) iVar9.a()).get(3));
                    mVar.f6893b = Long.valueOf(longValue + (R3 != null ? R3.longValue() : 0L));
                    r12 = true;
                }
                break;
            case 12:
                v3.i iVar10 = (v3.i) obj;
                n3.i.f("it", iVar10);
                mVar.f6893b = AbstractC1305d.I(1.0d, (String) ((C0630D) iVar10.a()).get(1));
                break;
            case 13:
                v3.i iVar11 = (v3.i) obj;
                n3.i.f("it", iVar11);
                int parseInt = Integer.parseInt((String) ((C0630D) iVar11.a()).get(1));
                C1423d c1423d6 = C1423d.f12725a;
                mVar.f6894c = AbstractC1305d.C(parseInt, C1423d.t((String) ((C0630D) iVar11.a()).get(2)));
                break;
            case 14:
                v3.i iVar12 = (v3.i) obj;
                n3.i.f("it", iVar12);
                C1423d c1423d7 = C1423d.f12725a;
                mVar.f6894c = AbstractC1305d.C(1, C1423d.t((String) ((C0630D) iVar12.a()).get(1)));
                break;
            case AbstractC0008e.g /* 15 */:
                v3.i iVar13 = (v3.i) obj;
                n3.i.f("it", iVar13);
                mVar.l = AbstractC1305d.I(Double.parseDouble((String) ((C0630D) iVar13.a()).get(1)), (String) ((C0630D) iVar13.a()).get(2));
                break;
            case DLLCallback.DLL_FPTRS /* 16 */:
                v3.i iVar14 = (v3.i) obj;
                n3.i.f("it", iVar14);
                mVar.f6895d = (DayOfWeek) J.f12652b.get(((C0630D) iVar14.a()).get(2));
                mVar.f6892a = ((CharSequence) ((C0630D) iVar14.a()).get(1)).length() > 0;
                break;
            case 17:
                v3.i iVar15 = (v3.i) obj;
                n3.i.f("m", iVar15);
                int parseInt2 = Integer.parseInt((String) ((C0630D) iVar15.a()).get(1));
                if (parseInt2 <= 12 && parseInt2 != 0) {
                    Integer Q4 = v3.u.Q((String) ((C0630D) iVar15.a()).get(2));
                    String str2 = (String) ((C0630D) iVar15.a()).get(3);
                    mVar.f6898h = Integer.valueOf(parseInt2);
                    mVar.f6899i = Q4;
                    if (str2 != null) {
                        Character V3 = v3.n.V(v3.n.r0(str2).toString());
                        if (V3 != null && V3.charValue() == 'a') {
                            mVar.f6900j = M.f12674d;
                        }
                        if (V3 != null && V3.charValue() == 'p') {
                            mVar.f6900j = M.f12675e;
                        }
                    }
                    r12 = true;
                }
                break;
            case 18:
                v3.i iVar16 = (v3.i) obj;
                n3.i.f("m", iVar16);
                int parseInt3 = Integer.parseInt((String) ((C0630D) iVar16.a()).get(1));
                Integer Q5 = v3.u.Q((String) ((C0630D) iVar16.a()).get(2));
                if (parseInt3 <= 23 && (Q5 == null || Q5.intValue() <= 59)) {
                    Object obj2 = ((C0630D) iVar16.a()).get(3);
                    String str3 = (String) obj2;
                    String str4 = (String) ((v3.n.a0(str3) || v3.u.P(str3, "o")) ? null : obj2);
                    mVar.f6898h = Integer.valueOf(parseInt3);
                    mVar.f6899i = Q5;
                    if (str4 != null) {
                        Character V4 = v3.n.V(v3.n.r0(str4).toString());
                        if (V4 != null && V4.charValue() == 'a') {
                            mVar.f6900j = M.f12674d;
                        }
                        if (V4 != null && V4.charValue() == 'p') {
                            mVar.f6900j = M.f12675e;
                        }
                    }
                    if (((CharSequence) ((C0630D) iVar16.a()).get(4)).length() > 0) {
                        J j2 = J.f12651a;
                        mVar.k = J.p((String) ((C0630D) iVar16.a()).get(4));
                    }
                    r12 = true;
                }
                break;
            case 19:
                v3.i iVar17 = (v3.i) obj;
                n3.i.f("m", iVar17);
                int parseInt4 = Integer.parseInt((String) ((C0630D) iVar17.a()).get(1));
                if (parseInt4 <= 12) {
                    Integer Q6 = v3.u.Q((String) ((C0630D) iVar17.a()).get(2));
                    String str5 = (String) ((C0630D) iVar17.a()).get(3);
                    mVar.f6898h = Integer.valueOf(parseInt4);
                    mVar.f6899i = Q6;
                    if (str5 != null) {
                        Character V5 = v3.n.V(v3.n.r0(str5).toString());
                        if (V5 != null && V5.charValue() == 'a') {
                            mVar.f6900j = M.f12674d;
                        }
                        if (V5 != null && V5.charValue() == 'p') {
                            mVar.f6900j = M.f12675e;
                        }
                    }
                    r12 = true;
                }
                break;
            case 20:
                v3.i iVar18 = (v3.i) obj;
                n3.i.f("m", iVar18);
                int parseInt5 = Integer.parseInt((String) ((C0630D) iVar18.a()).get(1));
                int parseInt6 = Integer.parseInt((String) ((C0630D) iVar18.a()).get(2));
                if (parseInt5 <= 23 && parseInt6 <= 59) {
                    Integer valueOf = Integer.valueOf(parseInt6);
                    mVar.f6898h = Integer.valueOf(parseInt5);
                    mVar.f6899i = valueOf;
                    if (((CharSequence) ((C0630D) iVar18.a()).get(3)).length() > 0) {
                        J j4 = J.f12651a;
                        mVar.k = J.p((String) ((C0630D) iVar18.a()).get(3));
                    }
                    r12 = true;
                }
                break;
            case 21:
                v3.i iVar19 = (v3.i) obj;
                n3.i.f("it", iVar19);
                mVar.k = n3.i.a(((C0630D) iVar19.a()).get(1), "midnight") ? H.f12647i : H.f12644e;
                break;
            case 22:
                v3.i iVar20 = (v3.i) obj;
                n3.i.f("it", iVar20);
                J j5 = J.f12651a;
                mVar.k = J.p((String) ((C0630D) iVar20.a()).get(1));
                break;
            case 23:
                n3.i.f("it", (v3.i) obj);
                int i8 = (Integer) mVar.f6894c;
                if (i8 == null) {
                    i8 = 0;
                }
                mVar.f6894c = i8;
                mVar.k = H.f12646h;
                break;
            case 24:
                v3.i iVar21 = (v3.i) obj;
                n3.i.f("it", iVar21);
                mVar.f6894c = 0;
                J j6 = J.f12651a;
                mVar.k = J.p((String) ((C0630D) iVar21.a()).get(1));
                break;
            case 25:
                n3.i.f("it", (v3.i) obj);
                int i9 = (Integer) mVar.f6894c;
                if (i9 == null) {
                    i9 = 0;
                }
                mVar.f6894c = i9;
                break;
            case 26:
                v3.i iVar22 = (v3.i) obj;
                n3.i.f("it", iVar22);
                Long I5 = AbstractC1305d.I(Double.parseDouble((String) ((C0630D) iVar22.a()).get(1)), (String) ((C0630D) iVar22.a()).get(2));
                if (I5 != null) {
                    long longValue2 = I5.longValue();
                    Long R4 = v3.u.R((String) ((C0630D) iVar22.a()).get(3));
                    mVar.f6893b = Long.valueOf(longValue2 + (R4 != null ? R4.longValue() : 0L));
                    r12 = true;
                }
                break;
            case 27:
                v3.i iVar23 = (v3.i) obj;
                n3.i.f("it", iVar23);
                mVar.f6894c = AbstractC1305d.C(Integer.parseInt((String) ((C0630D) iVar23.a()).get(1)), (String) ((C0630D) iVar23.a()).get(2));
                break;
            case 28:
                v3.i iVar24 = (v3.i) obj;
                n3.i.f("it", iVar24);
                mVar.f6897f = (Integer) J.f12653c.get(((C0630D) iVar24.a()).get(1));
                mVar.f6896e = Integer.valueOf(Integer.parseInt((String) ((C0630D) iVar24.a()).get(2)));
                mVar.g = v3.u.Q((String) ((C0630D) iVar24.a()).get(3));
                break;
            default:
                v3.i iVar25 = (v3.i) obj;
                n3.i.f("it", iVar25);
                mVar.f6896e = Integer.valueOf(Integer.parseInt((String) ((C0630D) iVar25.a()).get(1)));
                mVar.f6897f = (Integer) J.f12653c.get(((C0630D) iVar25.a()).get(2));
                mVar.g = v3.u.Q((String) ((C0630D) iVar25.a()).get(3));
                break;
        }
        return Boolean.TRUE;
    }
}
