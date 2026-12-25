package defpackage;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g55 {
    public static final tz6 a;
    public static final tz6 b;

    static {
        tz6 tz6VarA = ws9.a(Boolean.FALSE);
        a = tz6VarA;
        b = tz6VarA;
    }

    public static void a(Intent intent) {
        tz6 tz6Var = a;
        if (intent != null && intent.getBooleanExtra("open_capsule_notes", false)) {
            intent.removeExtra("open_capsule_notes");
            Boolean bool = Boolean.TRUE;
            tz6Var.getClass();
            tz6Var.l(null, bool);
            return;
        }
        if (oz3.d(intent != null ? intent.getAction() : null, "com.pryshedko.mtisland.action.OPEN_NOTES")) {
            intent.setAction("android.intent.action.MAIN");
            Boolean bool2 = Boolean.TRUE;
            tz6Var.getClass();
            tz6Var.l(null, bool2);
        }
    }
}
