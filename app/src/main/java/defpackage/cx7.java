package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cx7 {
    public static final hu4 U;
    public static final /* synthetic */ cx7[] V;
    public static final /* synthetic */ ft2 W;

    /* JADX INFO: Fake field, exist only in values array */
    cx7 EF5;

    static {
        cx7[] cx7VarArr = {new cx7("MONDAY", 0), new cx7("TUESDAY", 1), new cx7("WEDNESDAY", 2), new cx7("THURSDAY", 3), new cx7("FRIDAY", 4), new cx7("SATURDAY", 5), new cx7("SUNDAY", 6)};
        V = cx7VarArr;
        W = new ft2(cx7VarArr);
        U = new hu4(26);
    }

    public static cx7 valueOf(String str) {
        return (cx7) Enum.valueOf(cx7.class, str);
    }

    public static cx7[] values() {
        return (cx7[]) V.clone();
    }
}
