package defpackage;

import java.text.CharacterIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q91 implements CharacterIterator {
    public final CharSequence U;
    public final int V;
    public int W = 0;

    public q91(CharSequence charSequence, int i) {
        this.U = charSequence;
        this.V = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.W;
        if (i == this.V) {
            return (char) 65535;
        }
        return this.U.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.W = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.V;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.W;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.V;
        if (i == 0) {
            this.W = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.W = i2;
        return this.U.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.W + 1;
        this.W = i;
        int i2 = this.V;
        if (i < i2) {
            return this.U.charAt(i);
        }
        this.W = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.W;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.W = i2;
        return this.U.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.V || i < 0) {
            ev2.o("invalid position");
            return (char) 0;
        }
        this.W = i;
        return current();
    }
}
