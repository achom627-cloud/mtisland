package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rb4 {
    private static final /* synthetic */ et2 $ENTRIES;
    private static final /* synthetic */ rb4[] $VALUES;
    public static final pb4 Companion;
    public static final rb4 ON_ANY;
    public static final rb4 ON_CREATE;
    public static final rb4 ON_DESTROY;
    public static final rb4 ON_PAUSE;
    public static final rb4 ON_RESUME;
    public static final rb4 ON_START;
    public static final rb4 ON_STOP;

    static {
        rb4 rb4Var = new rb4("ON_CREATE", 0);
        ON_CREATE = rb4Var;
        rb4 rb4Var2 = new rb4("ON_START", 1);
        ON_START = rb4Var2;
        rb4 rb4Var3 = new rb4("ON_RESUME", 2);
        ON_RESUME = rb4Var3;
        rb4 rb4Var4 = new rb4("ON_PAUSE", 3);
        ON_PAUSE = rb4Var4;
        rb4 rb4Var5 = new rb4("ON_STOP", 4);
        ON_STOP = rb4Var5;
        rb4 rb4Var6 = new rb4("ON_DESTROY", 5);
        ON_DESTROY = rb4Var6;
        rb4 rb4Var7 = new rb4("ON_ANY", 6);
        ON_ANY = rb4Var7;
        rb4[] rb4VarArr = {rb4Var, rb4Var2, rb4Var3, rb4Var4, rb4Var5, rb4Var6, rb4Var7};
        $VALUES = rb4VarArr;
        $ENTRIES = new ft2(rb4VarArr);
        Companion = new pb4();
    }

    public static rb4 valueOf(String str) {
        return (rb4) Enum.valueOf(rb4.class, str);
    }

    public static rb4[] values() {
        return (rb4[]) $VALUES.clone();
    }

    public final sb4 a() {
        switch (qb4.a[ordinal()]) {
            case 1:
            case 2:
                return sb4.W;
            case 3:
            case 4:
                return sb4.X;
            case 5:
                return sb4.Y;
            case 6:
                return sb4.U;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                ev2.m();
                return null;
        }
    }
}
