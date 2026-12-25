package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hc6 extends l0a {
    public static final List b = qz8.l(n19.i("shortcut_id_argument", new jb6(11)), n19.i("card_id_argument", new jb6(12)), n19.i("is_night_argument", new jb6(13)));

    public static String e(long j, long j2, boolean z) {
        StringBuilder sbS = kq5.s(j, "add_application/", "/");
        sbS.append(j2);
        sbS.append("/");
        sbS.append(z);
        return sbS.toString();
    }
}
