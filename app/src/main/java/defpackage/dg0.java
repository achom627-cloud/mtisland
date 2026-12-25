package defpackage;

import android.os.Build;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dg0 {
    public static final Map c;
    public static final Map d;
    public final cg0 a;
    public final h27 b;

    static {
        Map mapSingletonMap = Collections.singletonMap("Google", bt.K(new String[]{"oriole", "raven", "bluejay", "panther", "cheetah", "lynx"}));
        mapSingletonMap.getClass();
        c = mapSingletonMap;
        d = xl4.e(new ch5("google", bt.K(new String[]{"pixel 4", "pixel 4 xl"})), new ch5("samsung", wm6.g("sm-g770f")));
    }

    public dg0(cg0 cg0Var, h27 h27Var) {
        cg0Var.getClass();
        h27Var.getClass();
        this.a = cg0Var;
        this.b = h27Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public final boolean a(String str) {
        boolean z;
        str.getClass();
        this.b.getClass();
        if (Build.VERSION.SDK_INT <= 32) {
            ui0 ui0Var = vi0.f;
            vi0 vi0VarD = this.a.d(str);
            ui0Var.getClass();
            if (ui0.c(vi0VarD)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z || ("motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && str.equals("1"));
    }
}
