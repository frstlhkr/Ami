package com.ami.assistant.ui;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.service.quicksettings.TileService;
import n3.i;

/* loaded from: classes.dex */
public final class AmiTileService extends TileService {
    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        Intent addFlags = new Intent(this, (Class<?>) MainActivity.class).setAction("com.ami.assistant.action.TALK").addFlags(335544320);
        i.e("addFlags(...)", addFlags);
        if (Build.VERSION.SDK_INT >= 34) {
            startActivityAndCollapse(PendingIntent.getActivity(this, 0, addFlags, 201326592));
        } else {
            startActivityAndCollapse(addFlags);
        }
    }
}
