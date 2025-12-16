// هذا هو ملف TransactionID.java

import java.util.Objects;
import java.util.UUID; // لإنشاء ID عشوائي فريد

/**
 * يمثل مُعرّف فريد وغير قابل للتعديل (Immutable) لمعاملة.
 * هذا الكلاس يفي بمتطلبات Immutability و Equality.
 */
public final class TransactionID { // "final" تمنع الوراثة

    // "final" تجعل المتغير غير قابل للتعديل بعد إنشائه
    private final String id;

    /**
     * @effects ينشئ مُعرّفاً فريداً جديداً.
     */
    public TransactionID() {
        // UUID هو كلاس جافا لإنشاء IDs عشوائية فريدة
        this.id = UUID.randomUUID().toString();
    }

    /**
     * (هذه دالة المساواة المطلوبة)
     * @return true إذا كان الكائنان يمثلان نفس الـ ID
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true; // هما نفس الكائن في الذاكرة
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false; // الكائن الآخر ليس من نوع TransactionID
        }
        // إذا كانا من نفس النوع، قارن الـ id الداخلي
        TransactionID that = (TransactionID) obj;
        return this.id.equals(that.id);
    }

    /**
     * (هذه دالة hashCode المطلوبة)
     * @return hash code بناءً على الـ id الداخلي
     */
    @Override
    public int hashCode() {
        // نستخدم دالة مساعدة لحساب الـ hash code
        return Objects.hash(this.id);
    }
    
    @Override
    public String toString() {
        return id; // لطباعة الـ ID كنص
    }
}