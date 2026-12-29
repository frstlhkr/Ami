package u2;

import A.AbstractC0016j;
import a3.AbstractC0631E;
import a3.AbstractC0644m;
import a3.AbstractC0645n;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public static final List f12678a = AbstractC0645n.f0("Hey, buddy! It's time to %s. You asked me to remind you.", "Hi there! Just a friendly reminder: time to %s.", "Psst, it's me, Ami! Don't forget to %s.", "Hello friend! You wanted me to remind you to %s. It's time!", "Hey! Quick reminder from Ami: it's time to %s.");

    /* renamed from: b, reason: collision with root package name */
    public static final List f12679b = AbstractC0645n.f0("Hey, buddy! Here's your reminder: %s. You asked me to remind you.", "Hi there! Just a friendly reminder: %s.", "Psst, it's me, Ami! Don't forget: %s.", "Hello friend! It's time for this: %s.");

    /* renamed from: c, reason: collision with root package name */
    public static final List f12680c = AbstractC0645n.f0("Salut mon ami ! C'est le moment %s. Tu m'avais demandé de te le rappeler.", "Coucou ! Petit rappel amical : il est temps %s.", "Hé, c'est Ami ! N'oublie pas %s.", "Bonjour mon ami ! Tu voulais que je te rappelle %s. C'est l'heure !");

    /* renamed from: d, reason: collision with root package name */
    public static final List f12681d = AbstractC0645n.f0("Salut mon ami ! Voici ton rappel : %s. Tu m'avais demandé de te le rappeler.", "Coucou ! Petit rappel amical : %s.", "Hé, c'est Ami ! N'oublie pas : %s.");

    /* renamed from: e, reason: collision with root package name */
    public static final List f12682e = AbstractC0645n.f0("أهلاً يا صديقي! حان الوقت: %s. لقد طلبت مني أن أذكّرك.", "مرحباً! تذكير لطيف مني: %s.", "يا صديقي، لا تنسَ: %s.", "أهلاً! هذا تذكيرك الذي طلبته: %s.");

    /* renamed from: f, reason: collision with root package name */
    public static final Set f12683f = AbstractC0631E.j0("the", "my", "a", "an", "your", "his", "her", "our", "their", "this", "that");

    public static String a(EnumC1367c enumC1367c) {
        n3.i.f("lang", enumC1367c);
        int ordinal = enumC1367c.ordinal();
        if (ordinal == 0) {
            return "call my brother";
        }
        if (ordinal == 1) {
            return "appeler mon frère";
        }
        if (ordinal == 2) {
            return "أتصل بأخي";
        }
        throw new D3.z();
    }

    public static String b(String str, EnumC1367c enumC1367c, Z z4, String str2, q3.d dVar) {
        String str3;
        n3.i.f("task", str);
        n3.i.f("lang", enumC1367c);
        n3.i.f("style", z4);
        n3.i.f("random", dVar);
        String obj = v3.n.r0(str).toString();
        if (v3.n.a0(obj)) {
            obj = "?";
        }
        int ordinal = z4.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    throw new D3.z();
                }
                if (str2 != null) {
                    if (!v3.n.S(str2, "{task}", false)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        return v3.u.O(str2, "{task}", c(obj, enumC1367c));
                    }
                }
                return b(obj, enumC1367c, Z.f12711d, null, dVar);
            }
            int ordinal2 = enumC1367c.ordinal();
            if (ordinal2 == 0) {
                obj = c(obj, enumC1367c);
                str3 = "Reminder: ";
            } else if (ordinal2 == 1) {
                obj = c(obj, enumC1367c);
                str3 = "Rappel : ";
            } else {
                if (ordinal2 != 2) {
                    throw new D3.z();
                }
                str3 = "تذكير: ";
            }
            return AbstractC0016j.t(str3, obj, ".");
        }
        int ordinal3 = enumC1367c.ordinal();
        if (ordinal3 == 0) {
            String c4 = c(obj, enumC1367c);
            String lowerCase = v3.n.p0(c4, ' ').toLowerCase(Locale.ROOT);
            n3.i.e("toLowerCase(...)", lowerCase);
            return f12683f.contains(lowerCase) ? String.format((String) AbstractC0644m.C0(f12679b, dVar), Arrays.copyOf(new Object[]{c4}, 1)) : String.format((String) AbstractC0644m.C0(f12678a, dVar), Arrays.copyOf(new Object[]{c4}, 1));
        }
        if (ordinal3 != 1) {
            if (ordinal3 == 2) {
                return String.format((String) AbstractC0644m.C0(f12682e, dVar), Arrays.copyOf(new Object[]{AbstractC0016j.t("«", obj, "»")}, 1));
            }
            throw new D3.z();
        }
        String c5 = c(obj, enumC1367c);
        String lowerCase2 = v3.n.p0(c5, ' ').toLowerCase(Locale.ROOT);
        n3.i.e("toLowerCase(...)", lowerCase2);
        if ((lowerCase2.length() <= 3 || (!v3.u.I(lowerCase2, "er", false) && !v3.u.I(lowerCase2, "ir", false) && !v3.u.I(lowerCase2, "re", false))) && !v3.u.P(lowerCase2, "s'") && !v3.u.P(lowerCase2, "m'") && !v3.u.P(lowerCase2, "t'") && !lowerCase2.equals("se") && !lowerCase2.equals("me") && !lowerCase2.equals("te")) {
            return String.format((String) AbstractC0644m.C0(f12681d, dVar), Arrays.copyOf(new Object[]{c5}, 1));
        }
        String str4 = (String) AbstractC0644m.C0(f12680c, dVar);
        Character V3 = v3.n.V(c5);
        return String.format(str4, Arrays.copyOf(new Object[]{V3 != null ? v3.n.T("aeiouyhéèêàâîôû", Character.toLowerCase(V3.charValue())) ? "d'".concat(c5) : "de ".concat(c5) : "de ".concat(c5)}, 1));
    }

    public static String c(String str, EnumC1367c enumC1367c) {
        n3.i.f("lang", enumC1367c);
        int ordinal = enumC1367c.ordinal();
        if (ordinal == 0) {
            return AbstractC0644m.w0(v3.n.l0(new String[]{" "}, str), " ", null, null, new N(0), 30);
        }
        if (ordinal == 1) {
            return AbstractC0644m.w0(v3.n.l0(new String[]{" "}, str), " ", null, null, new N(1), 30);
        }
        if (ordinal == 2) {
            return str;
        }
        throw new D3.z();
    }
}
