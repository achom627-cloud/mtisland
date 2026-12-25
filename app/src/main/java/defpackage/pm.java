package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pm {
    public static final pm U;
    public static final pm V;
    public static final pm W;
    public static final pm X;
    public static final pm Y;
    public static final pm Z;
    public static final pm a0;
    public static final /* synthetic */ pm[] b0;

    static {
        pm pmVar = new pm("Paragraph", 0);
        U = pmVar;
        pm pmVar2 = new pm("Span", 1);
        V = pmVar2;
        pm pmVar3 = new pm("VerbatimTts", 2);
        W = pmVar3;
        pm pmVar4 = new pm("Url", 3);
        X = pmVar4;
        pm pmVar5 = new pm("Link", 4);
        Y = pmVar5;
        pm pmVar6 = new pm("Clickable", 5);
        Z = pmVar6;
        pm pmVar7 = new pm("String", 6);
        a0 = pmVar7;
        b0 = new pm[]{pmVar, pmVar2, pmVar3, pmVar4, pmVar5, pmVar6, pmVar7};
    }

    public static pm valueOf(String str) {
        return (pm) Enum.valueOf(pm.class, str);
    }

    public static pm[] values() {
        return (pm[]) b0.clone();
    }
}
