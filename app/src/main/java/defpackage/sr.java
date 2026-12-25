package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sr {
    public static final sr U;
    public static final sr V;
    public static final sr W;
    public static final sr X;
    public static final /* synthetic */ sr[] Y;

    static {
        sr srVar = new sr("FOLLOW_THE_SYSTEM", 0);
        U = srVar;
        sr srVar2 = new sr("DAY", 1);
        V = srVar2;
        sr srVar3 = new sr("NIGHT", 2);
        W = srVar3;
        sr srVar4 = new sr("OLED", 3);
        X = srVar4;
        Y = new sr[]{srVar, srVar2, srVar3, srVar4};
    }

    public static sr valueOf(String str) {
        return (sr) Enum.valueOf(sr.class, str);
    }

    public static sr[] values() {
        return (sr[]) Y.clone();
    }
}
