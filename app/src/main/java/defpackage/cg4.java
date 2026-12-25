package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cg4 {
    public static final /* synthetic */ cg4[] U = {new cg4("Verbose", 0), new cg4("Debug", 1), new cg4("Info", 2), new cg4("Warn", 3), new cg4("Error", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    cg4 EF5;

    public static cg4 valueOf(String str) {
        return (cg4) Enum.valueOf(cg4.class, str);
    }

    public static cg4[] values() {
        return (cg4[]) U.clone();
    }
}
