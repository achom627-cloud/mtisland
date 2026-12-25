package defpackage;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v2 {
    public final /* synthetic */ int a;
    public String b;

    public v2(String str, int i) {
        this.a = i;
        switch (i) {
            case 2:
                this.b = str;
                break;
            case 3:
                Logger logger = lb8.a;
                this.b = str;
                break;
            default:
                str.getClass();
                this.b = str;
                break;
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "<" + this.b + '>';
            case 3:
                return this.b;
            default:
                return super.toString();
        }
    }
}
