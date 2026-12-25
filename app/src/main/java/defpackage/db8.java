package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class db8 {
    public static final db8 U;
    public static final db8 V;
    public static final db8 W;
    public static final db8 X;
    public static final db8 Y;
    public static final /* synthetic */ db8[] Z;

    static {
        db8 db8Var = new db8("CONNECTING", 0);
        U = db8Var;
        db8 db8Var2 = new db8("READY", 1);
        V = db8Var2;
        db8 db8Var3 = new db8("TRANSIENT_FAILURE", 2);
        W = db8Var3;
        db8 db8Var4 = new db8("IDLE", 3);
        X = db8Var4;
        db8 db8Var5 = new db8("SHUTDOWN", 4);
        Y = db8Var5;
        Z = new db8[]{db8Var, db8Var2, db8Var3, db8Var4, db8Var5};
    }

    public static db8[] values() {
        return (db8[]) Z.clone();
    }
}
