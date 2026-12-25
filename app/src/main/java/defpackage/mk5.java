package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mk5 {
    public static final mk5 U;
    public static final mk5 V;
    public static final mk5 W;
    public static final mk5 X;
    public static final mk5 Y;
    public static final mk5 Z;
    public static final /* synthetic */ mk5[] a0;

    static {
        mk5 mk5Var = new mk5("PLAYER_NOTIFICATION_PERMISSION", 0);
        U = mk5Var;
        mk5 mk5Var2 = new mk5("EDIT_SYSTEM_SETTINGS_PERMISSION", 1);
        V = mk5Var2;
        mk5 mk5Var3 = new mk5("CALL_PERMISSION", 2);
        W = mk5Var3;
        mk5 mk5Var4 = new mk5("BLUETOOTH_PERMISSION", 3);
        X = mk5Var4;
        mk5 mk5Var5 = new mk5("NOTIFICATION_PERMISSION_LOADING", 4);
        Y = mk5Var5;
        mk5 mk5Var6 = new mk5("CHANGE_VOLUME_MODE_PERMISSION", 5);
        Z = mk5Var6;
        a0 = new mk5[]{mk5Var, mk5Var2, mk5Var3, mk5Var4, mk5Var5, mk5Var6};
    }

    public static mk5 valueOf(String str) {
        return (mk5) Enum.valueOf(mk5.class, str);
    }

    public static mk5[] values() {
        return (mk5[]) a0.clone();
    }
}
