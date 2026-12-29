package u2;

import A.AbstractC0008e;
import X1.C0604h;
import com.ami.assistant.voice.WakeWordService;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.io.File;
import java.util.Locale;
import m3.InterfaceC1086c;

/* loaded from: classes.dex */
public final /* synthetic */ class N implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12677d;

    public /* synthetic */ N(int i4) {
        this.f12677d = i4;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        Z2.y yVar = Z2.y.f7513a;
        switch (this.f12677d) {
            case 0:
                String str = (String) obj;
                n3.i.f("it", str);
                String lowerCase = str.toLowerCase(Locale.ROOT);
                n3.i.e("toLowerCase(...)", lowerCase);
                int hashCode = lowerCase.hashCode();
                if (hashCode == -1059117320) {
                    return !lowerCase.equals("myself") ? str : "yourself";
                }
                if (hashCode != 105) {
                    if (hashCode == 3116) {
                        return !lowerCase.equals("am") ? str : "are";
                    }
                    if (hashCode != 3480) {
                        return hashCode != 3500 ? hashCode != 102223 ? (hashCode == 3351635 && lowerCase.equals("mine")) ? "yours" : str : !lowerCase.equals("i'm") ? str : "you're" : !lowerCase.equals("my") ? str : "your";
                    }
                    if (!lowerCase.equals("me")) {
                        return str;
                    }
                } else if (!lowerCase.equals("i")) {
                    return str;
                }
                return "you";
            case 1:
                String str2 = (String) obj;
                n3.i.f("it", str2);
                Locale locale = Locale.ROOT;
                String lowerCase2 = str2.toLowerCase(locale);
                n3.i.e("toLowerCase(...)", lowerCase2);
                int hashCode2 = lowerCase2.hashCode();
                if (hashCode2 != 3387) {
                    if (hashCode2 != 3418) {
                        if (hashCode2 != 3476) {
                            if (hashCode2 != 3480) {
                                if (hashCode2 != 107995) {
                                    if (hashCode2 != 108295) {
                                        if (hashCode2 == 108300 && lowerCase2.equals("mon")) {
                                            return "ton";
                                        }
                                    } else if (lowerCase2.equals("moi")) {
                                        return "toi";
                                    }
                                } else if (lowerCase2.equals("mes")) {
                                    return "tes";
                                }
                            } else if (lowerCase2.equals("me")) {
                                return "te";
                            }
                        } else if (lowerCase2.equals("ma")) {
                            return "ta";
                        }
                    } else if (lowerCase2.equals("m'")) {
                        return "t'";
                    }
                } else if (lowerCase2.equals("je")) {
                    return "tu";
                }
                String lowerCase3 = str2.toLowerCase(locale);
                n3.i.e("toLowerCase(...)", lowerCase3);
                if (v3.u.P(lowerCase3, "m'") && str2.length() > 2) {
                    String substring = str2.substring(2);
                    n3.i.e("substring(...)", substring);
                    str2 = "t'".concat(substring);
                }
                return str2;
            case 2:
                n3.i.f("it", (v3.i) obj);
                return Boolean.TRUE;
            case 3:
                ((Boolean) obj).getClass();
                return yVar;
            case 4:
                return p2.b.b((p2.b) obj, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, true, false, false, false, false, Integer.MAX_VALUE, 15);
            case 5:
                ((X1.H) obj).f7252b = true;
                return yVar;
            case 6:
                ((X1.H) obj).f7252b = true;
                return yVar;
            case 7:
                ((X1.H) obj).f7252b = true;
                return yVar;
            case 8:
                X1.H h4 = (X1.H) obj;
                n3.i.f("$this$navigate", h4);
                if (v3.n.a0("home")) {
                    throw new IllegalArgumentException("Cannot pop up to an empty route");
                }
                h4.f7255e = "home";
                h4.f7254d = -1;
                h4.f7256f = true;
                h4.f7252b = true;
                h4.f7253c = true;
                return yVar;
            case 9:
                C0604h c0604h = (C0604h) obj;
                n3.i.f("$this$navArgument", c0604h);
                X1.J j2 = X1.P.g;
                L.M m4 = c0604h.f7283a;
                m4.f3088c = j2;
                Boolean bool = Boolean.FALSE;
                c0604h.getClass();
                m4.f3089d = bool;
                m4.f3087b = true;
                return yVar;
            case 10:
                C0604h c0604h2 = (C0604h) obj;
                n3.i.f("$this$navArgument", c0604h2);
                X1.J j4 = X1.P.f7264i;
                L.M m5 = c0604h2.f7283a;
                m5.f3088c = j4;
                c0604h2.getClass();
                m5.f3089d = "";
                m5.f3087b = true;
                return yVar;
            case Platform.NETBSD /* 11 */:
                C0604h c0604h3 = (C0604h) obj;
                n3.i.f("$this$navArgument", c0604h3);
                c0604h3.f7283a.f3088c = X1.P.f7259c;
                return yVar;
            case 12:
                p2.e eVar = (p2.e) obj;
                n3.i.f("it", eVar);
                return "f" + eVar.f11530a;
            case 13:
                p2.e eVar2 = (p2.e) obj;
                n3.i.f("it", eVar2);
                return Long.valueOf(eVar2.f11530a);
            case 14:
                p2.c cVar = (p2.c) obj;
                n3.i.f("it", cVar);
                return Long.valueOf(cVar.f11520a);
            case AbstractC0008e.g /* 15 */:
                n3.i.f("it", (String) obj);
                return yVar;
            case DLLCallback.DLL_FPTRS /* 16 */:
                p2.b bVar = (p2.b) obj;
                n3.i.f("it", bVar);
                return p2.b.b(bVar, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, true, false, false, false, false, false, -1073741825, 15);
            case 17:
                return yVar;
            case 18:
                File file = (File) obj;
                n3.i.f("it", file);
                return Boolean.valueOf(file.isFile());
            case 19:
                ((Float) obj).getClass();
                return yVar;
            case 20:
                String str3 = (String) obj;
                B3.a0 a0Var = WakeWordService.f9052h;
                n3.i.f("it", str3);
                B3.a0 a0Var2 = WakeWordService.k;
                a0Var2.getClass();
                a0Var2.l(null, str3);
                return yVar;
            default:
                return p2.b.b((p2.b) obj, null, null, null, null, null, false, null, null, null, 0.0f, null, false, 0, 0.0f, null, false, 0, false, false, false, null, null, null, null, false, null, null, null, false, false, false, false, false, false, false, false, -33, 15);
        }
    }
}
