package defpackage;

import android.util.Log;
import android.view.Surface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wk0 {
    public static final lu d = f4a.b(0);
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashSet c = new LinkedHashSet();

    public final vk0 a(Surface surface) {
        vk0 vk0Var;
        List listM0;
        surface.getClass();
        if (!surface.isValid()) {
            Log.w("CXCP", "registerSurface: Surface " + surface + " isn't valid!");
        }
        synchronized (this.a) {
            try {
                vk0Var = new vk0(this, surface);
                Integer num = (Integer) this.b.get(surface);
                int iIntValue = (num != null ? num.intValue() : 0) + 1;
                this.b.put(surface, Integer.valueOf(iIntValue));
                listM0 = iIntValue == 1 ? df1.m0(this.c) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listM0 != null) {
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                ((bq7) it.next()).d(surface);
            }
        }
        return vk0Var;
    }
}
