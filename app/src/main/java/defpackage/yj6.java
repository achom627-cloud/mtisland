package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yj6 {
    public static final yj6 U;
    public static final /* synthetic */ yj6[] V;

    static {
        yj6 yj6Var = new yj6("EditableText", 0);
        U = yj6Var;
        V = new yj6[]{yj6Var, new yj6("StaticText", 1)};
    }

    public static yj6 valueOf(String str) {
        return (yj6) Enum.valueOf(yj6.class, str);
    }

    public static yj6[] values() {
        return (yj6[]) V.clone();
    }
}
