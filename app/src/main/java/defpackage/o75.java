package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o75 {
    public final NotificationManager a;

    static {
        new HashSet();
    }

    public o75(Context context) {
        this.a = (NotificationManager) context.getSystemService("notification");
    }
}
