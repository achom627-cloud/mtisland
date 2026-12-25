package defpackage;

import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xl5 {
    public static volatile kb a;

    static {
        try {
            for (Map.Entry entry : kf.b.entrySet()) {
                kf.a((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (RuntimeException e) {
            System.err.println("Possibly running android unit test without robolectric");
            e.printStackTrace();
        } catch (UnsatisfiedLinkError e2) {
            System.err.println("Possibly running android unit test without robolectric");
            e2.printStackTrace();
        }
        a = new kb();
        Logger.getLogger(z95.class.getName());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
