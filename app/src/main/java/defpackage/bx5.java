package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bx5 implements gr7 {
    public final /* synthetic */ int a;
    public boolean b = false;
    public boolean c = false;
    public dz2 d;
    public final x85 e;

    public /* synthetic */ bx5(x85 x85Var, int i) {
        this.a = i;
        this.e = x85Var;
    }

    @Override // defpackage.gr7
    public final gr7 b(String str) {
        int i = this.a;
        x85 x85Var = this.e;
        switch (i) {
            case 0:
                if (this.b) {
                    throw new bs2("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ax5) x85Var).e(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new bs2("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((kb8) x85Var).b(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new bs2("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((uy8) x85Var).b(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new bs2("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a49) x85Var).b(this.d, str, this.c);
                return this;
        }
    }

    @Override // defpackage.gr7
    public final gr7 c(boolean z) {
        int i = this.a;
        x85 x85Var = this.e;
        switch (i) {
            case 0:
                if (this.b) {
                    throw new bs2("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ax5) x85Var).b(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new bs2("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((kb8) x85Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new bs2("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((uy8) x85Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new bs2("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a49) x85Var).c(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
