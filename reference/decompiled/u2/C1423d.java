package u2;

import a3.AbstractC0628B;
import a3.AbstractC0631E;
import a3.AbstractC0644m;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;

/* renamed from: u2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1423d implements L {

    /* renamed from: a, reason: collision with root package name */
    public static final C1423d f12725a = new C1423d();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f12726b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f12727c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f12728d;

    /* renamed from: e, reason: collision with root package name */
    public static final Set f12729e;

    /* renamed from: f, reason: collision with root package name */
    public static final Set f12730f;
    public static final LinkedHashMap g;

    /* renamed from: h, reason: collision with root package name */
    public static final v3.l f12731h;

    /* renamed from: i, reason: collision with root package name */
    public static final v3.l f12732i;

    /* renamed from: j, reason: collision with root package name */
    public static final v3.l f12733j;
    public static final v3.l k;
    public static final v3.l l;

    /* renamed from: m, reason: collision with root package name */
    public static final v3.l f12734m;

    /* renamed from: n, reason: collision with root package name */
    public static final v3.l f12735n;

    /* renamed from: o, reason: collision with root package name */
    public static final v3.l f12736o;

    static {
        androidx.lifecycle.S s4 = EnumC1367c.f12250e;
        f12726b = AbstractC0628B.j0(new Z2.i("واحد", 1), new Z2.i("واحدة", 1), new Z2.i("واحده", 1), new Z2.i("اثنان", 2), new Z2.i("اثنين", 2), new Z2.i("إثنين", 2), new Z2.i("اثنتين", 2), new Z2.i("اثنتان", 2), new Z2.i("ثلاث", 3), new Z2.i("ثلاثة", 3), new Z2.i("ثلاثه", 3), new Z2.i("أربع", 4), new Z2.i("اربع", 4), new Z2.i("أربعة", 4), new Z2.i("اربعة", 4), new Z2.i("اربعه", 4), new Z2.i("أربعه", 4), new Z2.i("خمس", 5), new Z2.i("خمسة", 5), new Z2.i("خمسه", 5), new Z2.i("ست", 6), new Z2.i("ستة", 6), new Z2.i("سته", 6), new Z2.i("سبع", 7), new Z2.i("سبعة", 7), new Z2.i("سبعه", 7), new Z2.i("ثمان", 8), new Z2.i("ثماني", 8), new Z2.i("ثمانية", 8), new Z2.i("ثمانيه", 8), new Z2.i("تسع", 9), new Z2.i("تسعة", 9), new Z2.i("تسعه", 9), new Z2.i("عشر", 10), new Z2.i("عشرة", 10), new Z2.i("عشره", 10));
        f12727c = AbstractC0628B.j0(new Z2.i("عشرين", 20), new Z2.i("عشرون", 20), new Z2.i("ثلاثين", 30), new Z2.i("ثلاثون", 30), new Z2.i("أربعين", 40), new Z2.i("اربعين", 40), new Z2.i("أربعون", 40), new Z2.i("خمسين", 50), new Z2.i("خمسون", 50), new Z2.i("ستين", 60), new Z2.i("ستون", 60));
        f12728d = AbstractC0631E.j0("احدى", "إحدى", "احد", "أحد", "حداش", "حدعش");
        f12729e = AbstractC0631E.j0("اثنا", "اثني", "اثنتا", "اثنتي", "إثنا", "طناش", "اطناش");
        f12730f = AbstractC0631E.j0("عشر", "عشرة", "عشره");
        Z2.i[] iVarArr = {new Z2.i("الحادية عشرة", 11), new Z2.i("الحادية عشر", 11), new Z2.i("الحاديه عشر", 11), new Z2.i("الثانية عشرة", 12), new Z2.i("الثانية عشر", 12), new Z2.i("الثانيه عشر", 12), new Z2.i("الواحدة", 1), new Z2.i("الواحده", 1), new Z2.i("الثانية", 2), new Z2.i("الثانيه", 2), new Z2.i("الثالثة", 3), new Z2.i("الثالثه", 3), new Z2.i("الرابعة", 4), new Z2.i("الرابعه", 4), new Z2.i("الخامسة", 5), new Z2.i("الخامسه", 5), new Z2.i("السادسة", 6), new Z2.i("السادسه", 6), new Z2.i("السابعة", 7), new Z2.i("السابعه", 7), new Z2.i("الثامنة", 8), new Z2.i("الثامنه", 8), new Z2.i("التاسعة", 9), new Z2.i("التاسعه", 9), new Z2.i("العاشرة", 10), new Z2.i("العاشره", 10)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC0628B.i0(26));
        AbstractC0628B.k0(linkedHashMap, iVarArr);
        g = linkedHashMap;
        f12731h = r2.F.B("(?:يا صديقي,?\\s*)?(?:من فضلك\\s+|لو سمحت\\s+|عافاك\\s+)?(?:\\bذكرني\\b|\\bذكريني\\b|\\bفكرني\\b|\\bفكريني\\b|\\bنبهني\\b|\\bنبهيني\\b|خليني نتفكر|[اأ]ريد تذكير[اأ]?|ضع تذكير[اأ]?|حط تذكير|[اأ]ضف تذكير[اأ]?|[اأ]نشئ تذكير[اأ]?|تذكير جديد)(?:\\s+(?:من فضلك|لو سمحت|عافاك))?");
        f12732i = r2.F.B("(?:[اأإ]لغ|[اأإ]لغي|[اإ]لغاء|[اإ]حذف|[اأ]مسح|بطل|شيل|نحي)\\s+(?:لي\\s+)?(?:(?:ال)?[آاأ]خر\\s+(?:تذكير|منبه)|(?:ال)?تذكير\\s+(?:ال)?(?:[اأ]خير|[آا]خر|السابق))");
        f12733j = r2.F.B("(?:[اأ]جل|[اأ]خر|غير|[اإ]نقل|حول|بدل|[اأ]رجئ|زيح|[اأ]رجع)\\s+(?:لي\\s+)?(?:موعد\\s+)?(?:(?:ال)?[آاأ]خر\\s+تذكير|(?:ال)?تذكير(?:ي)?(?:\\s+(?:ال)?(?:[اأ]خير|[آا]خر))?)(?:\\s+(?:[اإ]لى|ل|حتى|الى))?");
        k = r2.F.B("(?:ما هي|ماهي|[اأ]عرض|[اأ]قر[اأ]|شو هي|واش هي|واش|شنو هي|شنو)\\s+(?:لي\\s+)?(?:ال)?تذكيرات(?:ي)?|\\bتذكيراتي\\b|قائمة التذكيرات");
        l = r2.F.B("^(?:نعم|ايه|إيه|اي|أي|أجل|اجل|بلى|صحيح|موافق|[اأ]كيد|تمام|واه|ايوه|أيوه|إيوه|ok|okay|اوكي|أوكي|طبعا|بالضبط|هو كذلك|احفظ|سجل|يب|ايه نعم|نعم من فضلك)(?:\\s+شكرا)?[.! ]*$");
        f12734m = r2.F.B("^(?:لا|لأ|كلا|[اأ]بدا|لا شكرا|خط[اأ]|غلط|[اأإ]لغ|[اأ]لغي|[اإ]نس|بلاش|لالا)\\b");
        f12735n = r2.F.B("^(?:[اأ]ن\\s+|ب[اأ]ن\\s+|بش[اأ]ن\\s+|عن\\s+|و\\s+|باش\\s+|ل\\s+|من فضلك\\s*|لو سمحت\\s*|ب(?=ال|[اأإآ]|\\S{3,}))");
        f12736o = r2.F.B("\\s*(?:من فضلك|لو سمحت|عافاك|\\bعلى|\\bفي|\\bعند|\\bيوم|\\bو)$");
    }

    public static final String a(String str) {
        return v3.n.s0(str, '.', ',', '!', '?', ';');
    }

    public static final String p(String str) {
        String substring = str.substring(a(str).length());
        n3.i.e("substring(...)", substring);
        return substring;
    }

    public static DayOfWeek q(String str) {
        return v3.n.S(str, "ثنين", false) ? DayOfWeek.MONDAY : v3.n.S(str, "ثلاث", false) ? DayOfWeek.TUESDAY : v3.n.S(str, "ربع", false) ? DayOfWeek.WEDNESDAY : v3.n.S(str, "خميس", false) ? DayOfWeek.THURSDAY : v3.n.S(str, "جمع", false) ? DayOfWeek.FRIDAY : v3.n.S(str, "سبت", false) ? DayOfWeek.SATURDAY : DayOfWeek.SUNDAY;
    }

    public static H r(String str) {
        return (v3.n.S(str, "بعد الظه", false) || v3.n.S(str, "عصر", false)) ? H.f12645f : v3.n.S(str, "صب", false) ? H.f12643d : v3.n.S(str, "ظهر", false) ? H.f12644e : (v3.n.S(str, "مساء", false) || v3.n.S(str, "عشي", false)) ? H.g : H.f12646h;
    }

    public static boolean s(T2.m mVar, String str, String str2, String str3) {
        int parseInt = Integer.parseInt(str);
        Integer Q3 = v3.u.Q(str2);
        if (parseInt > 23) {
            return false;
        }
        if (Q3 != null && Q3.intValue() > 59) {
            return false;
        }
        mVar.f6898h = Integer.valueOf(parseInt);
        mVar.f6899i = Q3;
        if (v3.n.a0(str3)) {
            return true;
        }
        mVar.k = r(str3);
        return true;
    }

    public static String t(String str) {
        return (v3.n.S(str, "يوم", false) || v3.n.S(str, "يام", false)) ? "day" : (v3.n.S(str, "سبوع", false) || v3.n.S(str, "سابيع", false)) ? "week" : (v3.n.S(str, "شهر", false) || v3.n.S(str, "شهور", false)) ? "month" : "year";
    }

    @Override // u2.L
    public final v3.l b() {
        return k;
    }

    @Override // u2.L
    public final v3.l c() {
        return f12731h;
    }

    @Override // u2.L
    public final v3.l d() {
        return f12736o;
    }

    @Override // u2.L
    public final EnumC1365a e(String str) {
        if (r2.F.B("مكالم|اتصال|اتصل|هاتف|عيط").a(str)) {
            return EnumC1365a.f12241f;
        }
        if (r2.F.B("صوت|بالكلام|تكلم").a(str)) {
            return EnumC1365a.f12240e;
        }
        if (r2.F.B("[اإ]شعار|تنبيه|صامت").a(str)) {
            return EnumC1365a.g;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, java.util.Map] */
    @Override // u2.L
    public final String f(String str) {
        n3.i.f("s", str);
        String e4 = r2.F.B("\\bثلاث[ةه]? [اأ]رباع (?:ال)?ساع[ةه]\\b").e(r2.F.B("\\bثلث (?:ال)?ساع[ةه]\\b").e(r2.F.B("\\bربع (?:ال)?ساع[ةه]\\b").e(r2.F.B("\\b(?:نصف|نص) (?:ال)?ساع[ةه]\\b").e(r2.F.B("\\bساع[ةه] (?:و\\s*نصف|و\\s*النصف|و\\s*نص)\\b").e(r2.F.B("\\b(?:شهرين|شهران)\\b").e(r2.F.B("\\b(?:[اأ]سبوعين|[اأ]سبوعان)\\b").e(r2.F.B("\\b(?:يومين|يومان)\\b").e(r2.F.B("\\b(?:دقيقتين|دقيقتان)\\b").e(r2.F.B("\\b(?:ساعتين|ساعتان)\\b").e(str, "2 ساعة"), "2 دقيقة"), "2 يوم"), "2 اسبوع"), "2 شهر"), "90 دقيقة"), "30 دقيقة"), "15 دقيقة"), "20 دقيقة"), "45 دقيقة");
        Set keySet = g.keySet();
        n3.i.e("<get-keys>(...)", keySet);
        List l02 = v3.n.l0(new String[]{" "}, r2.F.B("\\b(الساع[ةه]|ساع[ةه]|في|على|عند|ع|حوالي)\\s+(" + AbstractC0644m.w0(keySet, "|", null, null, null, 62) + ")\\b").f(e4, new I3.i(3)));
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (i4 < l02.size()) {
            String str2 = (String) l02.get(i4);
            String a4 = a(str2);
            String p4 = p(str2);
            String str3 = (String) AbstractC0644m.y0(arrayList);
            int i5 = i4 + 1;
            String str4 = (String) AbstractC0644m.s0(i5, l02);
            String a5 = str4 != null ? a(str4) : null;
            if ((n3.i.a(a4, "اثنين") || n3.i.a(a4, "إثنين")) && (n3.i.a(str3, "يوم") || n3.i.a(str3, "كل"))) {
                arrayList.add(str2);
            } else {
                boolean contains = f12728d.contains(a4);
                Set set = f12730f;
                if (contains && AbstractC0644m.o0(set, a5)) {
                    arrayList.add("11".concat(p((String) l02.get(i5))));
                } else if (f12729e.contains(a4) && AbstractC0644m.o0(set, a5)) {
                    arrayList.add("12".concat(p((String) l02.get(i5))));
                } else if (n3.i.a(a4, "حداش") || n3.i.a(a4, "حدعش")) {
                    arrayList.add("11".concat(p4));
                } else if (n3.i.a(a4, "طناش") || n3.i.a(a4, "اطناش")) {
                    arrayList.add("12".concat(p4));
                } else {
                    Integer num = (Integer) f12726b.get(a4);
                    ?? r8 = f12727c;
                    if (num == null) {
                        Integer num2 = (Integer) r8.get(a4);
                        if (num2 != null) {
                            arrayList.add(num2 + p4);
                        } else {
                            arrayList.add(str2);
                        }
                    } else if (new s3.d(1, 9, 1).d(num.intValue()) && a5 != null && set.contains(a5)) {
                        arrayList.add((num.intValue() + 10) + p((String) l02.get(i5)));
                    } else if (!new s3.d(1, 9, 1).d(num.intValue()) || a5 == null || !v3.u.P(a5, "و") || r8.get(v3.n.h0(a5)) == null) {
                        arrayList.add(num + p4);
                    } else {
                        int intValue = num.intValue();
                        Object obj = r8.get(v3.n.h0(a5));
                        n3.i.c(obj);
                        arrayList.add((((Number) obj).intValue() + intValue) + p((String) l02.get(i5)));
                    }
                }
                i4 += 2;
            }
            i4 = i5;
        }
        return r2.F.B("\\b(\\d{1,2})\\s+و\\s*(\\d{1,2})\\s*(?:دقيق[ةه]|دقائق|دقايق)\\b").f(r2.F.B("\\b(\\d{1,2})\\s+[إا]لا\\s*(?:ال)?ثلث\\b").f(r2.F.B("\\b(\\d{1,2})\\s+[إا]لا\\s*(?:ال)?ربع\\b").f(r2.F.B("\\b(\\d{1,2})\\s+(?:و\\s*الثلث|و\\s*ثلث)\\b").f(r2.F.B("\\b(\\d{1,2})\\s+(?:و\\s*الربع|و\\s*ربع)\\b").f(r2.F.B("\\b(\\d{1,2})\\s+(?:و\\s*النصف|و\\s*نصف|و\\s*نص)\\b").f(r2.F.B("\\b(\\d+)\\s*(?:ساع[ةه]|ساعات)\\s*(?:و\\s*نصف|و\\s*النصف|و\\s*نص)\\b").f(AbstractC0644m.w0(arrayList, " ", null, null, null, 62), new I3.i(4)), new I3.i(5)), new I3.i(6)), new I3.i(7)), new I3.i(8)), new I3.i(9)), new I3.i(10));
    }

    @Override // u2.L
    public final C1369e g(D3.u uVar, T2.m mVar) {
        n3.t tVar = new n3.t();
        tVar.f11053d = C1369e.f12257e;
        if (!uVar.f(r2.F.B("\\bكل\\s+(\\d+)\\s+(يوم|[اأ]يام|[اأ]سبوع|[اأ]سابيع|شهر|[اأ]شهر|شهور|سن[ةه]|سنوات|عام|[اأ]عوام)\\b"), new C1421b(tVar, 8)) && !uVar.f(r2.F.B("(?:[اأ]يام العمل|[اأ]يام الدراس[ةه]|من ال[اإ]ثنين [اإ]لى الجمع[ةه]|كل [اأ]يام ال[اأ]سبوع|[اأ]يام ال[اأ]سبوع)"), new C1421b(tVar, 0)) && !uVar.f(r2.F.B("(?:نهاي[ةه] كل [اأ]سبوع|كل عطل[ةه] نهاي[ةه] ال[اأ]سبوع|كل ويكاند|كل ويكند|كل ويك اند|في عطل[ةه] نهاي[ةه] ال[اأ]سبوع)"), new C1421b(tVar, 1)) && !uVar.f(r2.F.B("\\bكل\\s+(?:يوم\\s+)?((?:ال)?(?:[اإ]ثنين|ثلاثاء|ثلاثا|[اأ]ربعاء|[اأ]ربعا|خميس|جمعة|جمعه|سبت|[اأ]حد)(?:\\s*(?:و|,)\\s*(?:يوم\\s+)?(?:ال)?(?:[اإ]ثنين|ثلاثاء|ثلاثا|[اأ]ربعاء|[اأ]ربعا|خميس|جمعة|جمعه|سبت|[اأ]حد))*)\\b"), new C1421b(tVar, 2)) && !uVar.f(r2.F.B("(?:\\bيوم\\s+)?\\b(\\d{1,2})\\s+(?:من\\s+)?كل\\s+شهر\\b"), new C1421b(tVar, 3)) && !uVar.f(r2.F.B("\\bكل\\s+شهر(?:\\s+(?:في\\s+)?(?:يوم\\s+)?(\\d{1,2})\\b)?|\\bشهريا\\b"), new C1421b(tVar, 4)) && !uVar.f(r2.F.B("\\bكل\\s+(صباح|مساء|ليل[ةه]|ظهر|عشي[ةه])\\b"), new C1422c(mVar, tVar, 0)) && !uVar.f(r2.F.B("\\bكل\\s+يوم\\b|\\bيوميا\\b|\\bكل نهار\\b|\\bكل النهار\\b"), new C1421b(tVar, 5)) && !uVar.f(r2.F.B("\\bكل\\s+[اأ]سبوع\\b|\\b[اأ]سبوعيا\\b|\\bكل سمان[ةه]\\b"), new C1421b(tVar, 6))) {
            uVar.f(r2.F.B("\\bكل\\s+(?:سن[ةه]|عام)\\b|\\bسنويا\\b"), new C1421b(tVar, 7));
            return (C1369e) tVar.f11053d;
        }
        return (C1369e) tVar.f11053d;
    }

    @Override // u2.L
    public final v3.l h() {
        return l;
    }

    @Override // u2.L
    public final v3.l i() {
        return f12733j;
    }

    @Override // u2.L
    public final void j(D3.u uVar, T2.m mVar) {
        v3.i b4;
        v3.i b5 = r2.F.B("\\bبعد\\s*(?:غدا|غد|بكر[ةه]|بكرا|غدو[ةه])\\b").b(uVar.f1770e, 0);
        if (b5 != null) {
            mVar.f6894c = 2;
            uVar.e(b5.b());
        }
        v3.i b6 = r2.F.B("\\b(?:غدا|غد|بكر[ةه]|بكرا|غدو[ةه])\\b").b(uVar.f1770e, 0);
        if (b6 != null) {
            if (((Integer) mVar.f6894c) == null) {
                mVar.f6894c = 1;
            }
            uVar.e(b6.b());
        }
        uVar.f(r2.F.B("\\b(?:هذه الليل[ةه]|الليل[ةه])\\b"), new C1420a(mVar, 8));
        uVar.f(r2.F.B("\\b(?:هذا المساء|هذه العشي[ةه]|العشي[ةه])\\b"), new C1420a(mVar, 9));
        v3.i b7 = r2.F.B("\\b(?:هذا الصباح|هذا الصبح)\\b").b(uVar.f1770e, 0);
        if (b7 != null) {
            mVar.f6894c = 0;
            mVar.k = H.f12643d;
            uVar.e(b7.b());
        }
        uVar.f(r2.F.B("\\b(?:اليوم|هذا النهار|هاد النهار|النهارده)\\b"), new C1420a(mVar, 10));
        if (!uVar.f(r2.F.B("\\b(?:بعد|خلال|في غضون|في ظرف|من هنا ل|من هنا)\\s+(\\d+)\\s*(دقيق[ةه]|دقائق|دقايق|د|ساع[ةه]|ساعات|سوايع)\\b(?:\\s+و\\s*(\\d+)\\s*(?:دقيق[ةه]|دقائق|دقايق))?"), new C1420a(mVar, 11))) {
            uVar.f(r2.F.B("\\b(?:بعد|خلال|في غضون)\\s+(ساع[ةه]|دقيق[ةه])\\b"), new C1420a(mVar, 12));
        }
        if (!uVar.f(r2.F.B("\\b(?:بعد|خلال)\\s+(\\d+)\\s*(يوم|[اأ]يام|[اأ]سبوع|[اأ]سابيع)\\b"), new C1420a(mVar, 13))) {
            uVar.f(r2.F.B("\\b(?:بعد|خلال)\\s+(يوم|[اأ]سبوع)\\b"), new C1420a(mVar, 14));
        }
        if (!uVar.f(r2.F.B("(?:\\bيوم\\s+)?\\b(\\d{1,2})\\s+(?:من\\s+)?(?:شهر\\s+)?(يناير|جانفي|كانون الثاني|فبراير|فيفري|شباط|مارس|آذار|[اأإ]بريل|[اأ]فريل|نيسان|مايو|ماي|[اأ]يار|يونيو|يونيه|جوان|حزيران|يوليو|يوليه|جويلية|تموز|[اأ]غسطس|[اأ]وت|آب|سبتمبر|[اأ]يلول|[اأ]كتوبر|تشرين الأول|تشرين الاول|نوفمبر|تشرين الثاني|ديسمبر|دجنبر|كانون الأول|كانون الاول)(?:\\s+(\\d{4}))?"), new C1420a(mVar, 1))) {
            uVar.f(r2.F.B("\\b(\\d{1,2})/(\\d{1,2})(?:/(\\d{2,4}))?\\b"), new C1420a(mVar, 2));
        }
        uVar.f(r2.F.B("(?:\\bيوم\\s+(?:ال)?|\\bال)((?:[اإ]ثنين|ثلاثاء|ثلاثا|[اأ]ربعاء|[اأ]ربعا|خميس|جمعة|جمعه|سبت|[اأ]حد))\\b(?:\\s+(القادم|الجاي|المقبل|الجاي[ةه]))?"), new C1420a(mVar, 3));
        if (!uVar.f(r2.F.B("(?:\\b(?:على|في|عند|ع|حوالي|تمام|مع)\\s+)?(?:تمام\\s+)?\\b(?:ال)?ساع[ةه]\\s+(\\d{1,2})(?::(\\d{2}))?\\b(?:\\s+(بعد الظهر|بعد الظهيرة|في الصباح|في المساء|في الليل|صباحا|صباح|الصباح|الصبح|صبحا|ظهرا|الظهر|عصرا|العصر|مساءا|مساء|المساء|ليلا|الليل|بالليل|في العشية|عشية|العشية))?"), new C1420a(mVar, 4)) && !uVar.f(r2.F.B("\\b(?:على|في|عند|ع|حوالي|مع)\\s+(\\d{1,2})(?::(\\d{2}))?\\b(?!\\s*(?:دقيق|دقائق|دقايق|ساع|يوم|[اأ]يام|/|\\d))(?:\\s+(بعد الظهر|بعد الظهيرة|في الصباح|في المساء|في الليل|صباحا|صباح|الصباح|الصبح|صبحا|ظهرا|الظهر|عصرا|العصر|مساءا|مساء|المساء|ليلا|الليل|بالليل|في العشية|عشية|العشية))?"), new C1420a(mVar, 5)) && !uVar.f(r2.F.B("\\b(\\d{1,2}):(\\d{2})\\b(?:\\s+(بعد الظهر|بعد الظهيرة|في الصباح|في المساء|في الليل|صباحا|صباح|الصباح|الصبح|صبحا|ظهرا|الظهر|عصرا|العصر|مساءا|مساء|المساء|ليلا|الليل|بالليل|في العشية|عشية|العشية))?"), new C1420a(mVar, 6)) && (b4 = r2.F.B("(?:\\b(?:على|في|عند)\\s+)?(?:منتصف الليل|نص الليل|نصف الليل)").b(uVar.f1770e, 0)) != null) {
            mVar.k = H.f12647i;
            uVar.e(b4.b());
        }
        if (((H) mVar.k) == null) {
            uVar.f(r2.F.B("(?:\\bفي\\s+)?\\b(بعد الظهر|بعد الظهيرة|الصباح|صباحا|صباح|الصبح|صبحا|الظهر|ظهرا|العصر|عصرا|المساء|مساءا|مساء|العشي[ةه]|عشي[ةه]|الليل|ليلا|بالليل)\\b"), new C1420a(mVar, 7));
        }
    }

    @Override // u2.L
    public final v3.l k() {
        return f12734m;
    }

    @Override // u2.L
    public final EnumC1365a l(D3.u uVar) {
        if (uVar.g(r2.F.B("(?:\\bعبر\\s+|\\bعن طريق\\s+|\\bب\\s*)?(?:مكالم[ةه])(?:\\s+(?:هاتفي[ةه]|تذكير))?|\\bباتصال\\b|\\bعبر اتصال\\b|\\bاتصل بي\\b|\\bاتصلي بي\\b|\\bكلمني\\b|\\bعيطلي\\b|\\bعيط لي\\b"))) {
            return EnumC1365a.f12241f;
        }
        if (uVar.g(r2.F.B("\\bبالصوت\\b|\\bبصوت(?:\\s+عال|\\s+مرتفع)?\\b|\\bصوتيا\\b|\\bبصوتك\\b"))) {
            return EnumC1365a.f12240e;
        }
        if (uVar.g(r2.F.B("(?:\\bعبر\\s+|\\bب\\s*)(?:[اإ]شعار|تنبيه)(?:\\s+فقط)?|\\b[اإ]شعار فقط\\b"))) {
            return EnumC1365a.g;
        }
        return null;
    }

    @Override // u2.L
    public final v3.l m() {
        return f12735n;
    }

    @Override // u2.L
    public final v3.l n() {
        return f12732i;
    }

    @Override // u2.L
    public final void o(D3.u uVar, T2.m mVar) {
        uVar.f(r2.F.B("(?:\\bبمقدار\\s+|\\bب\\s*)(\\d+)\\s*(دقيق[ةه]|دقائق|دقايق|ساع[ةه]|ساعات)"), new C1420a(mVar, 0));
    }
}
