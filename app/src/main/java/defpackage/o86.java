package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o86 {
    public final Object a;
    public final m86 b;
    public final LinkedHashMap c;
    public volatile int d;

    public o86(Context context) {
        context.getClass();
        this.a = new Object();
        this.c = new LinkedHashMap();
        this.d = -1;
        this.b = new m86(context, this);
    }
}
