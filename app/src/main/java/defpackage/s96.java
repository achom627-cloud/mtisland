package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface s96 extends AutoCloseable {
    default boolean Y() {
        return getLong(0) != 0;
    }

    void f(double d, int i);

    int getColumnCount();

    String getColumnName(int i);

    double getDouble(int i);

    long getLong(int i);

    void i(int i);

    boolean isNull(int i);

    void k(int i, long j);

    void l();

    boolean m0();

    void reset();

    void s(String str, int i);

    String t(int i);
}
