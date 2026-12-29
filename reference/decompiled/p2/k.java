package p2;

import c2.t;
import com.ami.assistant.data.AmiDatabase_Impl;

/* loaded from: classes.dex */
public final class k extends t {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11559d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(AmiDatabase_Impl amiDatabase_Impl, int i4) {
        super(amiDatabase_Impl);
        this.f11559d = i4;
    }

    @Override // c2.t
    public final String c() {
        switch (this.f11559d) {
            case 0:
                return "UPDATE OR ABORT `reminders` SET `id` = ?,`text` = ?,`triggerAt` = ?,`localDate` = ?,`localTime` = ?,`zoneId` = ?,`fixedInstant` = ?,`recurrenceType` = ?,`recurrenceInterval` = ?,`daysOfWeekMask` = ?,`dayOfMonth` = ?,`deliveryMode` = ?,`status` = ?,`language` = ?,`createdAt` = ?,`updatedAt` = ?,`completedAt` = ?,`lastFiredAt` = ?,`snoozeUntil` = ?,`snoozeCount` = ?,`audioPath` = ? WHERE `id` = ?";
            case 1:
                return "DELETE FROM reminders WHERE id = ?";
            case 2:
                return "DELETE FROM reminders";
            default:
                return "DELETE FROM history";
        }
    }

    public void e(g2.i iVar, Object obj) {
        e eVar = (e) obj;
        long j2 = eVar.f11530a;
        iVar.j(1, j2);
        iVar.h(2, eVar.f11531b);
        iVar.j(3, eVar.f11532c);
        iVar.h(4, eVar.f11533d);
        iVar.h(5, eVar.f11534e);
        iVar.h(6, eVar.f11535f);
        iVar.j(7, eVar.g ? 1L : 0L);
        iVar.h(8, eVar.f11536h);
        iVar.j(9, eVar.f11537i);
        iVar.j(10, eVar.f11538j);
        iVar.j(11, eVar.k);
        iVar.h(12, eVar.l);
        iVar.h(13, eVar.f11539m);
        iVar.h(14, eVar.f11540n);
        iVar.j(15, eVar.f11541o);
        iVar.j(16, eVar.f11542p);
        Long l = eVar.f11543q;
        if (l == null) {
            iVar.q(17);
        } else {
            iVar.j(17, l.longValue());
        }
        Long l4 = eVar.f11544r;
        if (l4 == null) {
            iVar.q(18);
        } else {
            iVar.j(18, l4.longValue());
        }
        Long l5 = eVar.f11545s;
        if (l5 == null) {
            iVar.q(19);
        } else {
            iVar.j(19, l5.longValue());
        }
        iVar.j(20, eVar.f11546t);
        String str = eVar.f11547u;
        if (str == null) {
            iVar.q(21);
        } else {
            iVar.h(21, str);
        }
        iVar.j(22, j2);
    }
}
