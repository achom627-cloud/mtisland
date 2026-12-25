package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface eg4 {
    boolean a();

    boolean b();

    void c(String str, Throwable th);

    void d(String str, Throwable th);

    void e(String str);

    void f(String str);

    boolean g();

    default boolean h(int i) {
        char c;
        String str;
        if (i == 1) {
            c = '(';
        } else if (i == 2) {
            c = 30;
        } else if (i == 3) {
            c = 20;
        } else if (i == 4) {
            c = '\n';
        } else {
            if (i != 5) {
                throw null;
            }
            c = 0;
        }
        if (c == 0) {
            return j();
        }
        if (c == '\n') {
            return b();
        }
        if (c == 20) {
            return i();
        }
        if (c == 30) {
            return a();
        }
        if (c == '(') {
            return g();
        }
        if (i == 1) {
            str = "ERROR";
        } else if (i == 2) {
            str = "WARN";
        } else if (i == 3) {
            str = "INFO";
        } else if (i != 4) {
            str = i != 5 ? "null" : "TRACE";
        } else {
            str = "DEBUG";
        }
        throw new IllegalArgumentException("Level [" + str + "] not recognized.");
    }

    boolean i();

    boolean j();
}
