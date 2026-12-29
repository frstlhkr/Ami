package u2;

import a3.AbstractC0628B;
import a3.AbstractC0631E;
import a3.AbstractC0644m;
import java.time.DayOfWeek;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import r1.AbstractC1300a;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class J implements L {

    /* renamed from: a, reason: collision with root package name */
    public static final J f12651a = new J();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f12652b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f12653c;

    /* renamed from: d, reason: collision with root package name */
    public static final Object f12654d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f12655e;

    /* renamed from: f, reason: collision with root package name */
    public static final Object f12656f;
    public static final Map g;

    /* renamed from: h, reason: collision with root package name */
    public static final v3.l f12657h;

    /* renamed from: i, reason: collision with root package name */
    public static final v3.l f12658i;

    /* renamed from: j, reason: collision with root package name */
    public static final v3.l f12659j;
    public static final v3.l k;
    public static final v3.l l;

    /* renamed from: m, reason: collision with root package name */
    public static final v3.l f12660m;

    /* renamed from: n, reason: collision with root package name */
    public static final v3.l f12661n;

    /* renamed from: o, reason: collision with root package name */
    public static final v3.l f12662o;

    static {
        Map map;
        androidx.lifecycle.S s4 = EnumC1367c.f12250e;
        f12652b = AbstractC0628B.j0(new Z2.i("monday", DayOfWeek.MONDAY), new Z2.i("tuesday", DayOfWeek.TUESDAY), new Z2.i("wednesday", DayOfWeek.WEDNESDAY), new Z2.i("thursday", DayOfWeek.THURSDAY), new Z2.i("friday", DayOfWeek.FRIDAY), new Z2.i("saturday", DayOfWeek.SATURDAY), new Z2.i("sunday", DayOfWeek.SUNDAY));
        f12653c = AbstractC0628B.j0(new Z2.i("january", 1), new Z2.i("jan", 1), new Z2.i("february", 2), new Z2.i("feb", 2), new Z2.i("march", 3), new Z2.i("mar", 3), new Z2.i("april", 4), new Z2.i("apr", 4), new Z2.i("may", 5), new Z2.i("june", 6), new Z2.i("jun", 6), new Z2.i("july", 7), new Z2.i("jul", 7), new Z2.i("august", 8), new Z2.i("aug", 8), new Z2.i("september", 9), new Z2.i("sept", 9), new Z2.i("sep", 9), new Z2.i("october", 10), new Z2.i("oct", 10), new Z2.i("november", 11), new Z2.i("nov", 11), new Z2.i("december", 12), new Z2.i("dec", 12));
        f12654d = AbstractC0628B.j0(new Z2.i("zero", 0), new Z2.i("one", 1), new Z2.i("two", 2), new Z2.i("three", 3), new Z2.i("four", 4), new Z2.i("five", 5), new Z2.i("six", 6), new Z2.i("seven", 7), new Z2.i("eight", 8), new Z2.i("nine", 9), new Z2.i("ten", 10), new Z2.i("eleven", 11), new Z2.i("twelve", 12), new Z2.i("thirteen", 13), new Z2.i("fourteen", 14), new Z2.i("fifteen", 15), new Z2.i("sixteen", 16), new Z2.i("seventeen", 17), new Z2.i("eighteen", 18), new Z2.i("nineteen", 19));
        f12655e = AbstractC0628B.j0(new Z2.i("twenty", 20), new Z2.i("thirty", 30), new Z2.i("forty", 40), new Z2.i("fifty", 50), new Z2.i("sixty", 60));
        Map j02 = AbstractC0628B.j0(new Z2.i("first", 1), new Z2.i("third", 3), new Z2.i("fourth", 4), new Z2.i("fifth", 5), new Z2.i("sixth", 6), new Z2.i("seventh", 7), new Z2.i("eighth", 8), new Z2.i("ninth", 9), new Z2.i("tenth", 10), new Z2.i("eleventh", 11), new Z2.i("twelfth", 12), new Z2.i("thirteenth", 13), new Z2.i("fourteenth", 14), new Z2.i("fifteenth", 15), new Z2.i("sixteenth", 16), new Z2.i("seventeenth", 17), new Z2.i("eighteenth", 18), new Z2.i("nineteenth", 19), new Z2.i("twentieth", 20), new Z2.i("thirtieth", 30));
        f12656f = j02;
        if (j02.isEmpty()) {
            map = Collections.singletonMap("second", 2);
            n3.i.e("singletonMap(...)", map);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(j02);
            linkedHashMap.put("second", 2);
            map = linkedHashMap;
        }
        g = map;
        f12657h = r2.F.B("\\b(?:hey ami,?\\s*)?(?:please\\s+)?(?:can you\\s+|could you\\s+|would you\\s+)?(?:please\\s+)?(?:remind me|set (?:a|an|me a) (?:reminder|alarm)|create (?:a )?reminder|add (?:a )?reminder|make (?:a )?reminder|don't let me forget|do not let me forget|new reminder)\\b(?:\\s+(?:to|that|about|of|for)\\b)?");
        f12658i = r2.F.B("\\b(?:cancel|delete|remove|erase|scrap|clear)\\s+(?:my\\s+|the\\s+)?(?:(?:last|latest|most recent|previous)\\s+reminder|reminder\\s+i\\s+just\\s+(?:set|made|created)|last\\s+one)\\b");
        f12659j = r2.F.B("\\b(?:move|reschedule|change|push|postpone|shift|delay|put off|set)\\s+(?:back\\s+)?(?:my\\s+|the\\s+)?(?:last\\s+|latest\\s+|next\\s+)?reminder\\b(?:\\s+(?:to|for|until|till|at)\\b)?");
        k = r2.F.B("\\b(?:what are my reminders|list (?:all )?(?:my )?reminders|show (?:me )?(?:all )?(?:my )?reminders|what reminders do i have|read (?:me )?my reminders|my reminders)\\b");
        l = r2.F.B("^(?:yes|yeah|yea|yep|yup|sure|correct|right|exactly|ok|okay|confirm|that's right|that is right|please do|go ahead|do it|save it|perfect|absolutely|of course)(?:\\s+please)?[.! ]*$");
        f12660m = r2.F.B("^(?:no|nope|nah|wrong|cancel|cancel it|never mind|nevermind|stop|don't|do not|forget it|not really)\\b");
        f12661n = r2.F.B("^(?:to|that|about|of|for|and|please|so that|i need to|i have to|i must)\\b\\s*");
        f12662o = r2.F.B("\\s*\\b(?:please|and|on|at|by|in|for|to|the)$");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public static int a(String str) {
        C1369e c1369e = C1369e.f12257e;
        ?? r02 = f12652b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : r02.entrySet()) {
            if (v3.n.S(str, (String) entry.getKey(), false)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return AbstractC1300a.E(linkedHashMap.values());
    }

    public static H p(String str) {
        return v3.u.P(str, "morn") ? H.f12643d : v3.u.P(str, "after") ? H.f12645f : v3.u.P(str, "even") ? H.g : H.f12646h;
    }

    @Override // u2.L
    public final v3.l b() {
        return k;
    }

    @Override // u2.L
    public final v3.l c() {
        return f12657h;
    }

    @Override // u2.L
    public final v3.l d() {
        return f12662o;
    }

    @Override // u2.L
    public final EnumC1365a e(String str) {
        if (r2.F.B("\\b(?:call|phone|ring)\\b").a(str)) {
            return EnumC1365a.f12241f;
        }
        if (r2.F.B("\\b(?:spoken|speak|voice|out loud|aloud|say it|talk)\\b").a(str)) {
            return EnumC1365a.f12240e;
        }
        if (r2.F.B("\\b(?:notification|notify|alarm only|silent|silently|text)\\b").a(str)) {
            return EnumC1365a.g;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.Map] */
    @Override // u2.L
    public final String f(String str) {
        n3.i.f("s", str);
        return r2.F.B("\\b(\\d{1,2}) (?:minutes? )?past (\\d{1,2})\\b").f(r2.F.B("\\b(?:a )?quarter to (\\d{1,2})\\b").f(r2.F.B("\\b(?:a )?quarter past (\\d{1,2})\\b").f(r2.F.B("\\bhalf past (\\d{1,2})\\b").f(r2.F.B("\\ba couple of\\b").e(r2.F.B("\\b(?:an|a) (hour|minute|week)\\b").f(r2.F.B("\\b(?:a quarter of an hour|quarter of an hour|a quarter hour|quarter hour)\\b").e(r2.F.B("\\b(?:half an hour|a half hour|half hour)\\b").e(r2.F.B("\\b(\\d+) hours? and a half\\b").f(r2.F.B("\\b(\\d+) and a half hours?\\b").f(r2.F.B("\\b(?:an|a|1) hour and a half\\b").e(r2.F.B("\\b(" + AbstractC0644m.w0(AbstractC0631E.h0(f12654d.keySet(), f12655e.keySet()), "|", null, null, null, 62) + ")\\b").f(r2.F.B("\\b(" + AbstractC0644m.w0(f12656f.keySet(), "|", null, null, null, 62) + ")\\b").f(r2.F.B("\\b(twenty|thirty|forty|fifty|sixty)[- ](one|two|three|four|five|six|seven|eight|nine)\\b").f(r2.F.B("\\b(twenty|thirty|forty|fifty|sixty)[- ](" + AbstractC0644m.w0(g.keySet(), "|", null, null, null, 62) + ")\\b").f(r2.F.B("\\b([ap])\\s?\\.\\s?m\\s?\\.?").f(str, new I3.i(11)), new I3.i(14)), new I3.i(15)), new I3.i(16)), new I3.i(17)), "90 minutes"), new I3.i(18)), new I3.i(19)), "30 minutes"), "15 minutes"), new I3.i(20)), "2"), new I3.i(21)), new I3.i(22)), new I3.i(12)), new I3.i(13));
    }

    @Override // u2.L
    public final C1369e g(D3.u uVar, T2.m mVar) {
        n3.t tVar = new n3.t();
        tVar.f11053d = C1369e.f12257e;
        if (!uVar.f(r2.F.B("\\bevery\\s+(\\d+)\\s+(days?|weeks?|months?|years?)\\b"), new C1421b(tVar, 11)) && !uVar.f(r2.F.B("\\bevery\\s+other\\s+(day|week|month|year)\\b"), new C1421b(tVar, 14)) && !uVar.f(r2.F.B("\\b(?:every\\s+weekday|on\\s+weekdays|every\\s+working\\s+day|on\\s+working\\s+days|weekdays)\\b"), new C1421b(tVar, 15)) && !uVar.f(r2.F.B("\\b(?:every\\s+weekend|on\\s+weekends|weekends)\\b"), new C1421b(tVar, 16)) && !uVar.f(r2.F.B("\\b(?:every|each)\\s+((?:monday|tuesday|wednesday|thursday|friday|saturday|sunday)(?:s)?(?:\\s*(?:,|and|,\\s*and)\\s*(?:monday|tuesday|wednesday|thursday|friday|saturday|sunday)(?:s)?)*)\\b"), new C1421b(tVar, 17)) && !uVar.f(r2.F.B("\\bon\\s+((?:monday|tuesday|wednesday|thursday|friday|saturday|sunday)s(?:\\s*(?:,|and|,\\s*and)\\s*(?:monday|tuesday|wednesday|thursday|friday|saturday|sunday)s)*)\\b"), new C1421b(tVar, 18)) && !uVar.f(r2.F.B("\\b(?:on\\s+)?the\\s+(\\d{1,2})(?:st|nd|rd|th)?\\s+of\\s+(?:every|each)\\s+month\\b"), new C1421b(tVar, 19)) && !uVar.f(r2.F.B("\\b(?:(?:every|each)\\s+month|monthly)(?:\\s+on\\s+the\\s+(\\d{1,2})(?:st|nd|rd|th)?)?\\b"), new C1421b(tVar, 9)) && !uVar.f(r2.F.B("\\b(?:every|each)\\s+(morning|afternoon|evening|night)\\b"), new C1422c(mVar, tVar, 1)) && !uVar.f(r2.F.B("\\b(?:every\\s*day|everyday|daily|each\\s+day)\\b"), new C1421b(tVar, 10)) && !uVar.f(r2.F.B("\\b(?:(?:every|each)\\s+week|weekly)\\b"), new C1421b(tVar, 12))) {
            uVar.f(r2.F.B("\\b(?:(?:every|each)\\s+year|yearly|annually)\\b"), new C1421b(tVar, 13));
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
        return f12659j;
    }

    @Override // u2.L
    public final void j(D3.u uVar, T2.m mVar) {
        v3.i b4;
        v3.i b5 = r2.F.B("\\b(?:the\\s+)?day\\s+after\\s+tomorrow\\b").b(uVar.f1770e, 0);
        if (b5 != null) {
            mVar.f6894c = 2;
            uVar.e(b5.b());
        }
        v3.i b6 = r2.F.B("\\btomorrow\\b").b(uVar.f1770e, 0);
        if (b6 != null) {
            if (((Integer) mVar.f6894c) == null) {
                mVar.f6894c = 1;
            }
            uVar.e(b6.b());
        }
        uVar.f(r2.F.B("\\btonight\\b"), new C1420a(mVar, 23));
        uVar.f(r2.F.B("\\bthis\\s+(morning|afternoon|evening)\\b"), new C1420a(mVar, 24));
        uVar.f(r2.F.B("\\btoday\\b"), new C1420a(mVar, 25));
        uVar.f(r2.F.B("\\b(?:in|within|after)\\s+(\\d+(?:\\.\\d+)?)\\s*(minutes?|mins?|hours?|hrs?|h)\\b(?:\\s+and\\s+(\\d+)\\s*(?:minutes?|mins?))?"), new C1420a(mVar, 26));
        uVar.f(r2.F.B("\\b(?:in|after)\\s+(\\d+)\\s*(days?|weeks?)\\b"), new C1420a(mVar, 27));
        if (!uVar.f(r2.F.B("\\b(?:on\\s+)?(january|february|march|april|may|june|july|august|september|october|november|december|jan|feb|mar|apr|jun|jul|aug|sept|sep|oct|nov|dec)\\.?\\s+(\\d{1,2})(?:st|nd|rd|th)?(?:,?\\s+(\\d{4}))?\\b"), new C1420a(mVar, 28)) && !uVar.f(r2.F.B("\\b(?:on\\s+)?(?:the\\s+)?(\\d{1,2})(?:st|nd|rd|th)?\\s+(?:of\\s+)?(january|february|march|april|may|june|july|august|september|october|november|december|jan|feb|mar|apr|jun|jul|aug|sept|sep|oct|nov|dec)\\b(?:,?\\s+(\\d{4}))?"), new C1420a(mVar, 29))) {
            uVar.f(r2.F.B("\\bon\\s+the\\s+(\\d{1,2})(?:st|nd|rd|th)\\b"), new I(mVar, 0));
        }
        uVar.f(r2.F.B("\\b(?:on\\s+|this\\s+|(next)\\s+|coming\\s+)?((?:monday|tuesday|wednesday|thursday|friday|saturday|sunday))\\b"), new C1420a(mVar, 16));
        if (!uVar.f(r2.F.B("\\b(?:(?:at|by|around|for|@)\\s+)?(\\d{1,2})(?::(\\d{2}))?\\s*(am|pm|a\\s?m|p\\s?m)(?![a-z])(?:\\s+(?:in the\\s+)?(morning|afternoon|evening|night|tonight))?"), new C1420a(mVar, 17)) && !uVar.f(r2.F.B("\\b(?:at|by|around|for|@)\\s+(\\d{1,2})(?:(?::|\\.|\\s)(\\d{2}))?(?!\\s*(?:minutes?|mins?|hours?|hrs?|days?|weeks?|months?|years?|times?|st\\b|nd\\b|rd\\b|th\\b|%))\\s*(am|pm|a\\s?m|p\\s?m|o'?\\s?clock)?(?![a-z0-9])(?:\\s+(?:in the\\s+)?(morning|afternoon|evening|night|tonight))?"), new C1420a(mVar, 18)) && !uVar.f(r2.F.B("\\b(\\d{1,2})(?::(\\d{2}))?\\s*(am|pm|a\\s?m|p\\s?m)(?![a-z])(?:\\s+(?:in the\\s+)?(morning|afternoon|evening|night|tonight))?"), new C1420a(mVar, 19)) && !uVar.f(r2.F.B("\\b(\\d{1,2}):(\\d{2})\\b(?:\\s+(?:in the\\s+)?(morning|afternoon|evening|night|tonight))?"), new C1420a(mVar, 20))) {
            uVar.f(r2.F.B("\\b(?:at\\s+|by\\s+|around\\s+)?(noon|midday|midnight)\\b"), new C1420a(mVar, 21));
        }
        if (((H) mVar.k) != null || uVar.f(r2.F.B("\\b(?:in the\\s+|this\\s+)?(morning|afternoon|evening)\\b"), new C1420a(mVar, 22)) || (b4 = r2.F.B("\\b(?:at\\s+)?night\\b").b(uVar.f1770e, 0)) == null) {
            return;
        }
        mVar.k = H.f12646h;
        uVar.e(b4.b());
    }

    @Override // u2.L
    public final v3.l k() {
        return f12660m;
    }

    @Override // u2.L
    public final EnumC1365a l(D3.u uVar) {
        if (uVar.g(r2.F.B("\\b(?:(?:by|with|via|as|using)\\s+(?:a\\s+)?(?:phone\\s+|reminder\\s+)?call|and call me|give me a (?:reminder )?call|(?:with|as) a reminder call)\\b"))) {
            return EnumC1365a.f12241f;
        }
        if (uVar.g(r2.F.B("\\b(?:out loud|aloud|by voice|with (?:your |a )?voice|(?:as a |with a )?spoken (?:reminder|message)|and say it|and speak)\\b"))) {
            return EnumC1365a.f12240e;
        }
        if (uVar.g(r2.F.B("\\b(?:(?:by|with|via|as|using)\\s+(?:a\\s+)?notification(?: only)?|notification only|just (?:a )?notification|silently)\\b"))) {
            return EnumC1365a.g;
        }
        return null;
    }

    @Override // u2.L
    public final v3.l m() {
        return f12661n;
    }

    @Override // u2.L
    public final v3.l n() {
        return f12658i;
    }

    @Override // u2.L
    public final void o(D3.u uVar, T2.m mVar) {
        uVar.f(r2.F.B("\\bby\\s+(\\d+)\\s*(minutes?|mins?|hours?|hrs?)\\b"), new C1420a(mVar, 15));
    }
}
