package w2;

import A.AbstractC0008e;
import A.C0031z;
import P.AbstractC0357d2;
import P.AbstractC0387i2;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.V4;
import P.W4;
import S.C0576q;
import android.os.Build;
import com.ami.assistant.R;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.util.Locale;
import l0.C1048t;
import m3.InterfaceC1089f;

/* renamed from: w2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1586a implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13782d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1586a f13763e = new C1586a(0);

    /* renamed from: f, reason: collision with root package name */
    public static final C1586a f13764f = new C1586a(1);
    public static final C1586a g = new C1586a(2);

    /* renamed from: h, reason: collision with root package name */
    public static final C1586a f13765h = new C1586a(3);

    /* renamed from: i, reason: collision with root package name */
    public static final C1586a f13766i = new C1586a(4);

    /* renamed from: j, reason: collision with root package name */
    public static final C1586a f13767j = new C1586a(5);
    public static final C1586a k = new C1586a(6);
    public static final C1586a l = new C1586a(7);

    /* renamed from: m, reason: collision with root package name */
    public static final C1586a f13768m = new C1586a(8);

    /* renamed from: n, reason: collision with root package name */
    public static final C1586a f13769n = new C1586a(9);

    /* renamed from: o, reason: collision with root package name */
    public static final C1586a f13770o = new C1586a(10);

    /* renamed from: p, reason: collision with root package name */
    public static final C1586a f13771p = new C1586a(11);

    /* renamed from: q, reason: collision with root package name */
    public static final C1586a f13772q = new C1586a(12);

    /* renamed from: r, reason: collision with root package name */
    public static final C1586a f13773r = new C1586a(13);

    /* renamed from: s, reason: collision with root package name */
    public static final C1586a f13774s = new C1586a(14);

    /* renamed from: t, reason: collision with root package name */
    public static final C1586a f13775t = new C1586a(15);

    /* renamed from: u, reason: collision with root package name */
    public static final C1586a f13776u = new C1586a(16);

    /* renamed from: v, reason: collision with root package name */
    public static final C1586a f13777v = new C1586a(17);

    /* renamed from: w, reason: collision with root package name */
    public static final C1586a f13778w = new C1586a(18);

    /* renamed from: x, reason: collision with root package name */
    public static final C1586a f13779x = new C1586a(19);

    /* renamed from: y, reason: collision with root package name */
    public static final C1586a f13780y = new C1586a(20);

    /* renamed from: z, reason: collision with root package name */
    public static final C1586a f13781z = new C1586a(21);

    /* renamed from: A, reason: collision with root package name */
    public static final C1586a f13755A = new C1586a(22);

    /* renamed from: B, reason: collision with root package name */
    public static final C1586a f13756B = new C1586a(23);

    /* renamed from: C, reason: collision with root package name */
    public static final C1586a f13757C = new C1586a(24);

    /* renamed from: D, reason: collision with root package name */
    public static final C1586a f13758D = new C1586a(25);

    /* renamed from: E, reason: collision with root package name */
    public static final C1586a f13759E = new C1586a(26);

    /* renamed from: F, reason: collision with root package name */
    public static final C1586a f13760F = new C1586a(27);

    /* renamed from: G, reason: collision with root package name */
    public static final C1586a f13761G = new C1586a(28);

    /* renamed from: H, reason: collision with root package name */
    public static final C1586a f13762H = new C1586a(29);

    public /* synthetic */ C1586a(int i4) {
        this.f13782d = i4;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        e0.n nVar = e0.n.f9545a;
        Z2.y yVar = Z2.y.f7513a;
        switch (this.f13782d) {
            case 0:
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue & 17) != 16 || !c0576q.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.grant, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
            case 1:
                C0576q c0576q2 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue2 & 17) != 16 || !c0576q2.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.open_app_settings, c0576q2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
            case 2:
                C0576q c0576q3 = (C0576q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue3 & 17) != 16 || !c0576q3.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.limitations_text, c0576q3), androidx.compose.foundation.layout.a.g(nVar, 16), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q3.k(W4.f4642a)).k, c0576q3, 48, 0, 65532);
                    break;
                } else {
                    c0576q3.R();
                    break;
                }
            case 3:
                C0576q c0576q4 = (C0576q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue4 & 17) != 16 || !c0576q4.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.privacy_statement, c0576q4), androidx.compose.foundation.layout.a.g(nVar, 16), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q4.k(W4.f4642a)).k, c0576q4, 48, 0, 65532);
                    break;
                } else {
                    c0576q4.R();
                    break;
                }
                break;
            case 4:
                C0576q c0576q5 = (C0576q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                n3.i.f("$this$Button", (A.q0) obj);
                if ((intValue5 & 17) != 16 || !c0576q5.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.export_reminders, c0576q5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q5, 0, 0, 131070);
                    break;
                } else {
                    c0576q5.R();
                    break;
                }
            case 5:
                C0576q c0576q6 = (C0576q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue6 & 17) != 16 || !c0576q6.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.import_reminders, c0576q6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q6, 0, 0, 131070);
                    break;
                } else {
                    c0576q6.R();
                    break;
                }
            case 6:
                C0576q c0576q7 = (C0576q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                n3.i.f("$this$Button", (A.q0) obj);
                if ((intValue7 & 17) != 16 || !c0576q7.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete_all_data, c0576q7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q7, 0, 0, 131070);
                    break;
                } else {
                    c0576q7.R();
                    break;
                }
                break;
            case 7:
                C0576q c0576q8 = (C0576q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue8 & 17) != 16 || !c0576q8.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete, c0576q8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q8, 0, 0, 131070);
                    break;
                } else {
                    c0576q8.R();
                    break;
                }
                break;
            case 8:
                C0576q c0576q9 = (C0576q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue9 & 17) != 16 || !c0576q9.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q9, 0, 0, 131070);
                    break;
                } else {
                    c0576q9.R();
                    break;
                }
                break;
            case 9:
                C0576q c0576q10 = (C0576q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue10 & 17) != 16 || !c0576q10.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.grant, c0576q10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q10, 0, 0, 131070);
                    break;
                } else {
                    c0576q10.R();
                    break;
                }
            case 10:
                C0576q c0576q11 = (C0576q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue11 & 17) != 16 || !c0576q11.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.open_settings, c0576q11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q11, 0, 0, 131070);
                    break;
                } else {
                    c0576q11.R();
                    break;
                }
            case Platform.NETBSD /* 11 */:
                C0576q c0576q12 = (C0576q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue12 & 17) != 16 || !c0576q12.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.open_settings, c0576q12), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q12, 0, 0, 131070);
                    break;
                } else {
                    c0576q12.R();
                    break;
                }
            case 12:
                C0576q c0576q13 = (C0576q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue13 & 17) != 16 || !c0576q13.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.open_settings, c0576q13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q13, 0, 0, 131070);
                    break;
                } else {
                    c0576q13.R();
                    break;
                }
            case 13:
                C0576q c0576q14 = (C0576q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue14 & 17) != 16 || !c0576q14.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.rearm_alarms, c0576q14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q14, 0, 0, 131070);
                    break;
                } else {
                    c0576q14.R();
                    break;
                }
                break;
            case 14:
                C0576q c0576q15 = (C0576q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue15 & 17) != 16 || !c0576q15.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.share_report, c0576q15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q15, 0, 0, 131070);
                    break;
                } else {
                    c0576q15.R();
                    break;
                }
            case AbstractC0008e.g /* 15 */:
                C0576q c0576q16 = (C0576q) obj2;
                int intValue16 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue16 & 17) != 16 || !c0576q16.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.close, c0576q16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q16, 0, 0, 131070);
                    break;
                } else {
                    c0576q16.R();
                    break;
                }
            case DLLCallback.DLL_FPTRS /* 16 */:
                C0576q c0576q17 = (C0576q) obj2;
                int intValue17 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue17 & 17) != 16 || !c0576q17.D()) {
                    c0576q17.X(-843742148);
                    String str = Build.MANUFACTURER;
                    n3.i.e("MANUFACTURER", str);
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    n3.i.e("toLowerCase(...)", lowerCase);
                    String M = u0.c.M((v3.n.S(lowerCase, "xiaomi", false) || v3.n.S(lowerCase, "redmi", false) || v3.n.S(lowerCase, "poco", false)) ? R.string.tip_xiaomi : (v3.n.S(lowerCase, "huawei", false) || v3.n.S(lowerCase, "honor", false)) ? R.string.tip_huawei : v3.n.S(lowerCase, "samsung", false) ? R.string.tip_samsung : (v3.n.S(lowerCase, "oppo", false) || v3.n.S(lowerCase, "realme", false) || v3.n.S(lowerCase, "oneplus", false)) ? R.string.tip_oppo : v3.n.S(lowerCase, "vivo", false) ? R.string.tip_vivo : R.string.tip_generic, c0576q17);
                    c0576q17.q(false);
                    AbstractC0431p4.b(M, androidx.compose.foundation.layout.a.g(nVar, 16), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q17.k(W4.f4642a)).k, c0576q17, 48, 0, 65532);
                    break;
                } else {
                    c0576q17.R();
                    break;
                }
                break;
            case 17:
                C0576q c0576q18 = (C0576q) obj2;
                int intValue18 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue18 & 17) != 16 || !c0576q18.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.see_all, c0576q18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q18, 0, 0, 131070);
                    break;
                } else {
                    c0576q18.R();
                    break;
                }
            case 18:
                C0576q c0576q19 = (C0576q) obj2;
                int intValue19 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue19 & 17) != 16 || !c0576q19.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.no_upcoming_hint, c0576q19), androidx.compose.foundation.layout.a.g(nVar, 18), ((C0444s0) c0576q19.k(AbstractC0456u0.f5388a)).f5327s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q19, 48, 0, 131064);
                    break;
                } else {
                    c0576q19.R();
                    break;
                }
            case 19:
                C0576q c0576q20 = (C0576q) obj2;
                int intValue20 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue20 & 17) != 16 || !c0576q20.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.new_conversation, c0576q20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q20, 0, 0, 131070);
                    break;
                } else {
                    c0576q20.R();
                    break;
                }
                break;
            case 20:
                C0576q c0576q21 = (C0576q) obj2;
                int intValue21 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue21 & 17) != 16 || !c0576q21.D()) {
                    float f4 = AbstractC0357d2.f4824a;
                    AbstractC0387i2.a(AbstractC1592d.f13856a, null, null, AbstractC1592d.f13857b, AbstractC1592d.f13858c, null, AbstractC0357d2.a(C1048t.f10584f, c0576q21, 510), 0.0f, 0.0f, c0576q21, 27654, 422);
                    break;
                } else {
                    c0576q21.R();
                    break;
                }
                break;
            case 21:
                C0576q c0576q22 = (C0576q) obj2;
                int intValue22 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue22 & 17) != 16 || !c0576q22.D()) {
                    float f5 = AbstractC0357d2.f4824a;
                    AbstractC0387i2.a(AbstractC1592d.f13860e, null, null, AbstractC1592d.f13861f, AbstractC1592d.g, AbstractC1592d.f13862h, AbstractC0357d2.a(C1048t.f10584f, c0576q22, 510), 0.0f, 0.0f, c0576q22, 224262, 390);
                    break;
                } else {
                    c0576q22.R();
                    break;
                }
                break;
            case 22:
                C0576q c0576q23 = (C0576q) obj2;
                int intValue23 = ((Number) obj3).intValue();
                n3.i.f("$this$item", (androidx.compose.foundation.lazy.a) obj);
                if ((intValue23 & 17) != 16 || !c0576q23.D()) {
                    r2.F.b(u0.c.M(R.string.tab_reminders, c0576q23), null, null, c0576q23, 0, 6);
                    break;
                } else {
                    c0576q23.R();
                    break;
                }
            case 23:
                C0576q c0576q24 = (C0576q) obj2;
                int intValue24 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue24 & 17) != 16 || !c0576q24.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete, c0576q24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q24, 0, 0, 131070);
                    break;
                } else {
                    c0576q24.R();
                    break;
                }
            case 24:
                C0576q c0576q25 = (C0576q) obj2;
                int intValue25 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue25 & 17) != 16 || !c0576q25.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q25, 0, 0, 131070);
                    break;
                } else {
                    c0576q25.R();
                    break;
                }
            case 25:
                C0576q c0576q26 = (C0576q) obj2;
                int intValue26 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue26 & 17) != 16 || !c0576q26.D()) {
                    AbstractC0431p4.b("−", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q26, 6, 0, 131070);
                    break;
                } else {
                    c0576q26.R();
                    break;
                }
            case 26:
                C0576q c0576q27 = (C0576q) obj2;
                int intValue27 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue27 & 17) != 16 || !c0576q27.D()) {
                    AbstractC0431p4.b("+", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q27, 6, 0, 131070);
                    break;
                } else {
                    c0576q27.R();
                    break;
                }
            case 27:
                C0576q c0576q28 = (C0576q) obj2;
                int intValue28 = ((Number) obj3).intValue();
                n3.i.f("$this$Button", (A.q0) obj);
                if ((intValue28 & 17) != 16 || !c0576q28.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.save, c0576q28), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q28, 0, 0, 131070);
                    break;
                } else {
                    c0576q28.R();
                    break;
                }
            case 28:
                C0576q c0576q29 = (C0576q) obj2;
                int intValue29 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue29 & 17) != 16 || !c0576q29.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete, c0576q29), null, ((C0444s0) c0576q29.k(AbstractC0456u0.f5388a)).f5331w, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q29, 0, 0, 131066);
                    break;
                } else {
                    c0576q29.R();
                    break;
                }
            default:
                C0576q c0576q30 = (C0576q) obj2;
                int intValue30 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue30 & 17) != 16 || !c0576q30.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.ok, c0576q30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q30, 0, 0, 131070);
                    break;
                } else {
                    c0576q30.R();
                    break;
                }
        }
        return yVar;
    }
}
