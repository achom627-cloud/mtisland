package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ij3 extends p00 implements ci5 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij3(int i) {
        super(7);
        this.c = i;
    }

    @Override // defpackage.p00
    public void F(String str) {
        switch (this.c) {
            case 0:
                str.getClass();
                List list = sn3.a;
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    int i3 = i2 + 1;
                    if (tn3.a.a(str.charAt(i))) {
                        StringBuilder sbN = uq1.n("Header name '", str, "' contains illegal character '");
                        sbN.append(str.charAt(i2));
                        sbN.append("' (code ");
                        throw new kr3(kq5.p(sbN, str.charAt(i2) & 255, ')'));
                    }
                    i++;
                    i2 = i3;
                }
                return;
            default:
                super.F(str);
                return;
        }
    }

    @Override // defpackage.p00
    public void G(String str) {
        switch (this.c) {
            case 0:
                str.getClass();
                List list = sn3.a;
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i3 = i2 + 1;
                    if (oz3.e(cCharAt, 32) < 0 && cCharAt != '\t') {
                        StringBuilder sbN = uq1.n("Header value '", str, "' contains illegal character '");
                        sbN.append(str.charAt(i2));
                        sbN.append("' (code ");
                        throw new kr3(kq5.p(sbN, str.charAt(i2) & 255, ')'));
                    }
                    i++;
                    i2 = i3;
                }
                return;
            default:
                super.G(str);
                return;
        }
    }

    public lj3 H() {
        Map map = (Map) this.b;
        map.getClass();
        return new lj3(map, true);
    }

    public bi5 I() {
        Map map = (Map) this.b;
        map.getClass();
        return new di5(map, true);
    }
}
