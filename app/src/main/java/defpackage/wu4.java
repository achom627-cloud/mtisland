package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wu4 {
    public static final cn2 U;
    public static final /* synthetic */ wu4[] V;
    public static final /* synthetic */ ft2 W;

    /* JADX INFO: Fake field, exist only in values array */
    wu4 EF5;

    static {
        wu4[] wu4VarArr = {new wu4("JANUARY", 0), new wu4("FEBRUARY", 1), new wu4("MARCH", 2), new wu4("APRIL", 3), new wu4("MAY", 4), new wu4("JUNE", 5), new wu4("JULY", 6), new wu4("AUGUST", 7), new wu4("SEPTEMBER", 8), new wu4("OCTOBER", 9), new wu4("NOVEMBER", 10), new wu4("DECEMBER", 11)};
        V = wu4VarArr;
        W = new ft2(wu4VarArr);
        U = new cn2(19);
    }

    public static wu4 valueOf(String str) {
        return (wu4) Enum.valueOf(wu4.class, str);
    }

    public static wu4[] values() {
        return (wu4[]) V.clone();
    }
}
