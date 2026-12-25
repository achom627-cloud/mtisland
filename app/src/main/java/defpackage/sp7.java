package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sp7 {
    public static final sp7 U;
    public static final sp7 V;
    public static final sp7 W;
    public static final sp7 X;
    public static final sp7 Y;
    public static final sp7 Z;
    public static final /* synthetic */ sp7[] a0;

    static {
        sp7 sp7Var = new sp7("IMAGE_CAPTURE", 0);
        U = sp7Var;
        sp7 sp7Var2 = new sp7("PREVIEW", 1);
        V = sp7Var2;
        sp7 sp7Var3 = new sp7("IMAGE_ANALYSIS", 2);
        W = sp7Var3;
        sp7 sp7Var4 = new sp7("VIDEO_CAPTURE", 3);
        X = sp7Var4;
        sp7 sp7Var5 = new sp7("STREAM_SHARING", 4);
        Y = sp7Var5;
        sp7 sp7Var6 = new sp7("METERING_REPEATING", 5);
        Z = sp7Var6;
        a0 = new sp7[]{sp7Var, sp7Var2, sp7Var3, sp7Var4, sp7Var5, sp7Var6};
    }

    public static sp7 valueOf(String str) {
        return (sp7) Enum.valueOf(sp7.class, str);
    }

    public static sp7[] values() {
        return (sp7[]) a0.clone();
    }
}
