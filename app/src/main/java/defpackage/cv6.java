package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cv6 {
    public static final cv6 U;
    public static final cv6 V;
    public static final cv6 W;
    public static final cv6 X;
    public static final cv6 Y;
    public static final cv6 Z;
    public static final cv6 a0;
    public static final cv6 b0;
    public static final cv6 c0;
    public static final cv6 d0;
    public static final /* synthetic */ cv6[] e0;
    public static final /* synthetic */ ft2 f0;

    static {
        cv6 cv6Var = new cv6("NONE", 0);
        U = cv6Var;
        cv6 cv6Var2 = new cv6("BRIGHTNESS", 1);
        V = cv6Var2;
        cv6 cv6Var3 = new cv6("VOLUME", 2);
        W = cv6Var3;
        cv6 cv6Var4 = new cv6("FLASHLIGHT", 3);
        X = cv6Var4;
        cv6 cv6Var5 = new cv6("SCREENSHOT", 4);
        Y = cv6Var5;
        cv6 cv6Var6 = new cv6("WIFI_SCREEN", 5);
        Z = cv6Var6;
        cv6 cv6Var7 = new cv6("INTERNET_SCREEN", 6);
        a0 = cv6Var7;
        cv6 cv6Var8 = new cv6("VOLUME_SCREEN", 7);
        b0 = cv6Var8;
        cv6 cv6Var9 = new cv6("LOCK_SCREEN", 8);
        c0 = cv6Var9;
        cv6 cv6Var10 = new cv6("LOCATION_SCREEN", 9);
        d0 = cv6Var10;
        cv6[] cv6VarArr = {cv6Var, cv6Var2, cv6Var3, cv6Var4, cv6Var5, cv6Var6, cv6Var7, cv6Var8, cv6Var9, cv6Var10};
        e0 = cv6VarArr;
        f0 = new ft2(cv6VarArr);
    }

    public static cv6 valueOf(String str) {
        return (cv6) Enum.valueOf(cv6.class, str);
    }

    public static cv6[] values() {
        return (cv6[]) e0.clone();
    }
}
