package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m00 {
    public static final /* synthetic */ m00[] U = {new m00("PRESENT", 0), new m00("ABSENT", 1), new m00("PRESENT_OPTIONAL", 2), new m00("ABSENT_OPTIONAL", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    m00 EF5;

    public static m00 valueOf(String str) {
        return (m00) Enum.valueOf(m00.class, str);
    }

    public static m00[] values() {
        return (m00[]) U.clone();
    }
}
