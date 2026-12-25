package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wy2 {
    public static final /* synthetic */ wy2[] U;
    public static final /* synthetic */ ft2 V;

    /* JADX INFO: Fake field, exist only in values array */
    wy2 EF5;

    static {
        wy2[] wy2VarArr = {new wy2("DYNAMIC_RANGE", 0), new wy2("FPS_RANGE", 1), new wy2("VIDEO_STABILIZATION", 2), new wy2("IMAGE_FORMAT", 3), new wy2("RECORDING_QUALITY", 4)};
        U = wy2VarArr;
        V = new ft2(wy2VarArr);
    }

    public static wy2 valueOf(String str) {
        return (wy2) Enum.valueOf(wy2.class, str);
    }

    public static wy2[] values() {
        return (wy2[]) U.clone();
    }
}
