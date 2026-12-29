package u2;

import A.AbstractC0016j;
import a3.AbstractC0628B;
import a3.AbstractC0631E;
import a3.AbstractC0644m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f12757a = new f0();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f12758b = AbstractC0628B.j0(new Z2.i("ami", AbstractC0631E.j0("amy", "amie", "ammy", "aimee", "emmy", "army", "amis", "amy's", "ammi", "aimy", "ani", "a me", "amì")), new Z2.i("hey", AbstractC0631E.j0("hi", "hay", "hei", "he", "a", "hey", "eh", "hé", "hej")), new Z2.i("salut", AbstractC0631E.j0("salut", "salu", "sa lu", "salue")), new Z2.i("يا", AbstractC0631E.j0("يا", "ياء", "ا")), new Z2.i("صديقي", AbstractC0631E.j0("صديقي", "صديق", "صديقى", "اصدقائي")));

    public static boolean a(String str, String str2) {
        n3.i.f("phrase", str);
        n3.i.f("heard", str2);
        ArrayList e4 = e(str);
        ArrayList e5 = e(str2);
        if (e4.isEmpty() || e5.isEmpty()) {
            return false;
        }
        String w02 = AbstractC0644m.w0(e4, "", null, null, null, 62);
        String w03 = AbstractC0644m.w0(e5, "", null, null, null, 62);
        if (v3.n.S(w03, w02, false) || b(w02, w03) >= 0.8d) {
            return true;
        }
        Iterator it = e5.iterator();
        while (true) {
            int i4 = 0;
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (d((String) e4.get(i4), str3)) {
                    i4++;
                    if (i4 == e4.size()) {
                        return true;
                    }
                } else if (i4 <= 0 || d((String) e4.get(0), str3)) {
                    if (i4 > 0) {
                        i4 = 1;
                    }
                }
            }
            if (e4.size() == 2 && ((String) e4.get(0)).length() <= 5) {
                String str4 = (String) AbstractC0644m.x0(e4);
                if (e5.size() <= 3 && !e5.isEmpty()) {
                    Iterator it2 = e5.iterator();
                    while (it2.hasNext()) {
                        if (d(str4, (String) it2.next())) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }

    public static double b(String str, String str2) {
        n3.i.f("a", str);
        n3.i.f("b", str2);
        if (str.equals(str2)) {
            return 1.0d;
        }
        int length = str2.length() + 1;
        int[] iArr = new int[length];
        char c4 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = i4;
        }
        int length2 = str.length();
        if (1 <= length2) {
            int i5 = 1;
            while (true) {
                int i6 = iArr[c4];
                iArr[c4] = i5;
                int length3 = str2.length();
                if (1 <= length3) {
                    int i7 = 1;
                    while (true) {
                        int i8 = iArr[i7];
                        int i9 = i7 - 1;
                        iArr[i7] = Math.min(i8 + 1, Math.min(iArr[i9] + 1, i6 + (str.charAt(i5 + (-1)) == str2.charAt(i9) ? 0 : 1)));
                        if (i7 == length3) {
                            break;
                        }
                        i7++;
                        i6 = i8;
                    }
                }
                if (i5 == length2) {
                    break;
                }
                i5++;
                c4 = 0;
            }
        }
        return 1.0d - (iArr[str2.length()] / (Math.max(str.length(), str2.length()) >= 1 ? r0 : 1));
    }

    public static String c(String str, String str2) {
        List list;
        Collection collection;
        Collection M;
        n3.i.f("phrase", str);
        n3.i.f("heard", str2);
        ArrayList e4 = e(str);
        String obj = v3.n.r0(str2).toString();
        Pattern compile = Pattern.compile("\\s+");
        n3.i.e("compile(...)", compile);
        n3.i.f("input", obj);
        v3.n.j0(0);
        Matcher matcher = compile.matcher(obj);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i4 = 0;
            do {
                arrayList.add(obj.subSequence(i4, matcher.start()).toString());
                i4 = matcher.end();
            } while (matcher.find());
            arrayList.add(obj.subSequence(i4, obj.length()).toString());
            list = arrayList;
        } else {
            list = O3.b.M(obj.toString());
        }
        if (e4.isEmpty()) {
            return str2;
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = 0;
            int i7 = i5;
            while (i7 < list.size() && i6 < e4.size()) {
                String str3 = (String) e4.get(i6);
                v3.l lVar = a0.f12716a;
                if (!d(str3, a0.a((String) list.get(i7)))) {
                    break;
                }
                i6++;
                i7++;
            }
            if (i6 == e4.size()) {
                if (i7 < 0) {
                    throw new IllegalArgumentException(AbstractC0016j.j(i7, "Requested element count ", " is less than zero.").toString());
                }
                if (i7 == 0) {
                    M = AbstractC0644m.J0(list);
                } else {
                    int size2 = list.size() - i7;
                    if (size2 <= 0) {
                        M = a3.v.f7629d;
                    } else {
                        if (size2 != 1) {
                            ArrayList arrayList2 = new ArrayList(size2);
                            if (list instanceof RandomAccess) {
                                int size3 = list.size();
                                while (i7 < size3) {
                                    arrayList2.add(list.get(i7));
                                    i7++;
                                }
                            } else {
                                ListIterator listIterator = list.listIterator(i7);
                                while (listIterator.hasNext()) {
                                    arrayList2.add(listIterator.next());
                                }
                            }
                            collection = arrayList2;
                            return v3.n.r0(AbstractC0644m.w0(collection, " ", null, null, null, 62)).toString();
                        }
                        M = O3.b.M(AbstractC0644m.x0(list));
                    }
                }
                collection = M;
                return v3.n.r0(AbstractC0644m.w0(collection, " ", null, null, null, 62)).toString();
            }
        }
        return str2;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    public static boolean d(String str, String str2) {
        if (b(str, str2) >= 0.75d) {
            return true;
        }
        Set set = (Set) f12758b.get(str);
        if (set == null) {
            return false;
        }
        if (set.contains(str2)) {
            return true;
        }
        Set set2 = set;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (b((String) it.next(), str2) >= 0.8d) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ArrayList e(String str) {
        n3.i.f("s", str);
        String a4 = a0.a(str);
        n3.i.f("<this>", a4);
        List k02 = v3.n.k0(a4, String.valueOf(new char[]{' '}[0]), false, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : k02) {
            String str2 = (String) obj;
            if (!v3.n.a0(str2) && !str2.equals("unk")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
