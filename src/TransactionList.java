// هذا هو ملف TransactionList.java (النسخة المحدثة)

import java.util.ArrayList;
import java.util.List;
import java.beans.PropertyChangeSupport;
import java.beans.PropertyChangeListener;
import java.util.Collections; // سنحتاج هذا

/**
 * يمثل قائمة المعاملات (Model).
 * هذا ADT هو الـ "Subject" في نمط Observer.
 */
public class TransactionList {
    
    // --- (1. أضف هذا الجزء: مواصفات الـ ADT) ---
    // Abstraction Function (AF):
    //   AF(transactions) = قائمة من المعاملات المالية للمستخدم.
    //
    // Representation Invariant (RI):
    //   - transactions != null
    //   - لا يوجد أي عنصر (Transaction) داخل القائمة transactions يساوي null
    //
    // --- (انتهى الجزء) ---
    
    private List<Transaction> transactions;
    private final PropertyChangeSupport support;
    
    
    /**
     * @effects ينشئ قائمة معاملات فارغة.
     */
    public TransactionList() {
        this.transactions = new ArrayList<>();
        this.support = new PropertyChangeSupport(this);
        checkRep(); // (3. استدعِ checkRep هنا)
    }
    
    // --- (2. أضف هذه الدالة: checkRep) ---
    /**
     * يفحص ما إذا كان الـ Representation Invariant (RI) صحيحاً.
     * @throws AssertionError إذا كان الـ RI منتهكاً.
     */
    private void checkRep() {
        assert transactions != null : "قائمة المعاملات لا يجب أن تكون null";
        for (Transaction t : transactions) {
            assert t != null : "المعاملة داخل القائمة لا يجب أن تكون null";
        }
    }
    // --- (انتهى الجزء) ---

    
    /**
     * @param listener المراقب (View) الذي يريد التسجيل
     * @requires listener != null
     * @effects يضيف المراقب (View) إلى قائمة المستمعين
     */
    public void addObserver(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
    
    /**
     * @return نسخة (غير قابلة للتعديل) من قائمة المعاملات
     */
    public List<Transaction> getTransactions() {
        // إرجاع نسخة غير قابلة للتعديل لحماية الـ ADT
        return Collections.unmodifiableList(this.transactions);
    }
    
    /**
     * @param t المعاملة الجديدة المراد إضافتها
     * @requires t != null
     * @effects يضيف معاملة جديدة إلى القائمة ويخطر جميع المراقبين
     */
    public void addTransaction(Transaction t) {
        checkRep(); // (3. استدعِ checkRep هنا)
        this.transactions.add(t);
        
        System.out.println("Model: تمت إضافة معاملة. جاري إخطار المراقبين...");
        support.firePropertyChange("listChanged", null, getTransactions()); // استخدام getTransactions()
        
        checkRep(); // (3. استدعِ checkRep هنا)
    }
}