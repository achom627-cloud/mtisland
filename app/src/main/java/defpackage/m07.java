package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m07 {
    public static final /* synthetic */ m07[] U;
    public static final /* synthetic */ ft2 V;

    /* JADX INFO: Fake field, exist only in values array */
    m07 EF5;

    static {
        m07[] m07VarArr = {new m07("CLOCK", 0), new m07("NOTIFICATIONS", 1), new m07("SYSTEM_ICONS", 2)};
        U = m07VarArr;
        V = new ft2(m07VarArr);
    }

    public static m07 valueOf(String str) {
        return (m07) Enum.valueOf(m07.class, str);
    }

    public static m07[] values() {
        return (m07[]) U.clone();
    }
}
