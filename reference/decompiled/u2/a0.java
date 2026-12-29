package u2;

import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final v3.l f12716a = new v3.l("[\\u0610-\\u061A\\u064B-\\u065F\\u0670\\u06D6-\\u06ED\\u0640]");

    /* renamed from: b, reason: collision with root package name */
    public static final v3.l f12717b = new v3.l("[\"«»“”]");

    /* renamed from: c, reason: collision with root package name */
    public static final v3.l f12718c = new v3.l("\\s+");

    public static String a(String str) {
        n3.i.f("s", str);
        String b4 = b(str);
        Pattern compile = Pattern.compile("[أإآ]");
        n3.i.e("compile(...)", compile);
        n3.i.f("input", b4);
        String replaceAll = compile.matcher(b4).replaceAll("ا");
        n3.i.e("replaceAll(...)", replaceAll);
        String N = v3.u.N(v3.u.N(replaceAll, (char) 1609, (char) 1610), (char) 1577, (char) 1607);
        Pattern compile2 = Pattern.compile("[^\\p{L}\\p{N} ]");
        n3.i.e("compile(...)", compile2);
        String replaceAll2 = compile2.matcher(N).replaceAll(" ");
        n3.i.e("replaceAll(...)", replaceAll2);
        return v3.n.r0(f12718c.e(replaceAll2, " ")).toString();
    }

    public static String b(String str) {
        int i4;
        n3.i.f("input", str);
        Locale locale = Locale.ROOT;
        n3.i.e("ROOT", locale);
        String lowerCase = str.toLowerCase(locale);
        n3.i.e("toLowerCase(...)", lowerCase);
        String e4 = f12716a.e(v3.u.N(v3.u.N(v3.u.N(v3.u.N(v3.u.N(lowerCase, (char) 8217, '\''), (char) 8216, '\''), '`', '\''), (char) 700, '\''), (char) 180, '\''), "");
        StringBuilder sb = new StringBuilder(e4.length());
        int length = e4.length();
        for (int i5 = 0; i5 < length; i5++) {
            char charAt = e4.charAt(i5);
            if (1632 <= charAt && charAt < 1642) {
                i4 = charAt - 1584;
            } else if (1776 > charAt || charAt >= 1786) {
                if (charAt == 1548) {
                    charAt = ',';
                } else if (charAt == 1567) {
                    charAt = '?';
                } else if (charAt == 1563) {
                    charAt = ';';
                } else if (charAt == 160 || charAt == 8239) {
                    charAt = ' ';
                }
                sb.append(charAt);
            } else {
                i4 = charAt - 1728;
            }
            charAt = (char) i4;
            sb.append(charAt);
        }
        String sb2 = sb.toString();
        n3.i.e("toString(...)", sb2);
        return v3.n.r0(f12718c.e(f12717b.e(sb2, " "), " ")).toString();
    }
}
