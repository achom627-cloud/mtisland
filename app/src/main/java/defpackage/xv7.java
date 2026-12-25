package defpackage;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xv7 {
    public final Context a;
    public final AudioManager b;

    public xv7(Context context) {
        this.a = context;
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        this.b = (AudioManager) systemService;
    }
}
