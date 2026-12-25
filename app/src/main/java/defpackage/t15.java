package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t15 {
    public static final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(s15 s15Var) {
        s15Var.getClass();
        String strA = k39.a(s15Var.getClass());
        if (strA.length() <= 0) {
            ev2.o("navigator name cannot be an empty string");
            return;
        }
        LinkedHashMap linkedHashMap = this.a;
        s15 s15Var2 = (s15) linkedHashMap.get(strA);
        if (oz3.d(s15Var2, s15Var)) {
            return;
        }
        if (s15Var2 != null && s15Var2.b) {
            e83.m("Navigator ", s15Var, " is replacing an already attached ", s15Var2);
        } else if (s15Var.b) {
            ev2.p("Navigator ", s15Var, " is already attached to another NavController");
        }
    }

    public final s15 b(String str) {
        str.getClass();
        if (str.length() <= 0) {
            ev2.o("navigator name cannot be an empty string");
            return null;
        }
        s15 s15Var = (s15) this.a.get(str);
        if (s15Var != null) {
            return s15Var;
        }
        ev2.r(kq5.o("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
        return null;
    }
}
